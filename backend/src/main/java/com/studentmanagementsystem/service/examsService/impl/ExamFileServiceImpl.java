package com.studentmanagementsystem.service.examsService.impl;

import com.studentmanagementsystem.dto.ExamHubDTO;
import com.studentmanagementsystem.model.examsModel.Annual;
import com.studentmanagementsystem.model.examsModel.HalfYearly;
import com.studentmanagementsystem.model.examsModel.MidtermOne;
import com.studentmanagementsystem.model.examsModel.MidtermThree;
import com.studentmanagementsystem.model.examsModel.MidtermTwo;
import com.studentmanagementsystem.model.examsModel.Quarterly;
import com.studentmanagementsystem.model.schoolModel.AssessmentResult;
import com.studentmanagementsystem.repository.examsRepository.AnnualRepository;
import com.studentmanagementsystem.repository.examsRepository.HalfYearlyRepository;
import com.studentmanagementsystem.repository.examsRepository.MidtermOneRepository;
import com.studentmanagementsystem.repository.examsRepository.MidtermThreeRepository;
import com.studentmanagementsystem.repository.examsRepository.MidtermTwoRepository;
import com.studentmanagementsystem.repository.examsRepository.QuarterlyRepository;
import com.studentmanagementsystem.repository.schoolRepository.AssessmentResultRepository;
import com.studentmanagementsystem.service.examsService.ExamFileService;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * R6: upload switch replaced with a repository registry built once in the constructor.
 * R9: CSV parsing now uses commons-csv (quoted commas handled) and validates every row;
 * all problems are collected with row numbers and reported as a single 400 response
 * (IllegalArgumentException -> GlobalExceptionHandler) instead of an opaque 500.
 */
@Service
public class ExamFileServiceImpl implements ExamFileService {

    private static final int EXAM_HUB_COLUMNS = 7;    // grade,id,tamil,english,maths,science,socialscience
    private static final int ASSESSMENT_COLUMNS = 5;  // teacherId,grade,studentId,assessmentId,mark

    private final MidtermOneRepository midterm1Rep;
    private final MidtermTwoRepository midterm2Rep;
    private final MidtermThreeRepository midterm3Rep;
    private final QuarterlyRepository quarterlyRep;
    private final HalfYearlyRepository halfYearlyRep;
    private final AnnualRepository annualRep;
    private final AssessmentResultRepository assessmentResultRep;
    private final Map<String, Function<List<ExamHubDTO>, ?>> examSavers = new HashMap<>();

    public ExamFileServiceImpl(MidtermOneRepository midterm1Rep,
                               MidtermTwoRepository midterm2Rep,
                               MidtermThreeRepository midterm3Rep,
                               QuarterlyRepository quarterlyRep,
                               HalfYearlyRepository halfYearlyRep,
                               AnnualRepository annualRep,
                               AssessmentResultRepository assessmentResultRep) {
        this.midterm1Rep = midterm1Rep;
        this.midterm2Rep = midterm2Rep;
        this.midterm3Rep = midterm3Rep;
        this.quarterlyRep = quarterlyRep;
        this.halfYearlyRep = halfYearlyRep;
        this.annualRep = annualRep;
        this.assessmentResultRep = assessmentResultRep;

        examSavers.put("midterm1", items -> midterm1Rep.saveAll(toEntities(items, MidtermOne::new)));
        examSavers.put("midterm2", items -> midterm2Rep.saveAll(toEntities(items, MidtermTwo::new)));
        examSavers.put("midterm3", items -> midterm3Rep.saveAll(toEntities(items, MidtermThree::new)));
        examSavers.put("quarterly", items -> quarterlyRep.saveAll(toEntities(items, Quarterly::new)));
        examSavers.put("halfyearly", items -> halfYearlyRep.saveAll(toEntities(items, HalfYearly::new)));
        examSavers.put("annual", items -> annualRep.saveAll(toEntities(items, Annual::new)));
    }

    @Override
    @Transactional
    public String uploadMarksheet(MultipartFile file, String examName, String studentGrade) throws IOException {
        if ("assessment".equals(examName)) {
            assessmentResultRep.saveAll(parseFileAssessmentResult(file));
            return "File uploaded and data saved successfully.";
        }

        Function<List<ExamHubDTO>, ?> saver = examSavers.get(examName);
        if (saver == null) {
            throw new IllegalArgumentException("Invalid exam name: " + examName);
        }
        saver.apply(parseFileExamHub(file));
        return "File uploaded and data saved successfully.";
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> getStudentReport(String studentId) {
        List<MidtermOne> mid1mark = midterm1Rep.findByStudentId(studentId);
        List<MidtermTwo> mid2mark = midterm2Rep.findByStudentId(studentId);
        List<MidtermThree> mid3mark = midterm3Rep.findByStudentId(studentId);
        List<Quarterly> quarterlymark = quarterlyRep.findByStudentId(studentId);
        List<HalfYearly> halfyearlymark = halfYearlyRep.findByStudentId(studentId);
        List<Annual> annualmark = annualRep.findByStudentId(studentId);
        List<AssessmentResult> assessmentmark = assessmentResultRep.findByStudentId(studentId);

        // R10 (optional item) intentionally kept sequential: small scale, measured later.
        Map<String, Object> markContainer = new LinkedHashMap<>();
        markContainer.put("Mid Term 1", mid1mark);
        markContainer.put("Quarterly", quarterlymark);
        markContainer.put("Mid Term 2", mid2mark);
        markContainer.put("Half Yearly", halfyearlymark);
        markContainer.put("Mid Term 3", mid3mark);
        markContainer.put("Annual", annualmark);
        markContainer.put("Assessment Mark", assessmentmark);

        return markContainer;
    }

    private static <T> List<T> toEntities(List<ExamHubDTO> dtos, Function<ExamHubDTO, T> ctor) {
        return dtos.stream().map(ctor).collect(Collectors.toList());
    }

    private List<ExamHubDTO> parseFileExamHub(MultipartFile file) throws IOException {
        List<ExamHubDTO> entities = new ArrayList<>();
        List<String> errors = new ArrayList<>();

        try (Reader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.parse(reader);
            int rowNum = 0;
            for (CSVRecord record : records) {
                rowNum++;
                if (record.size() < EXAM_HUB_COLUMNS) {
                    errors.add("Row " + rowNum + ": expected " + EXAM_HUB_COLUMNS
                            + " columns but found " + record.size());
                    continue;
                }
                try {
                    ExamHubDTO entity = new ExamHubDTO();
                    entity.setStudentGrade(record.get(0).trim());
                    entity.setStudentId(record.get(1).trim());
                    for (int i = 2; i < EXAM_HUB_COLUMNS; i++) {
                        Integer.parseInt(record.get(i).trim()); // marks must be whole numbers
                    }
                    entity.setTamil(record.get(2).trim());
                    entity.setEnglish(record.get(3).trim());
                    entity.setMaths(record.get(4).trim());
                    entity.setScience(record.get(5).trim());
                    entity.setSocialscience(record.get(6).trim());
                    entities.add(entity);
                } catch (Exception ex) {
                    errors.add("Row " + rowNum + ": " + ex.getMessage());
                }
            }
        }

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException("Invalid marksheet rows: " + String.join("; ", errors));
        }
        return entities;
    }

    private List<AssessmentResult> parseFileAssessmentResult(MultipartFile file) throws IOException {
        List<AssessmentResult> entities = new ArrayList<>();
        List<String> errors = new ArrayList<>();

        try (Reader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.parse(reader);
            int rowNum = 0;
            for (CSVRecord record : records) {
                rowNum++;
                if (record.size() < ASSESSMENT_COLUMNS) {
                    errors.add("Row " + rowNum + ": expected " + ASSESSMENT_COLUMNS
                            + " columns but found " + record.size());
                    continue;
                }
                try {
                    AssessmentResult entity = new AssessmentResult();
                    entity.setTeacherId(Long.parseLong(record.get(0).trim()));
                    entity.setStudentGrade(record.get(1).trim());
                    entity.setStudentId(record.get(2).trim());
                    entity.setAssessmentId(record.get(3).trim());
                    entity.setAssessmentMark(Double.valueOf(record.get(4).trim()));
                    entities.add(entity);
                } catch (Exception ex) {
                    errors.add("Row " + rowNum + ": " + ex.getMessage());
                }
            }
        }

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException("Invalid assessment result rows: " + String.join("; ", errors));
        }
        return entities;
    }
}

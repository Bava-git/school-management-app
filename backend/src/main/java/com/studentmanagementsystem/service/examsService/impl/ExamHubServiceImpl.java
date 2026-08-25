package com.studentmanagementsystem.service.examsService.impl;

import com.studentmanagementsystem.repository.examsRepository.AnnualRepository;
import com.studentmanagementsystem.repository.examsRepository.HalfYearlyRepository;
import com.studentmanagementsystem.repository.examsRepository.MidtermOneRepository;
import com.studentmanagementsystem.repository.examsRepository.MidtermThreeRepository;
import com.studentmanagementsystem.repository.examsRepository.MidtermTwoRepository;
import com.studentmanagementsystem.repository.examsRepository.QuarterlyRepository;
import com.studentmanagementsystem.service.examsService.ExamHubService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * R6: replaced the duplicated six-branch switches with a repository registry built once in
 * the constructor. Adding a new exam type now only requires one new map entry per lookup kind.
 */
@Service
public class ExamHubServiceImpl implements ExamHubService {

    private final Map<String, Supplier<List<?>>> allDataFetchers = new HashMap<>();
    private final Map<String, Function<String, List<?>>> byGradeFetchers = new HashMap<>();

    public ExamHubServiceImpl(MidtermOneRepository midterm1Rep,
                              MidtermTwoRepository midterm2Rep,
                              MidtermThreeRepository midterm3Rep,
                              QuarterlyRepository quarterlyRep,
                              HalfYearlyRepository halfYearlyRep,
                              AnnualRepository annualRep) {
        allDataFetchers.put("midterm1", midterm1Rep::findAll);
        allDataFetchers.put("midterm2", midterm2Rep::findAll);
        allDataFetchers.put("midterm3", midterm3Rep::findAll);
        allDataFetchers.put("quarterly", quarterlyRep::findAll);
        allDataFetchers.put("halfyearly", halfYearlyRep::findAll);
        allDataFetchers.put("annual", annualRep::findAll);

        byGradeFetchers.put("midterm1", midterm1Rep::findByStudentGrade);
        byGradeFetchers.put("midterm2", midterm2Rep::findByStudentGrade);
        byGradeFetchers.put("midterm3", midterm3Rep::findByStudentGrade);
        byGradeFetchers.put("quarterly", quarterlyRep::findByStudentGrade);
        byGradeFetchers.put("halfyearly", halfYearlyRep::findByStudentGrade);
        byGradeFetchers.put("annual", annualRep::findByStudentGrade);
    }

    @Override
    @Transactional(readOnly = true)
    public List<?> getAllData(String examName) {
        Supplier<List<?>> fetcher = allDataFetchers.get(examName);
        if (fetcher == null) {
            throw new IllegalArgumentException("Invalid exam name: " + examName);
        }
        return fetcher.get();
    }

    @Override
    @Transactional(readOnly = true)
    public List<?> getAllDataByGrade(String examName, String studentGrade) {
        Function<String, List<?>> fetcher = byGradeFetchers.get(examName);
        if (fetcher == null) {
            throw new IllegalArgumentException("Invalid exam name: " + examName);
        }
        return fetcher.apply(studentGrade);
    }
}

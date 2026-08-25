import { format } from 'date-fns';
import { useEffect, useState, useRef } from 'react';
import { toast } from 'sonner';
import * as ApiHub from '../utilities/ApiHub';
import * as SharedUtilities from '../utilities/SharedUtilities';
import * as importData from '../utilities/DataMembers';
import html2pdf from "html2pdf.js";

const ExamList = () => {
    const [RawData, setRawData] = useState([]);
    const [TableData, setTableData] = useState([]);
    const [ActiveExam, setActiveExam] = useState("Mid Term 1");
    const contentRef = useRef();

    useEffect(() => {
        fetchData();
    }, []);

    const fetchData = () => {
        ApiHub.GetAll("school/examschedule").then((data) => {
            setRawData(SharedUtilities.safeSort(data, "exam_date"));
            handleFilterExam("Mid Term 1");
        });
    };

    const generatePDF = () => {
        if (!RawData || RawData.length === 0) {
            toast.error("No data to export");
            return;
        }

        const element = contentRef.current;
        const filename = ActiveExam + " Exam Schedule.pdf";
        const options = {
            filename: filename,
            margin: 0.1,
            html2canvas: { scale: 2 },
            jsPDF: {
                unit: "px",
                format: [794, 1121],
                orientation: "portrait"
            }
        };

        html2pdf().set(options).from(element).save();
    };

    const handleTable = (exam, filteredSchedule) => {
        const grouped = SharedUtilities.groupingItems(filteredSchedule, "exam_grade");
        const grades = importData.grades;
        const MyArr = [];
        for (let i = 0; i < grades.length; i++) {
            const grade = grades[i];
            if (grouped[grade]) {
                MyArr.push(
                    <div key={i} className='filteredexamschedule-examtableContainer'>
                        <div className='filteredexamschedule-examtable' >
                            <h1 className='filteredexamschedule-examtable-title'>{exam} Exam - {grade}</h1>
                            <table>
                                <thead>
                                    <tr>
                                        <th>S.No</th>
                                        <th>Subject Code</th>
                                        <th>Date</th>
                                        <th>Time</th>
                                        <th>Grade</th>
                                        <th>Subject</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    {grouped[grade]?.map((element, index) =>
                                        <tr key={index}>
                                            <td>{index + 1}</td>
                                            <td>{element.exam_subjectcode}</td>
                                            <td>{format(new Date(element.exam_date), "dd-MM-yyyy")}</td>
                                            <td>{element.exam_time}</td>
                                            <td>{element.exam_grade}</td>
                                            <td>{element.exam_subjectname}</td>
                                        </tr>)}
                                </tbody>
                            </table>
                        </div>
                    </div>
                )
            }
        }
        // Single state update after building the complete array
        setTableData(MyArr);
    }

    const handleFilterExam = (exam) => {
        setActiveExam(exam);
        const filteredSchedule = RawData.filter((element) => element.exam_type === exam)
        handleTable(exam, filteredSchedule);
    }

    return (
        <div className="filteredexamschedule">
            <div className="examfilters">
                <p className='examfilters-title'>Exam List</p>
                <div className="exam-list">
                    {importData.exams.map((exam) => (
                        <button key={exam} className='exam-list-Bn' onClick={(e) => handleFilterExam(exam)}>{exam}</button>
                    ))}
                </div>
            </div>
            <div className="examSchedule-DownloadDiv">
                <button className="examSchedule-Download" onClick={generatePDF}>Download</button>
            </div>
            <div className='examfilters-ContentDiv' ref={contentRef}>
                {TableData.length != 0 ? (TableData) : (
                    <div className='errorBox'>
                        <p className='errorBox-massage'>Exams are not yet scheduled</p>
                    </div>
                )}
            </div>
        </div>
    )
}

export default ExamList;

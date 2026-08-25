import { lazy, Suspense } from 'react';
import { BrowserRouter, Route, Routes } from "react-router-dom";
import { Toaster } from "sonner";

// import URL
import * as url from "./utilities/urlController";

// Admin pages
const Admin = lazy(() => import('./components/Admin/Admin'));
const School = lazy(() => import('./components/School/School'));
const Student = lazy(() => import('./components/Student/Student'));
const Teacher = lazy(() => import('./components/Teacher/Teacher'));

// Credential
import Login from "./components/Credential/Login";
const ChangePassword = lazy(() => import('./components/Credential/ChangePassword'));
const TeacherProfile = lazy(() => import('./components/Credential/Profile').then(module => ({ default: module.TeacherProfile })));
const StudentProfile = lazy(() => import('./components/Credential/Profile').then(module => ({ default: module.StudentProfile })));

// import PAGES
import { Homepage } from "./components/HomePageFooter";
import LeftSliter from "./components/LeftSliter";
import Header from "./components/NavBar";
import PrivateComponents from "./components/PrivateComponents";
const TeacherAdd = lazy(() => import('./components/Teacher/TeacherDash').then(module => ({ default: module.TeacherAdd })));
const TeacherList = lazy(() => import('./components/Teacher/TeacherDash').then(module => ({ default: module.TeacherList })));
const AssessmentForm = lazy(() => import('./components/Teacher/AssessmentForm').then(module => ({ default: module.AssessmentForm })));
const AssessmentSubmittedList = lazy(() => import('./components/Teacher/AssessmentForm').then(module => ({ default: module.AssessmentSubmittedList })));
const UpcomingAssessments = lazy(() => import('./components/Student/UpcomingEvents').then(module => ({ default: module.UpcomingAssessments })));
const UpcomingExams = lazy(() => import('./components/Student/UpcomingEvents').then(module => ({ default: module.UpcomingExams })));
const StudentReportUpload = lazy(() => import('./components/Student/StudentReport').then(module => ({ default: module.StudentReportUpload })));
const StudentReportView = lazy(() => import('./components/Student/StudentReport').then(module => ({ default: module.StudentReportView })));
const StudentOverAllView = lazy(() => import('./components/Student/StudentOverAll').then(module => ({ default: module.StudentOverAllView })));
const StudentAdd = lazy(() => import('./components/Student/StudentAdmitionForm').then(module => ({ default: module.StudentAdd })));
const AttendanceForm = lazy(() => import('./components/Student/AttendanceEnquiry').then(module => ({ default: module.AttendanceForm })));
const AttendanceList = lazy(() => import('./components/Student/AttendanceEnquiry').then(module => ({ default: module.AttendanceList })));
const MedicalIssues = lazy(() => import('./components/School/MedicalIssues'));
const ExamList = lazy(() => import('./components/ExamList'));
const Exam_Schedulle = lazy(() => import('./components/School/Exam_Schedulle'));
// R17: dev-only scaffolding route, gated behind the dev flag so it is excluded from production bundles
const TestScreen = lazy(() => import.meta.env.DEV
  ? import('./components/Test/TestScreen')
  : Promise.resolve({ default: () => null }));

// import CSS
import "./App.css";
import "./assets/css/Admin.css";
import "./assets/css/Assessment.css";
import "./assets/css/AttendanceEnquiry.css";
import "./assets/css/Credential.css";
import "./assets/css/HomePageFooter.css";
import "./assets/css/LeftSliter.css";
import "./assets/css/Login.css";
import "./assets/css/MediaControl.css";
import "./assets/css/MedicalIssues.css";
import "./assets/css/NavBar.css";
import './assets/css/Pagination.css';
import "./assets/css/School.css";
import "./assets/css/StudentOverAll.css";
import "./assets/css/StudentReport.css";
import "./assets/css/TeacherDash.css";

// Moved component definitions before App for clarity and proper hoisting
const Page404 = () => {
  return (
    <div className="page404Div">
      <h1>404 - Page not found</h1>
    </div>
  )
};

const LoadingScreen = () => {
  return (
    <main className="main-container">
      <div className='loadingScreenDiv'>
        <h1>Loading...</h1>
      </div>
    </main>
  );
};

function App() {

  return (
    <>
      <Toaster expand={true} richColors position='top-right' />
      <BrowserRouter>
        <Header />
        <LeftSliter />
        <Suspense fallback={<LoadingScreen />}>
          <Routes>
            <Route path="/" element={<Homepage />} />
            <Route path={url.login} element={<Login />} />
            <Route path={"/*"} element={<Page404 />} />

            <Route element={<PrivateComponents allowedRoles={["ROLE_TEACHER", "ROLE_ADMIN"]} />}>
              <Route path={url.teacherprofile} element={<TeacherProfile />} />
              <Route path={url.teacherlist} element={<TeacherList />} />
              <Route path={url.assessmentform} element={<AssessmentForm />} />
              <Route path={url.studentlist} element={<StudentOverAllView />} />
              <Route path={url.attendancelist} element={<AttendanceList />} />
              <Route path={url.attendanceform} element={<AttendanceForm />} />
              <Route path={url.assessmentsubmittedlist} element={<AssessmentSubmittedList />} />
              <Route path={url.studentadd} element={<StudentAdd />} />
              <Route path={url.studentreportupload} element={<StudentReportUpload />} />
              <Route path={url.examlist} element={<ExamList />} />
              <Route path={url.examschedulle} element={<Exam_Schedulle />} />
              <Route path={url.medicalssues} element={<MedicalIssues />} />
            </Route>

            <Route element={<PrivateComponents allowedRoles={["ROLE_STUDENT", "ROLE_ADMIN"]} />}>
              <Route path={url.studentprofile} element={<StudentProfile />} />
              <Route path={url.upcomingexams} element={<UpcomingExams />} />
              <Route path={url.upcomingassessments} element={<UpcomingAssessments />} />
            </Route>

            <Route element={<PrivateComponents allowedRoles={["ROLE_TEACHER", "ROLE_STUDENT", "ROLE_ADMIN"]} />}>
              <Route path={url.studentreportview} element={<StudentReportView />} />
              <Route path={url.changepassword} element={<ChangePassword />} />
            </Route>

            <Route element={<PrivateComponents allowedRoles={["ROLE_ADMIN"]} />}>
              <Route path="/testscreen" element={<TestScreen />} />
              <Route path={"/admin"} element={<Admin />} />

              <Route path={url.school} element={<School />} />
              <Route path={url.teacher} element={<Teacher />} />
              <Route path={url.teacheradd} element={<TeacherAdd />} />
              <Route path={url.student} element={<Student />} />
            </Route>
          </Routes>
        </Suspense>
      </BrowserRouter >
    </>
  );
}

export default App;

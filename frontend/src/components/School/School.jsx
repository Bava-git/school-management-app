import FeatureMenu from '../../utilities/FeatureMenu';
import { AttendanceForm, AttendanceList } from '../Student/AttendanceEnquiry';
import Exam_Schedulle from './Exam_Schedulle';
import Leave_Management from './Leave_Management';

const School = () => (
    <FeatureMenu
        items={[
            { label: "Exam Schedulle", element: <Exam_Schedulle /> },
            { label: "Leave Management", element: <Leave_Management /> },
            { label: "Attendance List", element: <AttendanceList /> },
            { label: "Attendance Form", element: <AttendanceForm /> }
        ]}
    />
);

export default School;

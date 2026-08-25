import FeatureMenu from '../../utilities/FeatureMenu';
import { StudentAdd } from './StudentAdmitionForm';
import { StudentOverAllView } from './StudentOverAll';
import { UpcomingAssessments, UpcomingExams } from './UpcomingEvents';

const Student = () => (
    <FeatureMenu
        items={[
            { label: "New  Student", element: <StudentAdd /> },
            { label: "Student Over All View", element: <StudentOverAllView /> },
            { label: "Upcoming Exams", element: <UpcomingExams /> },
            { label: "Upcoming Assessments", element: <UpcomingAssessments /> }
        ]}
    />
);

export default Student;

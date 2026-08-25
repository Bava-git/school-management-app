import FeatureMenu from '../../utilities/FeatureMenu';
import { TeacherAdd, TeacherList } from './TeacherDash';
import { AssessmentForm, AssessmentSubmittedList } from './AssessmentForm';
import ExamList from '../ExamList';

const Teacher = () => (
    <FeatureMenu
        items={[
            { label: "New  Teacher", element: <TeacherAdd /> },
            { label: "Teacher List", element: <TeacherList /> },
            { label: "Assessment Form", element: <AssessmentForm /> },
            { label: "Exam List", element: <ExamList /> }
        ]}
    />
);

export default Teacher;

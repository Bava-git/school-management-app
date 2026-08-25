import FeatureMenu from '../../utilities/FeatureMenu';
import AccountEnquiry from './AccountEnquiry';

const Admin = () => (
    <FeatureMenu
        items={[
            { label: "Account Enquiry", element: <AccountEnquiry /> }
        ]}
    />
);

export default Admin;

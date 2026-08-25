import { useState } from 'react';

/**
 * R7: generic menu shell shared by the Admin/School/Student/Teacher panels.
 * items: [{ label: string, element: JSX }]
 */
const FeatureMenu = ({ items }) => {
    const [selected, setSelected] = useState(null);

    return (
        <div className="adminDivs">
            <div className="adminactionlist">
                <div className='adminactionlist-field'>
                    {items.map(({ label, element }, index) => (
                        <a key={index} href="#"
                            onClick={(event) => { event.preventDefault(); setSelected(element); }}
                            className='adminactionlist-field-item'>{label}</a>
                    ))}
                </div>
            </div>
            <div className='adminOutDisplay'>
                {selected}
            </div>
        </div>
    );
};

export default FeatureMenu;

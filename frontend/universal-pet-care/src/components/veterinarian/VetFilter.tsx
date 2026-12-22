import React from "react";
import { Form, InputGroup } from "react-bootstrap";

const VetFilter = ({
    specialization = [],
    selectedSpecialization,
    onSelectSpecialization,
    onClearFilters,
}) => {
    return (
        <InputGroup>
            <InputGroup.Text>Filter by specialization</InputGroup.Text>
            <Form.Select
                className="form-control"
                value={selectedSpecialization}
                onChange={(e) => onSelectSpecialization(e.target.value)}>
                    <option value=''>Select specialization</option>
            </Form.Select>
        </InputGroup>
    )
}

export default VetFilter;
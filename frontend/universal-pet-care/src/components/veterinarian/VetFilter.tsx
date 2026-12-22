import React from "react";
import { Button, Form, InputGroup } from "react-bootstrap";

const VetFilter = ({
    specialization = [],
    selectedSpecialization,
    onSelectSpecialization,
    onClearFilters,
}) => {
    return (
        <InputGroup className="bb-4">
            <InputGroup.Text>Filter by specialization</InputGroup.Text>
            <Form.Select
                className="form-control"
                value={selectedSpecialization}
                onChange={(e) => onSelectSpecialization(e.target.value)}>
                    <option value=''>Select specialization</option>
                    {specialization.map((specialization, index) => (
                        <option key={index} value={specialization}>
                            {specialization}
                        </option>
                    ))}
            </Form.Select>
            <Button variant="secondary" onClick={onClearFilters}>
                Clear Filter
            </Button>
        </InputGroup>
    )
}

export default VetFilter;
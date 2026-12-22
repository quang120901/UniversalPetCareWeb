import React from "react";
import { Button, Form, InputGroup } from "react-bootstrap";

const VetFilter = ({
    specializations = [],
    selectedSpecialization,
    onSelectSpecialization,
    onClearFilters,
}) => {
    return (
        <InputGroup className="mb-4">
            <InputGroup.Text>Filter by specialization</InputGroup.Text>
            <Form.Select
                className="form-control"
                value={selectedSpecialization}
                onChange={(e) => onSelectSpecialization(e.target.value)}>
                    <option value=''>Select specialization</option>
                    {specializations.map((specialization, index) => (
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
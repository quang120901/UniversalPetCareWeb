import React from "react";
import { Col, Container, Form, InputGroup, Row } from "react-bootstrap";

const AppointmentFilter = ({
    statuses = [],
    selectedStatus,
    onSelectStatus,
    onClearFilters,
}) => {
    return (
        <Container>
            <Row>
                <Col>
                    <Form>
                        <Form.Group>
                            <Form.Label>Filter appointments by status:</Form.Label>
                            <InputGroup>
                                <Form.Select
                                    value={selectedStatus}
                                    onChange={(e) => onSelectStatus(e.target.value)}>
                                    <option value="all">all</option>
                                    {statuses.map((status, index) => (
                                        <option key={index} value={status}>
                                            {status}
                                        </option>
                                    ))}
                                </Form.Select>
                            </InputGroup>
                        </Form.Group>
                    </Form>
                </Col>
            </Row>
        </Container>
    )
}

export default AppointmentFilter
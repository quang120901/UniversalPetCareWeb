import React, { useEffect, useState } from "react";
import UseMessageAlerts from "../hooks/UseMessageAlerts";
import { Col, OverlayTrigger, Row, Table, Tooltip } from "react-bootstrap";
import { Link } from "react-router-dom";
import { BsEyeFill } from "react-icons/bs";
import AlertMessage from "../common/AlertMessage";

const PatientComponent = () => {
    const [patients, setPatients] = useState([]);

    const {
        successMessage,
        setSuccessMessage,
        errorMessage,
        setErrorMessage,
        showSuccessAlert,
        setShowSuccessAlert,
        showErrorAlert,
        setShowErrorAlert,
    } = UseMessageAlerts();

    const fetchPatients = async () => {
        try {
            const response = await getPatients();
            setPatients(response.data)
        } catch (error) {
            setErrorMessage(error.message);
            setShowErrorAlert(true);
        }
    };

    useEffect(() => {
        fetchPatients();
    }, []);

    return (
        <main>
            <h5>List of Patients</h5>
            <Row>
                <Col>The patients filter component is coming here:</Col>
                <Col>
                    {showErrorAlert && (
                        <AlertMessage type='danger' message={errorMessage} />
                    )}
                    {showErrorAlert && (
                        <AlertMessage type='success' message={successMessage} />
                    )}
                </Col>
            </Row>
            <Table bordered hover striped>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>First Name</th>
                        <th>Last Name</th>
                        <th>Email</th>
                        <th>Mobile</th>
                        <th>Gender</th>
                        <th>Registered on</th>
                        <th colSpan={2}>Action</th>
                    </tr>
                </thead>
                <tbody>
                    {patients.map((patient, index) => (
                        <tr key={index}>
                            <td>{patient.id}</td>
                            <td>{patient.firstName}</td>
                            <td>{patient.lastName}</td>
                            <td>{patient.email}</td>
                            <td>{patient.phoneNumber}</td>
                            <td>{patient.gender}</td>
                            <td>{patient.createdAt}</td>
                            <td>
                                <OverlayTrigger
                                    overlay={
                                        <Tooltip id={`tooltip-view-${index}`}>
                                            View patient details
                                        </Tooltip>
                                    }>
                                    <Link
                                        to={`/user-dashboard/${patient.id}/my-dashboard`}
                                        className="text-info">
                                        <BsEyeFill />
                                    </Link>
                                </OverlayTrigger>
                            </td>
                        </tr>
                    ))}
                </tbody>
            </Table>
        </main>
    )
}

export default PatientComponent;
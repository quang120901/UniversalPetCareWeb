import React, { useEffect, useState } from "react";
import UseMessageAlerts from "../hooks/UseMessageAlerts";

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
        <div>

        </div>
    )
}

export default PatientComponent;
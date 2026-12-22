import React, { useEffect, useState } from "react";
import UseMessageAlerts from "../hooks/UseMessageAlerts";
import { getVeterinarians } from "../veterinarian/VeterinarianService";

const VeterinarianComponent = () => {
    const [veterinarians, setVeterinarians] = useState([]);
    const [showDeleteModal, setShowDeleteModal] = useState(false);
    const [vetToDelete, setVetToDelete] = useState(null);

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

    const fetchVeterinarians = () => {
        getVeterinarians()
            .then((data) => {
                setVeterinarians(data.data);
            })
            .catch((error) => {
                setErrorMessage(error.message);
                setShowErrorAlert(true);
            })
    }
    
    useEffect(() => {
        fetchVeterinarians();
    }, []);

    return (
        <div>

        </div>
    )
}

export default VeterinarianComponent;
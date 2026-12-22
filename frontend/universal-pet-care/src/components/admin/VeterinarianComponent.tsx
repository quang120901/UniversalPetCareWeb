import React, { useEffect, useState } from "react";
import UseMessageAlerts from "../hooks/UseMessageAlerts";
import { getVeterinarians } from "../veterinarian/VeterinarianService";
import { deleteUser } from "../user/UserService";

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

    const handleDeleteAccount = async () => {
        if(vetToDelete) {
            try {
                const response = await deleteUser(vetToDelete);
                setSuccessMessage(response.message);
                setShowDeleteModal(false);
                setShowSuccessAlert(true);
                fetchVeterinarians()
            } catch (error) {
                setErrorMessage(error.message);
                setShowErrorAlert(true);
            }
        }
    }

    const handleShowDeleteModal = (vetId) => {
        setVetToDelete(vetId);
        setShowDeleteModal(true);
    }

    return (
        <div>

        </div>
    )
}

export default VeterinarianComponent;
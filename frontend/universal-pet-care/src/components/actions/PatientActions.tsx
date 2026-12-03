import React, { useState } from "react";
import ActionButtons from "./ActionButtons";

const PatientActions = ({ onCancel, onUpdate, isDisabled, appointment }) => {
    const [isProcessing, setIsProcessing] = useState(false);
    const [showUpdateModal, setShowUpdateModal] = useState(false);

    const handleActionClick = (actionType) => {
        setIsProcessing(true);
        try {
            if (actionType === "Update") {
                setShowUpdateModal(true);
            } else {
                onCancel();
            }
        } catch (error) {
            console.error(error);
        }

    }

    return (
        <section className="d-flex justify-content-end gap-2 mt-2 mb-2">
            <ActionButtons
                title={"Update Appointment"}
                variant={"warning"}
                onClick={() => handleActionClick("Update")}
                disabled={isDisabled}
                isProcessing={isProcessing}
            />
            <ActionButtons
                title={"Cancel Appointment"}
                variant={"danger"}
                onClick={() => handleActionClick("Cancel")}
                disabled={isDisabled}
                isProcessing={isProcessing}
            />
        </section>
    );
};

export default PatientActions;
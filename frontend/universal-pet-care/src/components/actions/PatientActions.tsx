import React, { useState } from "react";

const PatientActions = ({ onCancel, onUpdate, isDisabled }) => {
    const [isProcessing, setIsProcessing] = useState(false);
    const handleActionClick = (actionType) => {
        setIsProcessing(true);
        if(actionType === "Update") {
            onUpdate()
                .then(() => {
                    setIsProcessing(false); // Reset loading state on success
                })
                .catch(() => {
                    setIsProcessing(false); // Reset loading state on failure
                });
        } else {
            onCancel()
                .then(() => {
                    setIsProcessing(false); // Reset loading state on success
                })
                .catch(() => {
                    setIsProcessing(false); // Reset loading state on failure
                });
        }
    }

    return (
        <div>

        </div>
    );
};

export default PatientActions;
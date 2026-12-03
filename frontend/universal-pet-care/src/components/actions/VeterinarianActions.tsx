import React, { useState } from "react";
import ActionButtons from "./ActionButtons";

const VeterinarianActions = ({ onCancel, onUpdate, isDisabled }) => {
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
            <ActionButtons
            title={"Update Appointment"}
            variant={"danger"}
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
        </div>
    );
};

export default VeterinarianActions;
import React, { useState } from "react";
import { verifyEmail } from "./AuthService";

const EmailVerification = () => {
    const [verificationMessage, setVerificationMessage] = useState(
        "Verifying your email, please wait...."
    );
    const [alertType, setAlertType] = useState("alert-info");
    const [isProcessing, setIsProcessing] = useState(false);

    const verityEmail = async (token) => {
        setIsProcessing(true);
        try {
            const response = await verifyEmail(token);
            switch (response.message) {
                case "VALID":
                    setVerificationMessage(
                        "Your email has been successfully verified, you can proceed to login."
                    );
                    setAlertType("alert-success");
                    break;
                case "VERIFIED":
                    setVerificationMessage(
                        "This email has already been verified, please proceed to login."
                    );
                    setAlertType("alert-info");
                    break;
                default:
                    setVerificationMessage("An unexpected error occurred.");
                    setAlertType("alert-danger");
            }
        } catch (error) {
            if(error.response) {
                const { message } = error.response.data;

                if(message && message === "INVALID") {
                    setVerificationMessage("This verification link is invalid.");
                    setAlertType("alert-danger");
                } else {
                    setVerificationMessage(
                        "This verification link has expired, please try again."
                    );
                    setAlertType("alert-waring");
                }
            } else {
                    setVerificationMessage("Failed to connect to the server.");
                    setAlertType("alert-danger");
                }
        } finally {
            setIsProcessing(false) // Stop loading regardless of the outcome
        }
    }

    return(
        <div></div>
    )
};

export default EmailVerification;
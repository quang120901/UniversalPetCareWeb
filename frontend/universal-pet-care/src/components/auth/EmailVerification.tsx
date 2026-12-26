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
            }
        } catch (error) {
            
        }
    }

    return(
        <div></div>
    )
};

export default EmailVerification;
import React, { useEffect, useState } from "react";

const AppointmentChart = () => {
    const [appointmentData, setApointmentData] = useState([]);
    const [errorMessage, setErrorMessage] = useState("");

    useEffect(() => {
        const getAppointmentsInfo = async () => {
            try {
                const response = await getApointmentsSummary();
            } catch (error) {
                setErrorMessage(error.message);
            }
        };
        getAppointmentsInfo()
    }, []);

    return (
        <div>

        </div>
    )
}

export default AppointmentChart;
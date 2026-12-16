import React, { useEffect, useState } from "react";
import CustomPieChart from "./CustomPieChart";
import { getAppointmentsSummary } from "../appointment/AppointmentService";

const AppointmentChart = () => {
    const [appointmentData, setApointmentData] = useState([]);
    const [errorMessage, setErrorMessage] = useState("");

    useEffect(() => {
        const getAppointmentsInfo = async () => {
            try {
                const response = await getAppointmentsSummary();
                setApointmentData(response.data);
            } catch (error) {
                setErrorMessage(error.message);
            }
        };
        getAppointmentsInfo()
    }, []);

    return (
        <div>
            <h5 className="mb-4 chart-title">Appointments</h5>
            <CustomPieChart data={appointmentData} />
        </div>
    )
}

export default AppointmentChart;
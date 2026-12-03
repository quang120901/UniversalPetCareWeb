import React, { useState } from "react";

const AppointmentUpdateModal = ({
    show,
    handleClose,
    appointment,
    handleUpdate,
}) => {
    const [appointmentDate, setAppointmentDate] = useState(new Date(appointment.appointmentDate));
    const [appointmentTime, setApopintmentTime] = useState(
        new Date(
            `${appointment.appointmentDate}T${appointment.appointmentTime}`
        )
    )
    const [reason, setReason] = useState(appointment.reason);

    const handleSubmit = () => {
        const updatedAppointment = {
            ...appointment,
            appointmentDate: appointmentDate.toISOString().split("T")[0],
            appointmentTime: appointmentTime
                .toTimeString()
                .split(" ")[0]
                .substring(0, 5),
            reason,
        };
        handleUpdate(updatedAppointment);
    };

    return (
        <div>

        </div>
    )
}

export default AppointmentUpdateModal
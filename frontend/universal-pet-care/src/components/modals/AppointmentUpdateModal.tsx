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

    return (
        <div>

        </div>
    )
}

export default AppointmentUpdateModal
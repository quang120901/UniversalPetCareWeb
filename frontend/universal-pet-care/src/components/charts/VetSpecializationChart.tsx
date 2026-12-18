import React, { useEffect, useState } from "react";
import { generateColor } from "../utils/utilities";

const VetSpecializationChart = () => {
    const [vetSpecialization, setVetSpecialization] = useState([]);
    const [errorMessage, setErrorMessage] = useState("");

    useEffect(() => {
        const fetchVeterinariansAndProcessData = async () => {
            try {
                const response = await aggregateVetBySpecialization();
                const veterinarians = response;
                const processedData = veterinarians.map((vet) => ({
                    ...vet,
                    color: generateColor(vet.specialization),
                }));
                setVetSpecialization(processedData);
            } catch (error) {
                setErrorMessage(error.message);
            }
        };
        fetchVeterinariansAndProcessData();
    })

    return (
        <div>

        </div>
    )
}

export default VetSpecializationChart;
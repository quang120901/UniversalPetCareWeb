import React, { useEffect, useState } from "react";
import { generateColor } from "../utils/utilities";
import { BarChart, ResponsiveContainer, XAxis, YAxis } from "recharts";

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
        <ResponsiveContainer width={"80%"} height={400}>
            <h5 className="mb-4 mt-4 chart-title">Veterinarians by Specialization</h5>
            <BarChart data={vetSpecialization}>
                <XAxis
                    dataKey="specialization"
                    angle={-30}
                    textAnchor="end"
                    height={70}
                />
                <YAxis/>
            </BarChart>
        </ResponsiveContainer>
    )
}

export default VetSpecializationChart;
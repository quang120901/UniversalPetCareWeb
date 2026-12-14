import React, { useEffect, useState } from "react";
import { countPatients, countUsers, countVeterinarians } from "../../user/UserService";

const AdminOverview = () => {
    const [userCount, setUserCount] = useState(0);
    const [veterinarianCount, setVeterinarianCount] = useState(0);
    const [patientCount, setPatientCount] = useState(0);

    useEffect(() => {
        const fetchCounts = async () => {
            try {
                const usrCount = await countUsers;
                const vetCount = await countVeterinarians;
                const patCount = await countPatients;
                setUserCount(usrCount);
                setVeterinarianCount(vetCount);
                setPatientCount(patCount)
            } catch (error) {
                console.error("Error fetching counts:", error);
            }
        }

        fetchCounts();
    }, []);
 
    return (
        <main>
            <h5 className="chart-title">Activities Overview</h5>
        </main>
    )
}

export default AdminOverview
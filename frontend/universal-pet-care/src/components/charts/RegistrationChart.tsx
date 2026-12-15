import React, { useEffect, useState } from "react";

const RegistrationChart = () => {
    const [userData, setUserData] = useState([]);
    const [errorMessage, setErrorMessage] = useState(null);

    useEffect(() =>{
        const getUsers = async () => {
            try {
                const response = await getAggregatedUsersRegistration();
                const userData = response.data;
                console.log(userData);
                //Transform the backend data into the desired format
                const transformedData = Object.entries(userData).map(
                    ([month, counts]) => {
                        return {
                            name: month,
                            Veterinarians: counts.VET || 0,
                            Patients: counts.PATIENT || 0,
                        };
                    }
                );
                setUserData(transformedData);
            } catch (error) {
                setErrorMessage(error.message);
            }
        }
        getUsers();
    }, []);

    return (
        <div>

        </div>
    )
}

export default RegistrationChart;
import React, { useEffect, useState } from "react";

const useColorMapping = () => {
    const [colors, setColors] = useState({})
    useEffect(() => {
        const rootStyle = getComputedStyle(document.documentElement)
        setColors({
            "on-going" : rootStyle.getPropertyValue("--color-on-going"),
            "up-coming" : rootStyle.getPropertyValue("--color-up-coming"),
            completed: rootStyle.getPropertyValue("--color-completed"),
            "not-approved": rootStyle.getPropertyValue("--color-not-approved"),
            cancelled: rootStyle.getPropertyValue("--color-cancelled"),
            "waiting-for-approval": rootStyle.getPropertyValue(
                "--color-waiting-for-approval"
            ),
        })
    })

    return (
        <div>

        </div>
    )
}

export default useColorMapping
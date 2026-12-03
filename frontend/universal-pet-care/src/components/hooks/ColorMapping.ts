import React, { useEffect, useState } from "react";

const useColorMapping = () => {
    const [colors, setColors] = useState({})
    useEffect(() => {
        const rootStyle = getComputedStyle(document.documentElement)
        setColors({
            "on-going" : rootStyle.getPropertyValue("--color-on-going"),
            "up-coming" : rootStyle.getPropertyValue("--color-up-coming"),
        })
    })

    return (
        <div>

        </div>
    )
}

export default useColorMapping
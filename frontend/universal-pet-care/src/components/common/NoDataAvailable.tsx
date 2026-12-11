import React from "react";

const NoDataAvailable = ({ dataType, message }) => {
    return (
        <div className="text-center mt-5">
            <p>No {dataType} at available at the moment</p>
            {errorMessage && <p className="text-danger">{ errorMessage }</p>}
        </div>
    )
}

export default NoDataAvailable
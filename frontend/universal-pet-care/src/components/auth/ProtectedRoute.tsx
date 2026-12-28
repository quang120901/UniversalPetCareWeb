import React from "react";
import { Navigate, useLocation } from "react-router-dom";

const ProtectedRoute = ({ children, allowedRoles = [], useOutlet = false }) => {
    const isAuthenticated = localStorage.getItem("authToken");
    const userRoles = JSON.parse(localStorage.getItem("userRoles")) || [];
    const location = useLocation();

    if(!isAuthenticated) {
        // Redirect to login and remember the last location
        return <Navigate to='/login' state={{ from: location }} replace />
    }

    const userRolesLower = userRoles.map((role) => role.toLowerCase());
    const allowedRolesLower = allowedRoles.map((role) => role.toLowerCase());

    const isAuthorized = userRolesLower.some((userRole) =>
        allowedRolesLower.includes(userRole)
    );

    return (
        <div></div>
    )
}

export default ProtectedRoute;
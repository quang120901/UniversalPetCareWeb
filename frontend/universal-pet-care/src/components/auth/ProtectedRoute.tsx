import React from "react";
import { useLocation } from "react-router-dom";

const ProtectedRoute = ({ children, allowedRoles = [], useOutlet = false }) => {
    const isAuthenticated = localStorage.getItem("authToken");
    const userRoles = JSON.parse(localStorage.getItem("userRoles")) || [];
    const location = useLocation();

    return (
        <div></div>
    )
}

export default ProtectedRoute;
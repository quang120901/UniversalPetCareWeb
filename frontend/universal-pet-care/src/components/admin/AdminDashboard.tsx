import React, { useState } from "react";
import AdminOverview from "./AdminOverview";

const AdminDashboard = () => {
    const [openSidebarToggle, setOpenSidebarToggle] = useState(false);
    const [activeContent, setActiveContent] = useState("overview");

    const OpenSidebar = () => {
        setOpenSidebarToggle(!openSidebarToggle);
    };

    const handleNavigate = (component) => {
        setActiveContent(component);
    };

    return (
        <div>
            <AdminOverview />
        </div>
    )
}

export default AdminDashboard;
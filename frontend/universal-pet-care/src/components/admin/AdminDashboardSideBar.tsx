import React from "react";
import { BsFillHospitalFill, BsGrid1X2Fill, BsX } from "react-icons/bs";

const AdminDashboardSideBar = ({
    openSidebarToggle,
    OpenSidebar,
    onNavigate,
    activeTab,
}) => {
    return (
        <aside id="sidebar" className={openSidebarToggle ? "sidebar-responsive" : ""}>
            <div className="sidebar-title">
                <div className="sidebar-brand">
                    <BsFillHospitalFill className="icon-header" /> UniPet Care
                </div>
                <span className="icon icon-close" onClick={OpenSidebar}>
                    <BsX />
                </span>
            </div>
            
            <ul>
                <li className={`sidebar-list-item ${activeTab === "overview" ? "active" : ""}`}
                    onClick={() => onNavigate("overview")}>
                    <a href="#">
                        <BsGrid1X2Fill className="icon" /> Dashboard Overview
                    </a>
                </li>
            </ul>
        </aside>
    )
}

export default AdminDashboardSideBar;
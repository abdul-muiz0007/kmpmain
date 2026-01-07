import {useEffect, useState} from "react";
import {Resource, Lead, UserBridge as KotlinUserBridge} from "shared";

const Dashboard = () => {
    const [leads, setLeads] = useState<Lead[]>([]);
    const [isAdmin, setIsAdmin] = useState(false);

    useEffect(() => {
        const rawUser = localStorage.getItem("user");
        if (!rawUser) return;

        const user = JSON.parse(rawUser);
        if (user?.role === "admin") setIsAdmin(true);
    }, []);

    useEffect(() => {
        const fetchLeads = async () => {
            try {
                const response: Resource<Lead[]> = await KotlinUserBridge.getInstance().getLeads();
                response
                    .onSuccess(leads => {
                        console.log(leads);
                        const jsLeads = leads.array_1 as Lead[];
                        setLeads(jsLeads);
                    })
                    .onFail(error => {
                        console.log(error);
                    })
            } catch (err) {
                console.error("Error fetching leads:", err);
            }
        };

        fetchLeads();
    }, []);

    const getCountByStatus = (status: string) =>
        leads.filter(lead => lead.status === status).length;

    return (
        <div>
            <h1 className="mb-4">Dashboard</h1>

            <div className="row mb-4">
                <div className="col-md-3">
                    <div className="card text-white bg-primary mb-3">
                        <div className="card-body">
                            <h5 className="card-title">Total Leads</h5>
                            <p className="card-text fs-4">{leads.length}</p>
                        </div>
                    </div>
                </div>
                {["New", "Contacted", "Qualified", "Won", "Lost"].map((status) => (
                    <div className="col-md-3" key={status}>
                        <div className="card text-white bg-secondary mb-3">
                            <div className="card-body">
                                <h6 className="card-title">{status}</h6>
                                <p className="card-text fs-5">{getCountByStatus(status)}</p>
                            </div>
                        </div>
                    </div>
                ))}
            </div>

            <h4>Recent Leads</h4>
            <ul className="list-group">
                {leads
                    .sort((a, b) => new Date(b.contactDate).getTime() - new Date(a.contactDate).getTime())
                    .slice(0, 5)
                    .map((lead) => (
                        <li className="list-group-item" key={lead._id}>
                            {lead.name} — {lead.status} —{" "}
                            {new Date(lead.contactDate).toLocaleDateString()}
                        </li>
                    ))}
            </ul>
        </div>
    );
};

export default Dashboard;

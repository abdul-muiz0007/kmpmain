import {useEffect, useState} from "react";
import {useParams, useNavigate} from "react-router-dom";
import {Lead, Resource, UserBridge as KotlinUserBridge} from "shared";

const LeadDetails = () => {
    const {id} = useParams();
    const navigate = useNavigate();
    const [lead, setLead] = useState<Lead | null>(null);
    const [status, setStatus] = useState("");

    useEffect(() => {
        fetchLead();
    }, []);

    const fetchLead = async () => {
        try {
            const response: Resource<Lead> = await KotlinUserBridge.getInstance().getLeadByID(id!!);
            response
                .onSuccess(lead => {
                    console.log(lead);
                    setLead(lead);
                    setStatus(lead.status || "");
                })
                .onFail(error => {
                    console.log(error);
                })
        } catch (err) {
            console.error("Error fetching lead:", err);
        }
    };

    const handleStatusUpdate = async () => {
        try {
            const response: Resource<Boolean> = await KotlinUserBridge.getInstance().updateLead(id!!, status);
            response
                .onSuccess(() => {
                    alert("Lead status updated!");
                    navigate("/leads");
                })
                .onFail(error => {
                    console.log(error);
                })
        } catch (err) {
            console.error("Error updating lead status:", err);
        }
    };

    const handleDeleteLead = async () => {
        if (!window.confirm("Are you sure you want to delete this lead?")) return;
        try {
            const response: Resource<Boolean> = await KotlinUserBridge.getInstance().deleteLead(id!!);
            response
                .onSuccess(() => {
                    alert("Lead deleted successfully!");
                    navigate("/leads");
                })
                .onFail(error => {
                    console.log(error);
                })
        } catch (err) {
            console.error("Error deleting lead:", err);
        }
    };

    if (!lead) return <p>Loading lead details...</p>;

    return (
        <div className="container">
            <h2 className="mb-3">{lead.name}</h2>
            <p>
                <strong>Company:</strong> {lead.company}
            </p>
            <p>
                <strong>Status:</strong> {lead.status}
            </p>
            <p>
                <strong>Contact Date:</strong>{" "}
                {new Date(lead.contactDate).toLocaleDateString()}
            </p>
            {lead.assignedTo && (
                <p>
                    <strong>Assigned To:</strong> {lead.assignedTo}
                </p>
            )}

            <div className="mt-4">
                <label className="form-label">Update Status</label>
                <select
                    className="form-select w-50"
                    value={status}
                    onChange={(e) => setStatus(e.target.value)}
                >
                    <option>New</option>
                    <option>Contacted</option>
                    <option>Qualified</option>
                    <option>Won</option>
                    <option>Lost</option>
                </select>
                <div className="mt-3 d-flex gap-2">
                    <button className="btn btn-success" onClick={handleStatusUpdate}>
                        Save Status
                    </button>
                    <button className="btn btn-danger" onClick={handleDeleteLead}>
                        Delete Lead
                    </button>
                </div>
            </div>
        </div>
    );
};

export default LeadDetails;

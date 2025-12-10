// src/pages/AdminComplaints.jsx
import React, { useEffect, useState } from "react";
import api from "../api/axios";
import StatusChip from "../components/StatusChip";

export default function AdminComplaints(){
  const [complaints, setComplaints] = useState([]);
  const [officers, setOfficers] = useState([]);
  const [filters, setFilters] = useState({ category:"", status:"" });

  useEffect(()=>{ load(); loadOfficers(); }, []);

  async function load(){
    const q = new URLSearchParams();
    if(filters.category) q.set("category", filters.category);
    if(filters.status) q.set("status", filters.status);
    const res = await api.get("/api/admin/complaints?" + q.toString());
    setComplaints(res.data || []);
  }

  async function loadOfficers(){
    const res = await api.get("/api/auth/users");
    setOfficers(res.data.filter(u => u.role === "OFFICER"));
  }

  async function assign(complaintId, officerId){
    if(!officerId) return alert("Select officer");
    await api.put(`/api/admin/complaints/${complaintId}/assign`, { officerId: Number(officerId), priority: "MEDIUM", resolutionDeadline: null });
    alert("Assigned");
    load();
  }

  return (
    <div>
      <div className="mb-4 flex gap-2">
        <input placeholder="Category" className="border p-2 rounded" value={filters.category} onChange={e=>setFilters({...filters, category:e.target.value})} />
        <input placeholder="Status" className="border p-2 rounded" value={filters.status} onChange={e=>setFilters({...filters, status:e.target.value})} />
        <button onClick={load} className="bg-blue-600 text-white px-4 py-2 rounded">Filter</button>
      </div>

      <div className="overflow-x-auto">
        <table className="w-full bg-white rounded">
          <thead className="bg-gray-100">
            <tr>
              <th className="p-2 text-left">ID</th><th className="p-2 text-left">Title</th><th className="p-2 text-left">Category</th>
              <th className="p-2 text-left">Status</th><th className="p-2 text-left">Assign</th><th className="p-2 text-left">Priority</th>
            </tr>
          </thead>
          <tbody>
            {complaints.map(c => (
              <tr key={c.id} className="border-t">
                <td className="p-2">{c.id}</td>
                <td className="p-2">{c.title}</td>
                <td className="p-2">{c.category}</td>
                <td className="p-2"><StatusChip status={c.status} /></td>
                <td className="p-2">
                  <select onChange={(e)=>assign(c.id, e.target.value)} className="border p-1 rounded">
                    <option value="">Assign Officer</option>
                    {officers.map(o => <option key={o.id} value={o.id}>{o.name}</option>)}
                  </select>
                </td>
                <td className="p-2">{c.priority || "LOW"}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}

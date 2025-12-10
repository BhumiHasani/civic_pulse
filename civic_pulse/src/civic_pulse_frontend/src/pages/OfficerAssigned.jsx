// src/pages/OfficerAssigned.jsx
import React, { useEffect, useState } from "react";
import api from "../api/axios";
import { useAuth } from "../context/AuthContext";
import StatusChip from "../components/StatusChip";

export default function OfficerAssigned(){
  const { user } = useAuth();
  const [list, setList] = useState([]);

  useEffect(()=>{ if(user) load(); }, [user]);
  async function load(){ const res = await api.get(`/api/admin/assigned?officerId=${user.id}`); setList(res.data || []); }

  async function resolveComplaint(id){
    const notes = prompt("Resolution notes");
    if (!notes) return;
    const fd = new FormData();
    fd.append("notes", notes);
    await api.post(`/api/admin/complaints/${id}/resolve`, fd, { headers: { "Content-Type": "multipart/form-data" }});
    alert("Resolved");
    load();
  }

  return (
    <div className="space-y-3">
      {list.length === 0 && <div className="text-gray-500">No complaints assigned</div>}
      {list.map(c => (
        <div key={c.id} className="p-3 bg-white rounded shadow flex justify-between">
          <div>
            <div className="font-semibold">{c.title} <span className="text-xs text-gray-400">#{c.id}</span></div>
            <div className="text-sm text-gray-600">{c.description}</div>
            <div className="mt-2 flex gap-2 items-center"><StatusChip status={c.status} /><div className="text-sm text-gray-500">Priority: {c.priority}</div></div>
          </div>
          <div className="flex flex-col gap-2">
            <button onClick={()=>resolveComplaint(c.id)} className="bg-green-600 text-white px-3 py-1 rounded">Resolve</button>
          </div>
        </div>
      ))}
    </div>
  );
}

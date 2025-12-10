import React, { useEffect, useState } from "react";
import api from "../api/axios";
import { useAuth } from "../context/AuthContext";
import StatusChip from "../components/StatusChip";
import StarRating from "../components/StarRating";

export function List(){
  const { user } = useAuth();
  const [list, setList] = useState([]);
  const [openFor, setOpenFor] = useState(null);

  async function load(){ if(!user) return; const res = await api.get(`/complaints/user/${user.id}`); setList(res.data || []); }

  useEffect(()=>{ load(); }, [user]);

  async function submitFeedback(complaintId, payload){
    await api.post("/feedback", { complaintId, rating: payload.rating, comment: payload.comment });
    alert("Thanks for feedback");
    setOpenFor(null);
    load();
  }

  return (
    <div>
      {list.map(c => (
        <div key={c.id} className="p-3 border rounded mb-3 bg-white flex justify-between">
          <div>
            <div className="font-semibold">{c.title} <span className="text-xs text-gray-400">#{c.id}</span></div>
            <div className="text-sm text-gray-600">{c.description}</div>
            <div className="mt-2 flex gap-2 items-center"><StatusChip status={c.status} /><div className="text-xs text-gray-500">Zone: {c.zone}</div></div>
            {c.status === "Resolved" && <div className="mt-2 text-sm"><button onClick={()=>setOpenFor(c.id)} className="text-sky-600 underline">Rate / Feedback</button></div>}
          </div>
          <div className="text-xs text-gray-400">{new Date(c.createdAt).toLocaleString()}</div>
        </div>
      ))}

      {openFor && (
        <div className="mt-3">
          <h4 className="font-semibold mb-2">Rate resolution</h4>
          <StarRating onSubmit={(payload)=> submitFeedback(openFor, payload)} />
          <div className="mt-2"><button onClick={()=>setOpenFor(null)} className="text-sm text-red-600">Close</button></div>
        </div>
      )}
    </div>
  );
}

export default { List };

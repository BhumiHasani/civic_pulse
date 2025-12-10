import React, { useState } from "react";
import api from "../api/axios";
import { useAuth } from "../context/AuthContext";

export default function ComplaintForm(){
  const { user } = useAuth();
  const [form, setForm] = useState({ title:"", description:"", category:"", location:"", zone:"" });
  const [file, setFile] = useState(null);
  const [loading, setLoading] = useState(false);

  async function submit(e){
    e.preventDefault();
    if (!user) { alert("Login first"); return; }
    setLoading(true);
    try {
      const fd = new FormData();
      Object.keys(form).forEach(k => fd.append(k, form[k]));
      if (file) fd.append("image", file);
      await api.post("/complaints", fd, { headers: { "Content-Type": "multipart/form-data" }});
      alert("Submitted");
      setForm({ title:"", description:"", category:"", location:"", zone:"" });
      setFile(null);
      window.location.reload();
    } catch (err) {
      alert(err?.response?.data?.message || err.message);
    } finally { setLoading(false); }
  }

  return (
    <form onSubmit={submit} className="space-y-3">
      <input required value={form.title} onChange={e=>setForm({...form,title:e.target.value})} placeholder="Title" className="w-full border p-2 rounded" />
      <textarea required value={form.description} onChange={e=>setForm({...form,description:e.target.value})} placeholder="Description" rows={4} className="w-full border p-2 rounded" />
      <div className="grid grid-cols-2 gap-2">
        <input value={form.category} onChange={e=>setForm({...form,category:e.target.value})} placeholder="Category" className="border p-2 rounded" />
        <input value={form.location} onChange={e=>setForm({...form,location:e.target.value})} placeholder="Location" className="border p-2 rounded" />
      </div>
      <div className="flex gap-2 items-center">
        <input type="file" onChange={e=>setFile(e.target.files[0])} />
        <input value={form.zone} onChange={e=>setForm({...form,zone:e.target.value})} placeholder="Zone" className="border p-2 rounded flex-1" />
      </div>
      <div className="flex justify-end">
        <button disabled={loading} className="bg-blue-600 text-white px-4 py-2 rounded">{loading ? "Submitting..." : "Submit"}</button>
      </div>
    </form>
  );
}

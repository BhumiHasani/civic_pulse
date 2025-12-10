import { useState } from "react";
import api from "../api/axios";
import { useNavigate, Link } from "react-router-dom";

export default function Register() {

  const [form, setForm] = useState({
    name: "",
    email: "",
    password: "",
    role: "CITIZEN"
  });

  const nav = useNavigate();

  async function submit(e) {
    e.preventDefault();
    try {
      await api.post("/api/auth/register", form);
      alert("Registered successfully!");
      nav("/login");
    } catch (err) {
      alert(err?.response?.data?.message || "Register failed");
    }
  }

  return (
    <div className="min-h-screen flex items-center justify-center bg-gray-100 px-4">
      <div className="w-full max-w-md bg-white shadow-xl rounded-2xl p-8 border border-gray-200">

        <h2 className="text-3xl font-bold text-center mb-6">Register</h2>

        <form onSubmit={submit} className="space-y-4">

          <input
            required
            className="w-full border p-2 rounded"
            placeholder="Full name"
            value={form.name}
            onChange={e => setForm({ ...form, name: e.target.value })}
          />

          <input
            required
            className="w-full border p-2 rounded"
            placeholder="Email"
            type="email"
            value={form.email}
            onChange={e => setForm({ ...form, email: e.target.value })}
          />

          <input
            required
            className="w-full border p-2 rounded"
            placeholder="Password"
            type="password"
            value={form.password}
            onChange={e => setForm({ ...form, password: e.target.value })}
          />

          <select
            value={form.role}
            onChange={e => setForm({ ...form, role: e.target.value })}
            className="w-full border p-2 rounded"
          >
            <option value="CITIZEN">Citizen</option>
            <option value="OFFICER">Officer</option>
            <option value="ADMIN">Admin</option>
          </select>

          <button className="w-full bg-green-600 text-white py-2 rounded">
            Register
          </button>

        </form>

        <div className="text-center mt-4 text-sm">
          Already have an account?{" "}
          <Link to="/login" className="text-blue-600 font-semibold underline">
            Login
          </Link>
        </div>

      </div>
    </div>
  );
}

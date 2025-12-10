import { useState } from "react";
import api from "../api/axios";
import { useAuth } from "../context/AuthContext";
import { useNavigate, Link } from "react-router-dom";

export default function Login() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const { login } = useAuth();
  const navigate = useNavigate();

  const submit = async (e) => {
    e.preventDefault();
    try {
      const res = await api.post("/api/auth/login", { email, password });

      const payload = {
        token: res.data.token,
        id: res.data.id,
        role: res.data.role,
        email: res.data.email
      };

      login(payload);

      // Redirect based on role from backend (trusted)
      const role = res.data.role;
      navigate(`/${role.toLowerCase()}`);

    } catch (err) {
      alert(err?.response?.data?.message || "Login failed");
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center bg-gray-100 px-4">
      <div className="w-full max-w-3xl flex flex-col md:flex-row items-center justify-center gap-8">

        {/* Login Box */}
        <div className="w-full max-w-md bg-white shadow-2xl rounded-2xl p-8 border border-gray-200">
          <h2 className="text-3xl font-bold text-center mb-6 text-gray-800">Login</h2>

          <form onSubmit={submit} className="space-y-4">
            <div>
              <label className="text-sm font-medium">Email</label>
              <input
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                type="email"
                className="w-full mt-1 px-3 py-2 border rounded-lg"
                required
              />
            </div>

            <div>
              <label className="text-sm font-medium">Password</label>
              <input
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                type="password"
                className="w-full mt-1 px-3 py-2 border rounded-lg"
                required
              />
            </div>

            <button
              type="submit"
              className="w-full bg-blue-600 text-white py-2 rounded-lg text-lg"
            >
              Login
            </button>
          </form>

          <div className="text-center mt-4 text-sm">
            Not registered?{" "}
            <Link to="/register" className="text-blue-600 font-semibold underline">
              Register Here
            </Link>
          </div>
        </div>

        {/* Right side text */}
        <div className="hidden md:flex flex-col items-start max-w-sm">
          <div className="text-4xl font-extrabold text-gray-800 mb-3">CivicPulse</div>
          <p className="text-gray-600">
            Smart City grievance portal — submit complaints, track status and provide feedback.
          </p>
        </div>

      </div>
    </div>
  );
}


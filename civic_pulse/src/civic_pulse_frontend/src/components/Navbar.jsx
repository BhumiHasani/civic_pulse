import React from "react";
import { Link } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

export default function Navbar(){
  const { user, logout } = useAuth();
  return (
    <nav className="w-full bg-blue-700 text-white p-4">
      <div className="max-w-7xl mx-auto flex justify-between items-center">
        <Link to="/" className="text-xl font-bold">CivicPulse</Link>
        <div>
          {user ? (
            <div className="flex items-center gap-3">
              <span>{user.name} ({user.role})</span>
              <button onClick={logout} className="bg-white text-blue-700 px-3 py-1 rounded">Logout</button>
            </div>
          ) : (
            <div className="flex gap-3">
              <Link to="/login">Login</Link>
              <Link to="/register">Register</Link>
            </div>
          )}
        </div>
      </div>
    </nav>
  );
}

import React from "react";
export default function AdminDashboard(){
  return (
    <div className="p-6 max-w-7xl mx-auto">
      <h1 className="text-2xl font-bold mb-4">Admin Dashboard</h1>
      <p>Use the API endpoints to fetch all complaints, assign officers, and view reports.</p>
      <div className="mt-4">
        <a href="/admin/reports" className="text-blue-600 underline">View Reports</a>
      </div>
    </div>
  );
}

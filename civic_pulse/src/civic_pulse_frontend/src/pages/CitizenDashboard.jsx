import React from "react";
import ComplaintForm from "../components/ComplaintForm";
import { List as MyComplaints } from "./MyComplaints";

export default function CitizenDashboard(){
  return (
    <div className="p-6 max-w-7xl mx-auto">
      <h1 className="text-3xl font-bold mb-8 text-center text-gray-800">Citizen Portal</h1>
      <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
        <div className="col-span-1 bg-white p-5 rounded-2xl shadow-lg border border-gray-200">
          <h3 className="font-semibold mb-4 text-xl text-blue-700">Submit New Complaint</h3>
          <ComplaintForm />
        </div>
        <div className="col-span-2 bg-white p-5 rounded-2xl shadow-lg border border-gray-200">
          <h3 className="font-semibold mb-4 text-xl text-green-700">My Complaints</h3>
          <MyComplaints />
        </div>
      </div>
    </div>
  );
}

import React, { useState } from "react";
export default function StarRating({ onSubmit }) {
  const [rating, setRating] = useState(0);
  const [comment, setComment] = useState("");
  return (
    <div className="p-3 border rounded bg-white">
      <div className="flex gap-2 mb-2">
        {[1,2,3,4,5].map(n => (
          <span key={n} onClick={() => setRating(n)} className={`text-2xl cursor-pointer ${n<=rating ? "text-yellow-500":"text-gray-300"}`}>★</span>
        ))}
      </div>
      <textarea className="w-full border p-2 rounded mb-2" placeholder="Optional comment" value={comment} onChange={e=>setComment(e.target.value)} />
      <button onClick={()=>onSubmit({rating,comment})} className="bg-blue-600 text-white px-4 py-2 rounded">Submit</button>
    </div>
  );
}

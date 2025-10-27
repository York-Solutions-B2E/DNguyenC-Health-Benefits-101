import { useEffect, useState } from "react";

export default function ClaimsList() {
  return (
    <div>
      <div className="flex-col justify-center gap-6">
        <div className="flex justify-center gap-6">
          <div>
            <h1 className="text-[25px] font-bold">Claims</h1>
          </div>
          <div className="text-[25px] font-bold">HELLO USER</div>
          <div>
            <button
              className="bg-black text-white py-2"
              onClick={() => {
                window.location.href = "${API_BASE}/logout";
              }}
            >
              Log Out
            </button>
          </div>
        </div>
      </div>
      <div className="flex-col justify-center gap-6">
        <div className="ml-15 font-bold text-[30px] justify-items-center">
          <h1 className="text-[25px]font-bold">FILTERS</h1>
        </div>
        <div className="p-6 justify-items-center">
          <h1 className="text-[25px] font-bold">Claims here</h1>
        </div>
        <div>
          <h1 className="text-[25px]">more claims here</h1>
        </div>
      </div>
      <div className="justify-items-center text-[20px] font-bold">
        <h1 className="text-[25px]">View all claims here</h1>
      </div>
    </div>
  );
}

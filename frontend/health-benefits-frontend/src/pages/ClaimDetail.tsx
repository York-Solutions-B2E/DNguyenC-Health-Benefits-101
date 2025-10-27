import { useEffect, useState } from "react";

export default function ClaimDetail() {
  return (
    <div className="w-fit">
      <div className="flex-col justify-center gap-6">
        <div className="flex justify-center gap-6">
          <div>
            <h1 className="text-[25px] font-bold">Claim Detail</h1>
          </div>
          <div className="text-[25px] font-bold">Provider</div>
        </div>
      </div>
      <div className="flex-col justify-center gap-6">
        <div className="ml-15 font-bold text-[30px] justify-items-center">
          <h1 className="text-[25px]font-bold">FINANCIAL STUFF</h1>
        </div>
        <div className="p-6 justify-items-center">
          <h1 className="text-[25px] font-bold">BILLABLES</h1>
        </div>
        <div className="flex justify-items-center gap-6">
          <h1 className="text-[25px]">more claims here</h1>
          <h1 className="text-[25px]">DOWNLOAD PDF HERE</h1>
        </div>
      </div>
      <div className="justify-items-center text-[20px] font-bold"></div>
    </div>
  );
}

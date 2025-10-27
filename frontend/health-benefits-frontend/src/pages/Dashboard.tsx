import { useEffect, useState } from "react";

export default function Dashboard() {
  const [user, setUser] = useState<{ name?: string; email?: string }>({});

  useEffect(() => {
    fetch("http://localhost:8080/api/user", {
      credentials: "include", // keep cookies for session
    })
      .then((res) => res.json())
      .then((data) => {
        setUser({
          name: data.name,
          email: data.email, // optional
        });
      })
      .catch((err) => console.error("Error fetching user:", err));
  }, []);

  return (
    <div className="flex-col justify-center gap-6">
      <div className="flex justify-center gap-6">
        <div>
          <h1 className="text-[25px] font-bold">Dashboard</h1>
        </div>
        <div className="p-6">
          <h1 className="text-[25px] font-bold">
            Welcome, {user.name || "User"}!
          </h1>
        </div>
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
      <div className="flex justify-center gap-6">
        <div>
          <h1 className="text-[25px] font-bold">active plan here</h1>
        </div>
        <div className="p-6">
          <h1 className="text-[25px] font-bold">Accumulators here</h1>
        </div>
        <div>
          <h1 className="text-[25px]">Recent claims here</h1>
        </div>
      </div>
      <h1 className="text-[25px]">View all claims here</h1>
    </div>
  );
}

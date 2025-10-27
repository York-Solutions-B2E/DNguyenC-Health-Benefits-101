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
    <div className="p-6">
      <h1 className="text-2xl font-bold">Welcome, {user.name || "User"}!</h1>
      {/* Optional line below: remove if you don't want email */}
      <p className="text-gray-500 mt-2">{user.email}</p>

      <div>
        <button
          onClick={() => {
            window.location.href = "${API_BASE}/logout";
          }}
        >
          Log Out
        </button>
      </div>
    </div>
  );
}

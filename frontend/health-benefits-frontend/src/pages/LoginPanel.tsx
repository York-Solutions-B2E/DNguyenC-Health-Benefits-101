import { Link } from "react-router-dom";
import { useNavigate } from "react-router-dom"; //use for api later
// add <button onClick={handleRegister} with useNavigate to call API

export default function LoginPanel() {
  const API_BASE = import.meta.env.VITE_API_BASE ?? "http://localhost:8080";

  return (
    <div className="space-y-4">
      <h1 className="text-xl font-semibold">Sign in</h1>

      <button
        onClick={() =>
          (window.location.href = `${API_BASE}/oauth2/authorization/google`)
        }
        className="w-full rounded bg-black text-white py-2"
      >
        Continue with Google
      </button>
    </div>
  );
}

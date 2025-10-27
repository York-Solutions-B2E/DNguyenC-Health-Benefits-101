import { BrowserRouter, Routes, Route, Link, Navigate } from "react-router-dom";
import { useNavigate } from "react-router-dom";
import Layout from "./components/Layout";
import MainLayout from "./components/MainLayout";
import ClaimDetail from "./pages/ClaimDetail";
import Claimslist from "./pages/ClaimsList";
import Dashboard from "./pages/Dashboard";
import LoginPanel from "./pages/LoginPanel";
import ClaimsList from "./pages/ClaimsList";

export default function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route element={<Layout />}>
          <Route index element={<Navigate to="/login" replace />} />
          <Route path="/login" element={<LoginPanel />} />
        </Route>

        <Route element={<MainLayout />}>
          <Route index element={<Navigate to="/dashboard" replace />} />
          <Route path="/dashboard" element={<Dashboard />} />
        </Route>

        <Route element={<MainLayout />}>
          <Route index element={<Navigate to="/claimslist" replace />} />
          <Route path="/claimslist" element={<ClaimsList />} />
        </Route>

        <Route element={<MainLayout />}>
          <Route index element={<Navigate to="/claimdetail" replace />} />
          <Route path="/claimdetail" element={<ClaimDetail />} />
        </Route>
      </Routes>
    </BrowserRouter>
  );
}

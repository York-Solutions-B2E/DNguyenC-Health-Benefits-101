// wrapper component to put other components in (copied for other pages)

import { Outlet } from "react-router-dom";

export default function Layout() {
  return (
    <main className="min-h-dvh grid place-items-center bg-slate-900">
      <section className="w-full max-w-sm rounded 2x1 border p-6 shadow bg-slate-200">
        <Outlet />
      </section>
    </main>
  );
}

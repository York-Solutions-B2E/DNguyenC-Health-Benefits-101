// wrapper component to put other components in (copied for other pages)

import { Outlet } from "react-router-dom";

export default function MainLayout() {
  return (
    <main className="min-h-dvh grid place-items-center bg-slate-900">
      <section className="w-fit gap-20 mx-auto rounded 2x1 border p-6 shadow bg-slate-700">
        <Outlet />
      </section>
    </main>
  );
}

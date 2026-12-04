"use client";
import Link from "next/link";
import { usePathname } from "next/navigation";

export default function Sidebar() {
  const pathname = usePathname();
  return (
    <aside className="sidebar">
      <div className="brand">
        <div className="brand-mark">D</div>
        <div className="brand-copy"><div className="brand-name">Desafio Day Pharma</div><span className="brand-sub">GESTÃO DE ESTOQUE</span></div>
      </div>
      <div className="nav-label">MENU PRINCIPAL</div>
      <Link className={`nav-link ${pathname.startsWith("/estoque") ? "active" : ""}`} href="/estoque"><span className="nav-icon">▤</span><span className="nav-text">Estoque</span></Link>
      <div className="sidebar-footer">Day Pharma · Controle de estoque</div>
    </aside>
  );
}

import Sidebar from "./Sidebar";

export default function AppShell({ children }: { children: React.ReactNode }) {
  return (
    <div className="app-shell">
      <Sidebar />
      <div className="main">
        <header className="topbar">
          <div>
            <div className="breadcrumb">Day Pharma / Gestão</div>
            <div className="topbar-title">
              Controle de estoque
            </div>
          </div>       
        </header>
        {children}
      </div>
    </div>
  )
}

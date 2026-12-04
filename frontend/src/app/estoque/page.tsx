"use client";
import { FormEvent, useEffect, useMemo, useState } from "react";
import AppShell from "../../components/AppShell";
import { api, formatDate, Lote, Movimentacao, Produto, totalEstoque } from "../../services/api";

type Tab = "produtos" | "lotes" | "movimentacoes";

export default function EstoquePage() {
  const [tab, setTab] = useState<Tab>("produtos");
  const [produtos, setProdutos] = useState<Produto[]>([]);
  const [lotes, setLotes] = useState<Lote[]>([]);
  const [movimentacoes, setMovimentacoes] = useState<Movimentacao[]>([]);
  const [termo, setTermo] = useState("");
  const [localizacao, setLocalizacao] = useState("");
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [showModal, setShowModal] = useState(false);
  const [saving, setSaving] = useState(false);
  const [toast, setToast] = useState("");
  const [tipo, setTipo] = useState<"ENTRADA" | "SAIDA">("ENTRADA");
  const [loteId, setLoteId] = useState("");
  const [quantidade, setQuantidade] = useState("");
  const [observacao, setObservacao] = useState("");

  async function loadAll() {
    setLoading(true);
    try {
      const [p, l, m] = await Promise.all([api.produtos(), api.lotes(), api.movimentacoes()]);
      setProdutos(p); setLotes(l); setMovimentacoes(m);
    } catch (e) {
      setError(e instanceof Error ? e.message : "Falha ao carregar dados.");
    }
    finally { setLoading(false); }
  }
  useEffect(() => { loadAll(); }, []);

  const produtosVisiveis = useMemo(() => {

    const q = termo.trim().toLocaleLowerCase();
    return produtos.filter((p) => !q || p.nome.toLocaleLowerCase().includes(q) || p.codigo.toLocaleLowerCase().includes(q));

  }, [produtos, termo]);

  const lotesVisiveis = useMemo(() => {
    const q = termo.trim().toLocaleLowerCase();
    return lotes.filter((l) => (!localizacao || l.localizacao === localizacao) &&
      (!q || l.lote.toLocaleLowerCase().includes(q) || l.produto?.nome.toLocaleLowerCase().includes(q) || l.produto?.codigo.toLocaleLowerCase().includes(q)));
  }, [lotes, termo, localizacao]);

  async function handleMovement(event: FormEvent<HTMLFormElement>) {
    event.preventDefault(); setSaving(true); setToast("");

    try {
      await api.registrarMovimentacao({ loteId: Number(loteId), tipo, quantidade: Number(quantidade), observacao });
      setToast("Movimentação registrada com sucesso."); setShowModal(false);
      setLoteId(""); setQuantidade(""); setObservacao("");
      await loadAll();
      setTab("movimentacoes");
    }

    catch (e) {
      setToast(e instanceof Error ? e.message : "Não foi possível registrar a movimentação.");
    }

    finally {
      setSaving(false);
    }
  }

  return (<AppShell>
    <main className="content">
      <div className="page-heading"><div><div className="eyebrow">Operação</div><h1>Gestão de estoque</h1><p className="page-description">Consulte produtos, acompanhe lotes e registre movimentações.</p></div><button className="button button-primary" onClick={() => { setToast(""); setShowModal(true); }}>＋ Nova movimentação</button></div>
      {toast && <div className={`toast ${toast.toLowerCase().includes("não") || toast.toLowerCase().includes("erro") || toast.toLowerCase().includes("insuficiente") ? "error-toast" : ""}`}>{toast}</div>}
      {error && <div className="toast error-toast">{error} — confira se a API está em execução.</div>}

      <section className="panel">
        <div className="tabs">
          <button className={`tab ${tab === "produtos" ? "active" : ""}`} onClick={() => { setTab("produtos"); setTermo(""); }}>Produtos</button>
          <button className={`tab ${tab === "lotes" ? "active" : ""}`} onClick={() => { setTab("lotes"); setTermo(""); }}>Lotes</button>
          <button className={`tab ${tab === "movimentacoes" ? "active" : ""}`} onClick={() => { setTab("movimentacoes"); setTermo(""); }}>Movimentações</button>
        </div>

        <div className="toolbar">
          {tab !== "movimentacoes" && <input className="input search-input" value={termo} onChange={(e) => setTermo(e.target.value)} placeholder={tab === "produtos" ? "Pesquisar por nome ou código..." : "Pesquisar por produto, código ou lote..."} />}
          {tab === "lotes" && <select className="select" value={localizacao} onChange={(e) => setLocalizacao(e.target.value)}><option value="">Todas as localizações</option><option value="CENTRAL">Central</option><option value="FRACIONADOS">Fracionados</option><option value="CONTROLADOS">Controlados</option><option value="VOLUMOSOS">Volumosos</option></select>}
          <button className="button button-secondary" onClick={loadAll}>↻ Atualizar</button>
        </div>

        {loading ? <div className="loading">Carregando informações...</div> : <>
          {tab === "produtos" && <div className="table-wrap"><table><thead><tr><th>PRODUTO</th><th>CÓDIGO</th><th>CATEGORIA</th><th>ESTOQUE ATUAL</th><th>ESTOQUE MÍNIMO</th><th>SITUAÇÃO</th></tr></thead><tbody>
            {produtosVisiveis.map((p) => { const qtd = totalEstoque(p.id, lotes); const low = qtd < p.estoqueMinimo; return <tr key={p.id}><td className="product-name">{p.nome}</td><td>{p.codigo}</td><td>{p.categoria}</td><td><strong>{qtd}</strong></td><td>{p.estoqueMinimo}</td><td><span className={`badge ${low ? "badge-danger" : "badge-success"}`}>{low ? "Estoque baixo" : "Normal"}</span></td></tr>; })}
            {!produtosVisiveis.length && <tr><td colSpan={6} className="empty">Nenhum produto encontrado.</td></tr>}
          </tbody></table></div>}
          {tab === "lotes" && <div className="table-wrap"><table><thead><tr><th>PRODUTO</th><th>LOTE</th><th>LOCALIZAÇÃO</th><th>QUANTIDADE</th><th>VALIDADE</th><th>SITUAÇÃO</th></tr></thead><tbody>
            {lotesVisiveis.map((l) => { const soon = new Date(`${l.validade}T00:00:00`) <= new Date(Date.now() + 90 * 86400000); return <tr key={l.id}><td className="product-name">{l.produto?.nome ?? "—"}</td><td>{l.lote}</td><td>{l.localizacao}</td><td><strong>{l.quantidade}</strong></td><td>{formatDate(l.validade)}</td><td><span className={`badge ${soon ? "badge-warning" : "badge-success"}`}>{soon ? "Próximo do vencimento" : "Normal"}</span></td></tr>; })}
            {!lotesVisiveis.length && <tr><td colSpan={6} className="empty">Nenhum lote encontrado.</td></tr>}
          </tbody></table></div>}
          {tab === "movimentacoes" && <div className="table-wrap"><table><thead><tr><th>DATA</th><th>PRODUTO</th><th>LOTE</th><th>TIPO</th><th>QUANTIDADE</th><th>OBSERVAÇÃO</th></tr></thead><tbody>
            {[...movimentacoes].sort((a, b) => new Date(b.data).getTime() - new Date(a.data).getTime()).map((m) => <tr key={m.id}><td>{m.data ? new Date(m.data).toLocaleString("pt-BR") : "—"}</td><td className="product-name">{m.lote?.produto?.nome ?? "—"}</td><td>{m.lote?.lote ?? "—"}</td><td><span className={`badge ${m.tipo === "ENTRADA" ? "badge-success" : "badge-danger"}`}>{m.tipo}</span></td><td><strong>{m.quantidade}</strong></td><td>{m.observacao || "—"}</td></tr>)}
            {!movimentacoes.length && <tr><td colSpan={6} className="empty">Nenhuma movimentação registrada.</td></tr>}
          </tbody></table></div>}
        </>
        }

      </section>

      {showModal && <div className="modal-backdrop" onMouseDown={(e) => { if (e.target === e.currentTarget) setShowModal(false); }}><section className="modal">
        <h2 className="modal-title">Nova movimentação</h2><p className="modal-description">Registre uma entrada ou saída vinculada a um lote.</p>
        <form onSubmit={handleMovement}><div className="form-grid">
          <label className="form-field">Tipo de movimentação<select className="select" value={tipo} onChange={(e) => setTipo(e.target.value as "ENTRADA" | "SAIDA")}><option value="ENTRADA">Entrada</option><option value="SAIDA">Saída</option></select></label>
          <label className="form-field">Lote<select className="select" required value={loteId} onChange={(e) => setLoteId(e.target.value)}><option value="">Selecione um lote</option>{lotes.map((l) => <option key={l.id} value={l.id}>{l.produto?.nome} · {l.lote} (saldo: {l.quantidade})</option>)}</select></label>
          <label className="form-field">Quantidade<input className="input" type="number" min="1" step="1" required value={quantidade} onChange={(e) => setQuantidade(e.target.value)} placeholder="Ex.: 10" /></label>
          <label className="form-field">Observação (opcional)<input className="input" value={observacao} onChange={(e) => setObservacao(e.target.value)} placeholder="Motivo da movimentação" /></label>
        </div><div className="modal-actions"><button type="button" className="button button-secondary" onClick={() => setShowModal(false)}>Cancelar</button><button className="button button-primary" disabled={saving}>{saving ? "Salvando..." : "Registrar movimentação"}</button></div></form>
      </section>
      </div>
      }
    </main>
  </AppShell>
  )
}

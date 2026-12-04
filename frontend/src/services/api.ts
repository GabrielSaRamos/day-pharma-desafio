const API_URL = "http://localhost:8080";

export type Produto = {
  id: number;
  codigo: string;
  nome: string;
  categoria: string;
  estoqueMinimo: number;
};

export type Lote = {
  id: number;
  lote: string;
  validade: string;
  localizacao: string;
  quantidade: number;
  produto: Produto;
};

export type Movimentacao = {
  id: number;
  lote: Lote;
  tipo: "ENTRADA" | "SAIDA";
  quantidade: number;
  data: string;
  observacao?: string;
};

async function request<T>(path: string, options?: RequestInit): Promise<T> {
  const response = await fetch(`${API_URL}${path}`, {
    ...options,
    headers: { "Content-Type": "application/json", ...options?.headers },
    cache: "no-store",
  });
  if (!response.ok) {
    const message = await response.text();
    throw new Error(message || `Erro na API (${response.status})`);
  }
  if (response.status === 204) return undefined as T;
  return response.json() as Promise<T>;
}

export const api = {
  produtos: () => request<Produto[]>("/api/produtos"),
  produtosEstoqueBaixo: () => request<Produto[]>("/api/produtos/estoque-baixo"),
  pesquisarProdutos: (termo: string) =>
    request<Produto[]>(`/api/produtos/pesquisar?nome=${encodeURIComponent(termo)}&codigo=${encodeURIComponent(termo)}`),
  lotes: () => request<Lote[]>("/api/lotes"),
  lotesPorLocalizacao: (localizacao: string) => request<Lote[]>(`/api/lotes/localizacao?localizacao=${encodeURIComponent(localizacao)}`),
  pesquisarLotes: (termo: string) => request<Lote[]>(`/api/lotes/pesquisar?lote=${encodeURIComponent(termo)}`),
  lotesProximosVencimento: () => request<Lote[]>("/api/lotes/proximos-vencimento"),
  movimentacoes: () => request<Movimentacao[]>("/api/movimentacoes"),
  registrarMovimentacao: (data: { loteId: number; tipo: "ENTRADA" | "SAIDA"; quantidade: number; observacao?: string }) => {
    const params = new URLSearchParams({
      loteId: String(data.loteId),
      tipo: data.tipo,
      quantidade: String(data.quantidade),
    });
    if (data.observacao) params.set("observacao", data.observacao);
    return request<Movimentacao>(`/api/movimentacoes?${params.toString()}`, { method: "POST" });
  },
};

export function totalEstoque(produtoId: number, lotes: Lote[]) {
  return lotes.filter((lote) => lote.produto?.id === produtoId).reduce((total, lote) => total + lote.quantidade, 0);
}

export function formatDate(value?: string) {
  if (!value) return "—";
  return new Date(`${value.slice(0, 10)}T00:00:00`).toLocaleDateString("pt-BR");
}

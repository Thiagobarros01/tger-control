import { limparSessao, obterToken } from "./auth";

const BASE_URL = import.meta.env.VITE_API_URL || "http://localhost:8080";

async function request(method, path, body) {
  const headers = {
    "Content-Type": "application/json"
  };

  const token = obterToken();
  if (token) {
    headers.Authorization = `Bearer ${token}`;
  }

  const response = await fetch(`${BASE_URL}${path}`, {
    method,
    headers,
    body: body ? JSON.stringify(body) : undefined
  });

  if (response.status === 401) {
    limparSessao();
    window.location.href = "/login";
    throw new Error("Sessão expirada");
  }

  if (!response.ok) {
    const erro = await response.json().catch(() => ({ mensagem: "Erro inesperado" }));
    throw new Error(erro.mensagem || "Erro inesperado");
  }

  if (response.status === 204) {
    return null;
  }

  return response.json();
}

export const api = {
  get: (path) => request("GET", path),
  post: (path, body) => request("POST", path, body),
  put: (path, body) => request("PUT", path, body),
  del: (path) => request("DELETE", path)
};

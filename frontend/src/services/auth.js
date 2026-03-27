const CHAVE_TOKEN = "tger_token";
const CHAVE_USUARIO = "tger_usuario";

export function salvarSessao(dados) {
  localStorage.setItem(CHAVE_TOKEN, dados.token);
  localStorage.setItem(CHAVE_USUARIO, JSON.stringify({
    usuarioId: dados.usuarioId,
    email: dados.email,
    roles: dados.roles || []
  }));
}

export function limparSessao() {
  localStorage.removeItem(CHAVE_TOKEN);
  localStorage.removeItem(CHAVE_USUARIO);
}

export function obterToken() {
  return localStorage.getItem(CHAVE_TOKEN);
}

export function obterUsuario() {
  const raw = localStorage.getItem(CHAVE_USUARIO);
  return raw ? JSON.parse(raw) : null;
}

export function estaAutenticado() {
  return Boolean(obterToken());
}

export function possuiRole(role) {
  const usuario = obterUsuario();
  return usuario?.roles?.includes(role);
}

export function possuiAlgumaRole(roles) {
  const usuario = obterUsuario();
  return roles.some((role) => usuario?.roles?.includes(role));
}

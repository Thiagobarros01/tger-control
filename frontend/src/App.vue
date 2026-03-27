<template>
  <div class="app-shell">
    <div v-if="!isPublic" class="app-bg"></div>

    <template v-if="!isPublic">
      <aside class="sidebar">
        <div class="brand">
          <div class="logo">TC</div>
          <div>
            <p class="brand-name">TGER Control</p>
            <p class="brand-sub">Gestão interna</p>
          </div>
        </div>

        <nav class="menu">
          <RouterLink to="/" class="menu-item">Dashboard</RouterLink>
          <RouterLink to="/usuarios" class="menu-item">Usuários</RouterLink>
          <RouterLink to="/empresas" class="menu-item">Empresas</RouterLink>
          <RouterLink to="/equipamentos" class="menu-item">Equipamentos</RouterLink>
          <RouterLink to="/contratos-termos" class="menu-item">Contratos/Termos</RouterLink>
        </nav>

        <div class="sidebar-footer">
          <p class="helper">Conectado como</p>
          <p class="sidebar-email">{{ usuario?.email || "-" }}</p>
        </div>
      </aside>

      <div class="content">
        <header class="topbar">
          <div>
            <p class="topbar-title">{{ tituloPagina }}</p>
            <p class="topbar-sub">Controle, clareza e segurança operacional</p>
          </div>
          <div class="topbar-actions">
            <span class="badge">{{ rolesText }}</span>
            <button class="btn-secondary" type="button" @click="sair">Sair</button>
          </div>
        </header>

        <main class="page">
          <RouterView />
        </main>
      </div>
    </template>

    <template v-else>
      <RouterView />
    </template>
  </div>
</template>

<script setup>
import { computed } from "vue";
import { useRoute, useRouter } from "vue-router";
import { limparSessao, obterUsuario } from "./services/auth";

const route = useRoute();
const router = useRouter();

const usuario = computed(() => obterUsuario());
const isPublic = computed(() => route.meta.public === true);
const tituloPagina = computed(() => {
  const mapa = {
    "/": "Visão geral",
    "/usuarios": "Usuários",
    "/usuarios/novo": "Novo usuário",
    "/empresas": "Empresas",
    "/empresas/novo": "Nova empresa",
    "/equipamentos": "Equipamentos",
    "/equipamentos/novo": "Novo equipamento",
    "/contratos-termos": "Contratos e termos",
    "/contratos-termos/novo": "Novo contrato/termo"
  };
  return mapa[route.path] || "Painel";
});

const rolesText = computed(() => usuario.value?.roles?.join(" | ") || "SEM ROLE");

function sair() {
  limparSessao();
  router.push("/login");
}
</script>

<style scoped>
.app-shell {
  min-height: 100vh;
  display: grid;
  grid-template-columns: 260px 1fr;
  position: relative;
}

.app-bg {
  position: absolute;
  inset: 0;
  background: radial-gradient(circle at top right, rgba(58, 134, 255, 0.18), transparent 45%),
    radial-gradient(circle at 20% 80%, rgba(76, 201, 240, 0.12), transparent 40%);
  z-index: 0;
}

.sidebar {
  position: relative;
  z-index: 1;
  padding: 28px 22px;
  border-right: 1px solid var(--stroke);
  background: rgba(11, 15, 20, 0.9);
  backdrop-filter: blur(8px);
  display: flex;
  flex-direction: column;
  gap: 28px;
}

.brand {
  display: flex;
  align-items: center;
  gap: 12px;
}

.logo {
  width: 46px;
  height: 46px;
  border-radius: 16px;
  display: grid;
  place-items: center;
  background: linear-gradient(135deg, var(--primary), var(--primary-strong));
  color: #0b0f14;
  font-weight: 700;
}

.brand-name {
  margin: 0;
  font-weight: 700;
}

.brand-sub {
  margin: 4px 0 0;
  color: var(--muted);
  font-size: 0.85rem;
}

.menu {
  display: grid;
  gap: 12px;
}

.menu-item {
  padding: 10px 12px;
  border-radius: 12px;
  color: var(--muted);
  border: 1px solid transparent;
}

.menu-item.router-link-active {
  color: var(--text);
  background: var(--surface);
  border-color: var(--stroke);
}

.sidebar-footer {
  margin-top: auto;
  font-size: 0.85rem;
  color: var(--muted);
}

.sidebar-email {
  margin: 4px 0 0;
  color: var(--text);
  font-weight: 600;
}

.content {
  position: relative;
  z-index: 1;
  padding: 26px 32px 40px;
}

.topbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 22px;
}

.topbar-title {
  margin: 0;
  font-size: 1.3rem;
  font-weight: 700;
}

.topbar-sub {
  margin: 6px 0 0;
  color: var(--muted);
  font-size: 0.9rem;
}

.topbar-actions {
  display: flex;
  gap: 12px;
  align-items: center;
}

.page {
  display: grid;
  gap: 20px;
}

@media (max-width: 980px) {
  .app-shell {
    grid-template-columns: 1fr;
  }

  .sidebar {
    position: sticky;
    top: 0;
    flex-direction: row;
    align-items: center;
    overflow-x: auto;
  }

  .menu {
    display: flex;
    gap: 8px;
  }

  .content {
    padding: 22px;
  }
}
</style>

import { createRouter, createWebHistory } from "vue-router";
import { estaAutenticado } from "../services/auth";

import LoginView from "../views/LoginView.vue";
import DashboardView from "../views/DashboardView.vue";
import UsuarioLista from "../views/usuarios/UsuarioLista.vue";
import UsuarioFormulario from "../views/usuarios/UsuarioFormulario.vue";
import EmpresaLista from "../views/empresas/EmpresaLista.vue";
import EmpresaFormulario from "../views/empresas/EmpresaFormulario.vue";
import EquipamentoLista from "../views/equipamentos/EquipamentoLista.vue";
import EquipamentoFormulario from "../views/equipamentos/EquipamentoFormulario.vue";
import ContratoLista from "../views/contratos/ContratoLista.vue";
import ContratoFormulario from "../views/contratos/ContratoFormulario.vue";

const routes = [
  { path: "/login", component: LoginView, meta: { public: true } },
  { path: "/", component: DashboardView, meta: { requiresAuth: true } },
  { path: "/usuarios", component: UsuarioLista, meta: { requiresAuth: true } },
  { path: "/usuarios/novo", component: UsuarioFormulario, meta: { requiresAuth: true } },
  { path: "/usuarios/:id", component: UsuarioFormulario, meta: { requiresAuth: true } },
  { path: "/empresas", component: EmpresaLista, meta: { requiresAuth: true } },
  { path: "/empresas/novo", component: EmpresaFormulario, meta: { requiresAuth: true } },
  { path: "/empresas/:id", component: EmpresaFormulario, meta: { requiresAuth: true } },
  { path: "/equipamentos", component: EquipamentoLista, meta: { requiresAuth: true } },
  { path: "/equipamentos/novo", component: EquipamentoFormulario, meta: { requiresAuth: true } },
  { path: "/equipamentos/:id", component: EquipamentoFormulario, meta: { requiresAuth: true } },
  { path: "/contratos-termos", component: ContratoLista, meta: { requiresAuth: true } },
  { path: "/contratos-termos/novo", component: ContratoFormulario, meta: { requiresAuth: true } },
  { path: "/contratos-termos/:id", component: ContratoFormulario, meta: { requiresAuth: true } }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

router.beforeEach((to) => {
  if (to.meta.public) {
    if (estaAutenticado() && to.path === "/login") {
      return "/";
    }
    return true;
  }

  if (to.meta.requiresAuth && !estaAutenticado()) {
    return "/login";
  }

  return true;
});

export default router;

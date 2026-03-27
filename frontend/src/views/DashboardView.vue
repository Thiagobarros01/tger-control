<template>
  <div class="grid-two">
    <section class="card">
      <div class="page-header">
        <div>
          <h2>Resumo operacional</h2>
          <p class="helper">Indicadores principais para a gestão de TI</p>
        </div>
      </div>

      <div class="stats">
        <div class="stat">
          <p class="stat-number">{{ indicadores.totalEquipamentos }}</p>
          <p class="stat-label">Equipamentos cadastrados</p>
        </div>
        <div class="stat">
          <p class="stat-number">{{ indicadores.totalContratos }}</p>
          <p class="stat-label">Contratos ativos</p>
        </div>
        <div class="stat">
          <p class="stat-number">{{ indicadores.totalUsuarios }}</p>
          <p class="stat-label">Usuários ativos</p>
        </div>
      </div>
    </section>

    <section class="card">
      <h2>Próximos passos</h2>
      <p class="helper">
        Acompanhe movimentações críticas e mantenha o time alinhado com a governança.
      </p>
      <ul class="next-steps">
        <li>Revisar equipamentos em status DANIFICADO.</li>
        <li>Confirmar termos com data de fim nos próximos 30 dias.</li>
        <li>Auditar usuários recém-criados.</li>
      </ul>
    </section>
  </div>
</template>

<script setup>
import { onMounted, reactive } from "vue";
import { api } from "../services/api";

const indicadores = reactive({
  totalEquipamentos: 0,
  totalContratos: 0,
  totalUsuarios: 0
});

onMounted(async () => {
  try {
    const [equipamentos, contratos, usuarios] = await Promise.all([
      api.get("/api/ti/equipamentos?page=0&size=1"),
      api.get("/api/ti/contratos-termos?page=0&size=1"),
      api.get("/api/configuracao/usuarios?page=0&size=1")
    ]);
    indicadores.totalEquipamentos = equipamentos.totalElements || 0;
    indicadores.totalContratos = contratos.totalElements || 0;
    indicadores.totalUsuarios = usuarios.totalElements || 0;
  } catch {
    // indicadores permanecem zerados se faltar permissão
  }
});
</script>

<style scoped>
.stats {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 16px;
  margin-top: 16px;
}

.stat {
  background: var(--surface-strong);
  border-radius: 14px;
  padding: 16px;
  border: 1px solid rgba(255, 255, 255, 0.04);
}

.stat-number {
  margin: 0;
  font-size: 1.6rem;
  font-weight: 700;
}

.stat-label {
  margin: 6px 0 0;
  color: var(--muted);
  font-size: 0.85rem;
}

.next-steps {
  margin: 16px 0 0;
  padding-left: 18px;
  color: var(--muted);
}

@media (max-width: 980px) {
  .stats {
    grid-template-columns: 1fr;
  }
}
</style>

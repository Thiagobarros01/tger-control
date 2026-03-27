<template>
  <section class="card">
    <div class="page-header">
      <div>
        <h2>{{ isEdit ? "Editar contrato/termo" : "Novo contrato/termo" }}</h2>
        <p class="helper">Vincule equipamento e responsável.</p>
      </div>
    </div>

    <form class="form-grid" @submit.prevent="salvar">
      <div class="form-row">
        <label>
          <span>Tipo</span>
          <select v-model="form.tipoTermo" required>
            <option v-for="tipo in tiposTermo" :key="tipo" :value="tipo">{{ tipo }}</option>
          </select>
        </label>
        <label>
          <span>Status</span>
          <select v-model="form.status" required>
            <option v-for="status in statusContrato" :key="status" :value="status">{{ status }}</option>
          </select>
        </label>
      </div>

      <div class="form-row">
        <label>
          <span>Responsável (ID)</span>
          <input v-model.number="form.responsavelId" type="number" required />
        </label>
        <label>
          <span>Equipamento (ID)</span>
          <input v-model.number="form.equipamentoId" type="number" required />
        </label>
      </div>

      <div class="form-row">
        <label>
          <span>Data início</span>
          <input v-model="form.dataInicio" type="date" />
        </label>
        <label>
          <span>Data fim</span>
          <input v-model="form.dataFim" type="date" />
        </label>
      </div>

      <div class="form-row">
        <button class="btn-primary" type="submit">Salvar</button>
        <RouterLink class="btn-secondary" to="/contratos-termos">Voltar</RouterLink>
      </div>
    </form>
  </section>
</template>

<script setup>
import { computed, onMounted, reactive } from "vue";
import { useRoute, useRouter } from "vue-router";
import { api } from "../../services/api";

const route = useRoute();
const router = useRouter();
const isEdit = computed(() => Boolean(route.params.id));

const tiposTermo = ["COMODATO", "CLT"];
const statusContrato = ["ATIVO", "REVOGADO", "DEVOLVIDO", "CANCELADO"];

const form = reactive({
  tipoTermo: "COMODATO",
  status: "ATIVO",
  responsavelId: null,
  equipamentoId: null,
  dataInicio: "",
  dataFim: ""
});

async function carregar() {
  if (!isEdit.value) {
    return;
  }
  const dados = await api.get(`/api/ti/contratos-termos/${route.params.id}`);
  Object.assign(form, {
    tipoTermo: dados.tipoTermo,
    status: dados.status,
    responsavelId: dados.responsavelId,
    equipamentoId: dados.equipamentoId,
    dataInicio: dados.dataInicio,
    dataFim: dados.dataFim
  });
}

async function salvar() {
  const payload = {
    ...form
  };

  if (isEdit.value) {
    await api.put(`/api/ti/contratos-termos/${route.params.id}`, payload);
  } else {
    await api.post("/api/ti/contratos-termos", payload);
  }

  router.push("/contratos-termos");
}

onMounted(carregar);
</script>

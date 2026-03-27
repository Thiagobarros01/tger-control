<template>
  <section class="card">
    <div class="page-header">
      <div>
        <h2>Contratos e Termos</h2>
        <p class="helper">Acompanhamento de comodatos e vínculos.</p>
      </div>
      <RouterLink class="btn-primary" to="/contratos-termos/novo">Novo contrato/termo</RouterLink>
    </div>

    <div class="form-grid" style="margin-bottom: 16px;">
      <div class="form-row-3">
        <label>
          <span>Tipo</span>
          <select v-model="filtro.tipoTermo">
            <option value="">Todos</option>
            <option v-for="tipo in tiposTermo" :key="tipo" :value="tipo">{{ tipo }}</option>
          </select>
        </label>
        <label>
          <span>Status</span>
          <select v-model="filtro.status">
            <option value="">Todos</option>
            <option v-for="status in statusContrato" :key="status" :value="status">{{ status }}</option>
          </select>
        </label>
        <label>
          <span>Responsável ID</span>
          <input v-model.number="filtro.responsavelId" type="number" />
        </label>
      </div>
      <div class="form-row">
        <label>
          <span>Equipamento ID</span>
          <input v-model.number="filtro.equipamentoId" type="number" />
        </label>
      </div>
      <div>
        <button class="btn-secondary" @click="aplicarFiltro">Aplicar filtros</button>
      </div>
    </div>

    <table class="table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Tipo</th>
          <th>Status</th>
          <th>Responsável</th>
          <th>Equipamento</th>
          <th>Vigência</th>
          <th>Ações</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="contrato in pagina.content" :key="contrato.id">
          <td>#{{ contrato.id }}</td>
          <td>{{ contrato.tipoTermo }}</td>
          <td>{{ contrato.status }}</td>
          <td>{{ contrato.responsavelNome || "-" }}</td>
          <td>{{ contrato.equipamentoDescricao || "-" }}</td>
          <td>{{ contrato.dataInicio || "-" }} → {{ contrato.dataFim || "-" }}</td>
          <td>
            <RouterLink class="btn-secondary" :to="`/contratos-termos/${contrato.id}`">Editar</RouterLink>
            <button class="btn-ghost" @click="excluir(contrato)">Excluir</button>
          </td>
        </tr>
      </tbody>
    </table>

    <div class="pagination">
      <button @click="mudarPagina(pagina.number - 1)" :disabled="pagina.first">Anterior</button>
      <span class="helper">Página {{ pagina.number + 1 }} de {{ pagina.totalPages }}</span>
      <button @click="mudarPagina(pagina.number + 1)" :disabled="pagina.last">Próxima</button>
    </div>
  </section>
</template>

<script setup>
import { onMounted, reactive } from "vue";
import { api } from "../../services/api";

const tiposTermo = ["COMODATO", "CLT"];
const statusContrato = ["ATIVO", "REVOGADO", "DEVOLVIDO", "CANCELADO"];

const filtro = reactive({
  tipoTermo: "",
  status: "",
  responsavelId: null,
  equipamentoId: null
});

const pagina = reactive({
  content: [],
  number: 0,
  totalPages: 0,
  totalElements: 0,
  first: true,
  last: true
});

function montarQuery(paginaNumero) {
  const params = new URLSearchParams();
  params.set("page", paginaNumero);
  params.set("size", 10);
  Object.entries(filtro).forEach(([key, value]) => {
    if (value !== "" && value !== null) {
      params.set(key, value);
    }
  });
  return params.toString();
}

async function carregar(paginaNumero = 0) {
  const query = montarQuery(paginaNumero);
  const dados = await api.get(`/api/ti/contratos-termos?${query}`);
  Object.assign(pagina, dados);
}

function aplicarFiltro() {
  carregar(0);
}

async function excluir(contrato) {
  if (!confirm(`Excluir contrato #${contrato.id}?`)) {
    return;
  }
  await api.del(`/api/ti/contratos-termos/${contrato.id}`);
  carregar(pagina.number);
}

function mudarPagina(nova) {
  if (nova < 0 || nova >= pagina.totalPages) {
    return;
  }
  carregar(nova);
}

onMounted(() => carregar());
</script>

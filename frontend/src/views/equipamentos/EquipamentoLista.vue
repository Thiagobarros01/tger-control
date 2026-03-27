<template>
  <section class="card">
    <div class="page-header">
      <div>
        <h2>Equipamentos</h2>
        <p class="helper">Inventário e responsabilidade.</p>
      </div>
      <RouterLink class="btn-primary" to="/equipamentos/novo">Novo equipamento</RouterLink>
    </div>

    <div class="form-grid" style="margin-bottom: 16px;">
      <div class="form-row-3">
        <label>
          <span>Descrição</span>
          <input v-model="filtro.descricao" />
        </label>
        <label>
          <span>Setor</span>
          <input v-model="filtro.setor" />
        </label>
        <label>
          <span>Tipo</span>
          <select v-model="filtro.tipoEquipamento">
            <option value="">Todos</option>
            <option v-for="tipo in tiposEquipamento" :key="tipo" :value="tipo">{{ tipo }}</option>
          </select>
        </label>
      </div>
      <div class="form-row-3">
        <label>
          <span>Status</span>
          <select v-model="filtro.status">
            <option value="">Todos</option>
            <option v-for="status in statusEquipamento" :key="status" :value="status">{{ status }}</option>
          </select>
        </label>
        <label>
          <span>Ativo</span>
          <select v-model="filtro.ativo">
            <option value="">Todos</option>
            <option value="true">Ativo</option>
            <option value="false">Inativo</option>
          </select>
        </label>
        <label>
          <span>Terceirizado</span>
          <select v-model="filtro.terceirizado">
            <option value="">Todos</option>
            <option value="true">Sim</option>
            <option value="false">Não</option>
          </select>
        </label>
      </div>
      <div>
        <button class="btn-secondary" @click="aplicarFiltro">Aplicar filtros</button>
      </div>
    </div>

    <table class="table">
      <thead>
        <tr>
          <th>Descrição</th>
          <th>Tipo</th>
          <th>Setor</th>
          <th>Responsável</th>
          <th>Status</th>
          <th>Ações</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="equipamento in pagina.content" :key="equipamento.id">
          <td>{{ equipamento.descricao }}</td>
          <td>{{ equipamento.tipoEquipamento }}</td>
          <td>{{ equipamento.setor || "-" }}</td>
          <td>{{ equipamento.responsavelNome || "-" }}</td>
          <td>{{ equipamento.status }}</td>
          <td>
            <RouterLink class="btn-secondary" :to="`/equipamentos/${equipamento.id}`">Editar</RouterLink>
            <button class="btn-ghost" @click="excluir(equipamento)">Excluir</button>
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

const tiposEquipamento = ["DESKTOP", "NOTEBOOK", "CELULAR", "IMPRESSORA", "SERVIDOR", "OUTRO"];
const statusEquipamento = ["NOVO", "USADO", "VELHO", "DANIFICADO"];

const filtro = reactive({
  descricao: "",
  setor: "",
  tipoEquipamento: "",
  status: "",
  ativo: "",
  terceirizado: ""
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
  const dados = await api.get(`/api/ti/equipamentos?${query}`);
  Object.assign(pagina, dados);
}

function aplicarFiltro() {
  carregar(0);
}

async function excluir(equipamento) {
  if (!confirm(`Excluir ${equipamento.descricao}?`)) {
    return;
  }
  await api.del(`/api/ti/equipamentos/${equipamento.id}`);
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

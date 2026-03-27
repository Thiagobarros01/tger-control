<template>
  <section class="card">
    <div class="page-header">
      <div>
        <h2>Empresas</h2>
        <p class="helper">Cadastro corporativo e identificação fiscal.</p>
      </div>
      <RouterLink class="btn-primary" to="/empresas/novo">Nova empresa</RouterLink>
    </div>

    <table class="table">
      <thead>
        <tr>
          <th>Descrição</th>
          <th>CNPJ</th>
          <th>Ações</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="empresa in pagina.content" :key="empresa.id">
          <td>{{ empresa.descricao }}</td>
          <td>{{ empresa.cnpj }}</td>
          <td>
            <RouterLink class="btn-secondary" :to="`/empresas/${empresa.id}`">Editar</RouterLink>
            <button class="btn-ghost" @click="excluir(empresa)">Excluir</button>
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

const pagina = reactive({
  content: [],
  number: 0,
  totalPages: 0,
  totalElements: 0,
  first: true,
  last: true
});

async function carregar(paginaNumero = 0) {
  const dados = await api.get(`/api/configuracao/empresas?page=${paginaNumero}&size=10`);
  Object.assign(pagina, dados);
}

async function excluir(empresa) {
  if (!confirm(`Excluir ${empresa.descricao}?`)) {
    return;
  }
  await api.del(`/api/configuracao/empresas/${empresa.id}`);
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

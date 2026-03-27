<template>
  <section class="card">
    <div class="page-header">
      <div>
        <h2>Usuários</h2>
        <p class="helper">Controle de acesso e perfis do sistema.</p>
      </div>
      <RouterLink v-if="isAdmin" class="btn-primary" to="/usuarios/novo">Novo usuário</RouterLink>
    </div>

    <table class="table">
      <thead>
        <tr>
          <th>Nome</th>
          <th>E-mail</th>
          <th>Roles</th>
          <th>Ativo</th>
          <th>Ações</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="usuario in pagina.content" :key="usuario.id">
          <td>{{ usuario.nome }}</td>
          <td>{{ usuario.email }}</td>
          <td>{{ usuario.roles.join(" | ") }}</td>
          <td>
            <span class="badge" :class="usuario.ativo ? 'success' : 'danger'">
              {{ usuario.ativo ? "Ativo" : "Inativo" }}
            </span>
          </td>
          <td>
            <RouterLink class="btn-secondary" :to="`/usuarios/${usuario.id}`">Editar</RouterLink>
            <button v-if="isAdmin" class="btn-ghost" @click="excluir(usuario)">Excluir</button>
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
import { possuiRole } from "../../services/auth";

const pagina = reactive({
  content: [],
  number: 0,
  totalPages: 0,
  totalElements: 0,
  first: true,
  last: true
});

const isAdmin = possuiRole("ADMIN");

async function carregar(paginaNumero = 0) {
  const dados = await api.get(`/api/configuracao/usuarios?page=${paginaNumero}&size=10`);
  Object.assign(pagina, dados);
}

async function excluir(usuario) {
  if (!confirm(`Excluir ${usuario.nome}?`)) {
    return;
  }
  await api.del(`/api/configuracao/usuarios/${usuario.id}`);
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

<template>
  <section class="card">
    <div class="page-header">
      <div>
        <h2>{{ isEdit ? "Editar usuário" : "Novo usuário" }}</h2>
        <p class="helper">Dados cadastrais e permissões.</p>
      </div>
    </div>

    <form class="form-grid" @submit.prevent="salvar">
      <div class="form-row">
        <label>
          <span>Nome</span>
          <input v-model="form.nome" required />
        </label>
        <label>
          <span>E-mail</span>
          <input v-model="form.email" type="email" required />
        </label>
      </div>

      <div class="form-row">
        <label>
          <span>RG</span>
          <input v-model="form.rg" />
        </label>
        <label>
          <span>CPF</span>
          <input v-model="form.cpf" />
        </label>
      </div>

      <div class="form-row">
        <label>
          <span>Endereço</span>
          <input v-model="form.endereco" />
        </label>
        <label>
          <span>CEP</span>
          <input v-model="form.cep" />
        </label>
      </div>

      <div class="form-row">
        <label>
          <span>Cidade</span>
          <input v-model="form.cidade" />
        </label>
        <label>
          <span>UF</span>
          <input v-model="form.uf" maxlength="2" />
        </label>
      </div>

      <div class="form-row">
        <label>
          <span>Senha</span>
          <input v-model="form.senha" type="password" :required="!isEdit" placeholder="Digite para definir ou alterar" />
        </label>
        <label>
          <span>Status</span>
          <select v-model="form.ativo">
            <option :value="true">Ativo</option>
            <option :value="false">Inativo</option>
          </select>
        </label>
      </div>

      <div>
        <p class="helper">Roles</p>
        <div class="roles">
          <label v-for="role in rolesDisponiveis" :key="role" class="role-item">
            <input type="checkbox" :value="role" v-model="form.roles" :disabled="!isAdmin" />
            <span>{{ role }}</span>
          </label>
        </div>
        <p v-if="!isAdmin" class="helper">Somente ADMIN pode alterar roles.</p>
      </div>

      <div class="form-row">
        <button class="btn-primary" type="submit">Salvar</button>
        <RouterLink class="btn-secondary" to="/usuarios">Voltar</RouterLink>
      </div>
    </form>
  </section>
</template>

<script setup>
import { computed, onMounted, reactive } from "vue";
import { useRoute, useRouter } from "vue-router";
import { api } from "../../services/api";
import { possuiRole } from "../../services/auth";

const route = useRoute();
const router = useRouter();

const rolesDisponiveis = ["ADMIN", "GESTOR", "OPERADOR", "VENDEDOR"];
const isAdmin = possuiRole("ADMIN");
const isEdit = computed(() => Boolean(route.params.id));

const form = reactive({
  nome: "",
  rg: "",
  cpf: "",
  endereco: "",
  cep: "",
  cidade: "",
  uf: "",
  email: "",
  senha: "",
  ativo: true,
  roles: []
});

async function carregar() {
  if (!isEdit.value) {
    return;
  }
  const dados = await api.get(`/api/configuracao/usuarios/${route.params.id}`);
  Object.assign(form, {
    nome: dados.nome,
    rg: dados.rg,
    cpf: dados.cpf,
    endereco: dados.endereco,
    cep: dados.cep,
    cidade: dados.cidade,
    uf: dados.uf,
    email: dados.email,
    ativo: dados.ativo,
    roles: dados.roles || []
  });
}

async function salvar() {
  const payload = {
    ...form,
    senha: form.senha || ""
  };

  if (isEdit.value) {
    await api.put(`/api/configuracao/usuarios/${route.params.id}`, payload);
  } else {
    await api.post("/api/configuracao/usuarios", payload);
  }

  router.push("/usuarios");
}

onMounted(carregar);
</script>

<style scoped>
.roles {
  display: flex;
  gap: 16px;
  flex-wrap: wrap;
}

.role-item {
  display: flex;
  align-items: center;
  gap: 8px;
  background: var(--surface-strong);
  padding: 8px 12px;
  border-radius: 999px;
  border: 1px solid var(--stroke);
}
</style>

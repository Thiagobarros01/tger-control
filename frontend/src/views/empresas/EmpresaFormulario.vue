<template>
  <section class="card">
    <div class="page-header">
      <div>
        <h2>{{ isEdit ? "Editar empresa" : "Nova empresa" }}</h2>
        <p class="helper">Identificação jurídica.</p>
      </div>
    </div>

    <form class="form-grid" @submit.prevent="salvar">
      <div class="form-row">
        <label>
          <span>Descrição</span>
          <input v-model="form.descricao" required />
        </label>
        <label>
          <span>CNPJ</span>
          <input v-model="form.cnpj" required />
        </label>
      </div>

      <div class="form-row">
        <button class="btn-primary" type="submit">Salvar</button>
        <RouterLink class="btn-secondary" to="/empresas">Voltar</RouterLink>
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

const form = reactive({
  descricao: "",
  cnpj: ""
});

async function carregar() {
  if (!isEdit.value) {
    return;
  }
  const dados = await api.get(`/api/configuracao/empresas/${route.params.id}`);
  Object.assign(form, dados);
}

async function salvar() {
  if (isEdit.value) {
    await api.put(`/api/configuracao/empresas/${route.params.id}`, form);
  } else {
    await api.post("/api/configuracao/empresas", form);
  }
  router.push("/empresas");
}

onMounted(carregar);
</script>

<template>
  <section class="card">
    <div class="page-header">
      <div>
        <h2>{{ isEdit ? "Editar equipamento" : "Novo equipamento" }}</h2>
        <p class="helper">Dados técnicos e responsabilidade.</p>
      </div>
    </div>

    <form class="form-grid" @submit.prevent="salvar">
      <div class="form-row">
        <label>
          <span>Descrição</span>
          <input v-model="form.descricao" required />
        </label>
        <label>
          <span>Tipo</span>
          <select v-model="form.tipoEquipamento" required>
            <option v-for="tipo in tiposEquipamento" :key="tipo" :value="tipo">{{ tipo }}</option>
          </select>
        </label>
      </div>

      <div class="form-row">
        <label>
          <span>Setor</span>
          <input v-model="form.setor" />
        </label>
        <label>
          <span>Responsável (ID)</span>
          <input v-model.number="form.responsavelId" type="number" placeholder="Se vazio, usa o usuário logado" />
        </label>
      </div>

      <div class="form-row-3">
        <label>
          <span>IP</span>
          <input v-model="form.ip" />
        </label>
        <label>
          <span>Status</span>
          <select v-model="form.status" required>
            <option v-for="status in statusEquipamento" :key="status" :value="status">{{ status }}</option>
          </select>
        </label>
        <label>
          <span>Valor</span>
          <input v-model.number="form.valor" type="number" step="0.01" />
        </label>
      </div>

      <div class="form-row-3">
        <label>
          <span>Ativo</span>
          <select v-model="form.ativo">
            <option :value="true">Ativo</option>
            <option :value="false">Inativo</option>
          </select>
        </label>
        <label>
          <span>Terceirizado</span>
          <select v-model="form.terceirizado">
            <option :value="true">Sim</option>
            <option :value="false">Não</option>
          </select>
        </label>
        <label>
          <span>IMEI</span>
          <input v-model="form.imei" />
        </label>
      </div>

      <div class="form-row">
        <label>
          <span>RAM</span>
          <input v-model="form.ram" />
        </label>
        <label>
          <span>Memória interna</span>
          <input v-model="form.memoriaInterna" />
        </label>
      </div>

      <label>
        <span>Adicionais</span>
        <textarea v-model="form.adicionais" rows="3"></textarea>
      </label>

      <div class="form-row">
        <button class="btn-primary" type="submit">Salvar</button>
        <RouterLink class="btn-secondary" to="/equipamentos">Voltar</RouterLink>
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

const tiposEquipamento = ["DESKTOP", "NOTEBOOK", "CELULAR", "IMPRESSORA", "SERVIDOR", "OUTRO"];
const statusEquipamento = ["NOVO", "USADO", "VELHO", "DANIFICADO"];

const form = reactive({
  descricao: "",
  tipoEquipamento: "NOTEBOOK",
  setor: "",
  responsavelId: null,
  ip: "",
  ativo: true,
  terceirizado: false,
  imei: "",
  ram: "",
  memoriaInterna: "",
  adicionais: "",
  status: "NOVO",
  valor: null
});

async function carregar() {
  if (!isEdit.value) {
    return;
  }
  const dados = await api.get(`/api/ti/equipamentos/${route.params.id}`);
  Object.assign(form, {
    descricao: dados.descricao,
    tipoEquipamento: dados.tipoEquipamento,
    setor: dados.setor,
    responsavelId: dados.responsavelId,
    ip: dados.ip,
    ativo: dados.ativo,
    terceirizado: dados.terceirizado,
    imei: dados.imei,
    ram: dados.ram,
    memoriaInterna: dados.memoriaInterna,
    adicionais: dados.adicionais,
    status: dados.status,
    valor: dados.valor
  });
}

async function salvar() {
  const payload = {
    ...form,
    responsavelId: form.responsavelId || null
  };

  if (isEdit.value) {
    await api.put(`/api/ti/equipamentos/${route.params.id}`, payload);
  } else {
    await api.post("/api/ti/equipamentos", payload);
  }
  router.push("/equipamentos");
}

onMounted(carregar);
</script>

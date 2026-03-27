<template>
  <div class="login">
    <div class="login-card">
      <div class="brand">
        <div class="logo">TC</div>
        <div>
          <p class="brand-name">TGER Control</p>
          <p class="brand-sub">Acesso seguro</p>
        </div>
      </div>

      <h1>Entrar</h1>
      <p class="helper">Use suas credenciais corporativas.</p>

      <form class="form-grid" @submit.prevent="entrar">
        <label>
          <span>E-mail</span>
          <input v-model="form.email" type="email" placeholder="seu.nome@empresa.com" required />
        </label>
        <label>
          <span>Senha</span>
          <input v-model="form.senha" type="password" placeholder="••••••••" required />
        </label>

        <p v-if="erro" class="erro">{{ erro }}</p>

        <button class="btn-primary" type="submit" :disabled="carregando">
          {{ carregando ? "Entrando..." : "Entrar" }}
        </button>
      </form>

      <div class="login-footer">
        <span class="badge">JWT</span>
        <span class="badge">Spring Boot</span>
        <span class="badge">PostgreSQL</span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from "vue";
import { useRouter } from "vue-router";
import { api } from "../services/api";
import { salvarSessao } from "../services/auth";

const router = useRouter();
const form = reactive({
  email: "",
  senha: ""
});
const carregando = ref(false);
const erro = ref("");

async function entrar() {
  erro.value = "";
  carregando.value = true;
  try {
    const dados = await api.post("/api/auth/login", form);
    salvarSessao(dados);
    router.push("/");
  } catch (err) {
    erro.value = err.message || "Falha ao autenticar";
  } finally {
    carregando.value = false;
  }
}
</script>

<style scoped>
.login {
  min-height: 100vh;
  display: grid;
  place-items: center;
  background: radial-gradient(circle at top right, rgba(76, 201, 240, 0.18), transparent 55%),
    radial-gradient(circle at 20% 80%, rgba(58, 134, 255, 0.2), transparent 45%);
  padding: 40px 20px;
}

.login-card {
  width: min(420px, 90vw);
  background: var(--surface);
  border: 1px solid var(--stroke);
  border-radius: 20px;
  padding: 30px;
  box-shadow: 0 24px 60px rgba(0, 0, 0, 0.4);
}

.brand {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 20px;
}

.logo {
  width: 48px;
  height: 48px;
  border-radius: 16px;
  display: grid;
  place-items: center;
  background: linear-gradient(135deg, var(--primary), var(--primary-strong));
  color: #0b0f14;
  font-weight: 700;
}

.brand-name {
  margin: 0;
  font-weight: 700;
}

.brand-sub {
  margin: 4px 0 0;
  color: var(--muted);
  font-size: 0.85rem;
}

h1 {
  margin: 0 0 8px;
}

.erro {
  color: var(--danger);
  margin: 0;
  font-size: 0.9rem;
}

.login-footer {
  display: flex;
  gap: 8px;
  margin-top: 20px;
  flex-wrap: wrap;
}
</style>

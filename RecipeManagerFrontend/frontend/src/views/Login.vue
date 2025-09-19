<template>
  <div class="login-container">
    <h2 class="login-title">Вход в систему</h2>
    <form @submit.prevent="handleLogin" class="login-form">
      <div class="form-group">
        <label for="username" class="form-label">Username:</label>
        <input
          v-model="username"
          type="text"
          id="username"
          required
          class="form-input"
          placeholder="Введите ваш username"
        >
      </div>

      <div class="form-group">
        <label for="password" class="form-label">Пароль:</label>
        <input
          v-model="password"
          type="password"
          id="password"
          required
          class="form-input"
          placeholder="Введите ваш пароль"
        >
      </div>

      <button type="submit" class="submit-btn">Войти</button>
    </form>

    <div class="register-link">
      Нет аккаунта? <router-link to="/register">Зарегистрируйтесь</router-link>
    </div>

    <div v-if="errorMessage" class="error-message">
      {{ errorMessage }}
    </div>
  </div>
</template>

<script>
import apiClient from '@/api/api'
import api from "@/api/api";

export default {
  data() {
    return {
      username: '',
      password: '',
      errorMessage: ''
    }
  },
  methods: {
    async handleLogin() {
      this.errorMessage = '';

      try {
        const response = await api.login({
          username: this.username,
          password: this.password
        })

        if (response.data?.token) {
          localStorage.setItem('token', response.data.token);
          console.log('Токен сохранён:', response.data.token);

          api.client.defaults.headers.common['Authorization'] = `Bearer ${response.data.token}`;

          await this.$router.push('/');
          window.location.reload(); // Для гарантированного обновления состояния

        } else {
          console.error('Токен не получен в ответе:', response);
          this.errorMessage = 'Ошибка сервера: токен не получен';
        }
      } catch (error) {
        console.error('Ошибка входа:', error);
        this.errorMessage = error.response?.data?.message ||
          error.message ||
          'Ошибка входа. Проверьте данные';
      }
    }
  }
}
</script>

<style scoped>
.login-container {
  max-width: 500px;
  margin: 2rem auto;
  padding: 2rem;
  background: #f8f9fa;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.login-title {
  text-align: center;
  color: #666666;
  margin-bottom: 1.5rem;
  font-size: 1.8rem;
}

.login-form {
  display: flex;
  flex-direction: column;
  gap: 1.2rem;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.form-label {
  color: #666666;
  font-size: 1rem;
}

.form-input {
  padding: 0.75rem;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 1rem;
  transition: border-color 0.3s;
}

.form-input:focus {
  outline: none;
  border-color: #42b983;
}

.submit-btn {
  padding: 0.75rem;
  background-color: #42b983;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 1rem;
  margin-top: 1rem;
  transition: background-color 0.3s;
}

.submit-btn:hover {
  background-color: #3aa876;
}

.register-link {
  text-align: center;
  margin-top: 1.5rem;
  color: #666666;
  font-size: 0.9rem;
}

.register-link a {
  color: #42b983;
  text-decoration: none;
}

.register-link a:hover {
  text-decoration: underline;
}

.error-message {
  color: #dc3545;
  margin-top: 1rem;
  text-align: center;
  font-size: 0.9rem;
}

</style>

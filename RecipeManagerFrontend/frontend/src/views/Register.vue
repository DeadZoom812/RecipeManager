<template>
  <div class="register-container">
    <h2 class="register-title">Регистрация</h2>
    <form @submit.prevent="handleRegister" class="register-form">
      <div class="form-group">
        <label for="name" class="name">Имя:</label>
        <input
          v-model="form.name"
          type="text"
          id="name"
          required
          class="form-input"
        >
      </div>

      <div class="form-group">
        <label for="username" class="user_name">Имя пользователя:</label>

        <input
          v-model="form.username"
          type="text"
          placeholder="Придумайте имя пользователя"
          @input="form.username = $event.target.value"
          class="form-input"
        >
      </div>

      <div class="form-group">
        <label for="email" class="emal">Email:</label>
        <input
          v-model="form.email"
          type="email"
          id="email"
          required
          class="form-input"
        >
      </div>

      <div class="form-group">
        <label for="password" class="pass">Пароль (мин. 5 символов):</label>
        <input
          v-model="form.password"
          type="password"
          id="password"
          required
          minlength="5"
          class="form-input"
        >
      </div>

      <button type="submit" class="submit-btn">Зарегистрироваться</button>
    </form>

    <div class="login-link">
      Уже есть аккаунт? <router-link to="/login">Войти</router-link>
    </div>

    <div v-if="errorMessage" class="error-message">
      {{ errorMessage }}
    </div>

    <div v-if="successMessage" class="success-message">
      {{ successMessage }}
    </div>
  </div>
</template>

<script>
import apiClient from '@/api/api';

export default {
  data() {
    return {
      form: {
        name: '',
        username: '',
        email: '',
        password: ''
      },
      errorMessage: '',
      successMessage: ''
    }
  },
  methods: {
    async handleRegister() {
      this.errorMessage = '';
      this.successMessage = '';

      try {
        const response = await apiClient.register(this.form);

        if (response.data) {
          this.successMessage = 'Регистрация прошла успешно! Вы будете перенаправлены на страницу входа.';

          this.form = {
            name: '',
            username: '',
            email: '',
            password: ''
          };

          setTimeout(() => {
            this.$router.push('/login');
          }, 2000);
        }
      } catch (error) {
        if (error.response) {
          if (error.response.status === 400) {
            this.errorMessage = 'Ошибка валидации: проверьте введенные данные';
          } else if (error.response.data && error.response.data.message) {
            this.errorMessage = error.response.data.message;
          } else {
            this.errorMessage = 'Произошла ошибка при регистрации';
          }
        } else {
          this.errorMessage = 'Не удалось подключиться к серверу';
        }
        console.error('Ошибка регистрации:', error);
      }
    }
  }
}
</script>

<style scoped>
.name{
  color: #666666;
}
.user_name{
  color: #666666;
}
.emal{
  color: #666666;
}
.pass{
  color: #666666;
}
.register-container {
  max-width: 500px;
  margin: 2rem auto;
  padding: 2rem;
  background: #f8f9fa;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.register-title {
  text-align: center;
  color: #333;
  margin-bottom: 1.5rem;
}

.register-form {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.form-input {
  padding: 0.75rem;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 1rem;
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
}

.submit-btn:hover {
  background-color: #3aa876;
}

.login-link {
  text-align: center;
  margin-top: 1rem;
  color: #666;
}

.error-message {
  color: #dc3545;
  margin-top: 1rem;
  text-align: center;
}

.success-message {
  color: #28a745;
  margin-top: 1rem;
  text-align: center;
}
</style>

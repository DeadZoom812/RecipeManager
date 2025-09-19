<template>
  <div class="home">
    <header class="hero">
      <nav class = "main-nav">
        <router-link
          v-if="isAdmin"
          to="/admin/recipes"
          class="nav-link"
        >
          Модерация
        </router-link>
        <router-link to="/recipes" class="nav-link">Рецепты</router-link>
        <router-link to="/favorites" class="nav-link">Избранное</router-link>
        <router-link to="/shopping-list" class="nav-link">Список покупок</router-link>
        <template v-if="isAuthenticated">
          <button class="nav-link" @click="logout">Выйти</button>
        </template>
        <template v-else>
          <router-link to="/login" class="nav-link">Войти</router-link>
          <router-link to="/register" class="nav-link">Регистрация</router-link>
        </template>

        <router-link
          v-if="isAuthenticated"
          to="/profile"
          class="nav-link"
        >
          Мой профиль
        </router-link>
      </nav>

      <h1>Recipes Manager</h1>
      <p class="subtitle">{{ welcomeMessage }}</p>

      <div class="search-bar">
        <input
          v-model="searchQuery"
          placeholder="Ищите рецепты по ингредеиентам"
          @keyup.enter="searchRecipes"
        >
        <button @click="searchRecipes">
          <i class="fas fa-search"></i> Поиск
        </button>
      </div>
    </header>

    <section class="features">
      <div class="feature-card">
        <i class="fas fa-search"></i>
        <h3>Умный поиск</h3>
        <p>Найдите рецепты по имеющимся ингредиентам</p>
        <div class="stats">Доступно рецептов: {{ totalRecipes }}</div>
      </div>

      <div class="feature-card">
        <i class="fas fa-heart"></i>
        <h3>Избранное</h3>
        <p>Сохраняйте любимые рецепты</p>
      </div>

      <div class="feature-card">
        <i class="fas fa-list-alt"></i>
        <h3>Списки покупок</h3>
        <p>Автоматически генерируйте список недостающих продуктов</p>
        <div class="stats">Рекомендуем: {{ featuredRecipe }}</div>
      </div>
    </section>
  </div>
</template>

<script>
import apiClient from '@/api/api';

export default {
  data() {
    return {
      searchQuery: '',
      welcomeMessage: 'Загрузка...',
      totalRecipes: 0,
      featuredRecipe: '',
      isAuthenticated: false,
      isAdmin: false
    }
  },
  async created() {
    await this.checkAuth()
    try {
      const response = await apiClient.homepage();
      this.welcomeMessage = response.data.welcomeMessage;
      this.totalRecipes = response.data.totalRecipes;
      this.featuredRecipe = response.data.featuredRecipe;
    } catch (error) {
      console.error('Ошибка загрузки данных:', error);
      this.welcomeMessage = 'Добро пожаловать в Recipes Manager!';
    }
  },
  methods: {
    searchRecipes() {
      if (this.searchQuery.trim()) {
        this.$router.push({
          path: '/search',
          query: { q: this.searchQuery }
        });
      }
    },
    async checkAuth() {
      try {
        const response = await apiClient.getCurrentUser();
        this.isAuthenticated = response.status === 200;
        this.isAdmin = response.data?.role === 'ADMIN';
      } catch (error) {
        this.isAuthenticated = false;
        this.isAdmin = false;
      }
    },
    async logout() {
      try {
        await apiClient.logout();
        this.isAuthenticated = false;
        this.$router.push('/login');
      } catch (error) {
        console.error('Ошибка выхода: ', error)
      }
    }
  }
}
</script>

<style scoped>
.home {
  max-width: 1920px;
  margin: 0 auto;
  padding: 2rem;
}

.stats{
  color: #7f8c8d;
}

.hero {
  position: relative;
  text-align: center;
  padding: 4rem 0;
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
  border-radius: 10px;
  margin-bottom: 3rem;
}

.hero h1 {
  font-size: 3rem;
  color: #2c3e50;
  margin-bottom: 1rem;
}

.main-nav{
  position: absolute;
  top: 30px;
  right: 20px;
  display: flex;
  justify-content: center;
  gap: 5.5rem;
  flex-wrap: wrap;
}

.nav-link {
  color: #2c3e50;
  text-decoration: none;
  font-weight: 600;
  font-size: 1rem;
  padding: 0.3rem 1.5rem;
  border-radius: 7px;
  transition: all 0.3s ease;
  background-color: rgba(255, 255, 255, 0.2);
  border: 1.6px solid rgba(66, 185, 131, 0.3);
}

.main-nav a:hover {
  color: #42b983;
}

.main-nav a.router-link-exact-active {
  color: #42b983;
  border-bottom: 2px solid #42b983;
}

.subtitle {
  font-size: 1.2rem;
  color: #7f8c8d;
  max-width: 600px;
  margin: 0 auto 2rem;
}

.search-bar {
  display: flex;
  max-width: 600px;
  margin: 0 auto;
}

.search-bar input {
  flex: 1;
  padding: 0.8rem;
  border: 1px solid #ddd;
  border-radius: 4px 0 0 4px;
  font-size: 1rem;
}

.search-bar button {
  padding: 0 1.5rem;
  background-color: #42b983;
  color: white;
  border: none;
  border-radius: 0 4px 4px 0;
  cursor: pointer;
  transition: background-color 0.3s;
}

.search-bar button:hover {
  background-color: #3aa876;
}

.features {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 2rem;
}

.feature-card {
  padding: 2rem;
  background: #e4eaf2;
  border-radius: 8px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  text-align: center;
  transition: transform 0.3s;
}

.feature-card:hover {
  transform: translateY(-5px);
}

.feature-card i {
  font-size: 2.5rem;
  color: #42b983;
  margin-bottom: 1rem;
}

.feature-card h3 {
  margin-bottom: 0.5rem;
  color: #2c3e50;
}

.feature-card p {
  color: #7f8c8d;
}
</style>

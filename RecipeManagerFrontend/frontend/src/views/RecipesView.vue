<template>
  <div class="recipes-container">
    <div class="header">
    <h1 class="title">Список рецептов</h1>
    <router-link to="/" class="back-button">← Назад</router-link>
      <div>
        <router-link
          to="/add-recipe"
          class="add-recipe-btn"
        >
          Добавить рецепт
        </router-link>
      </div>
    </div>
    <div v-if="loading" class="loading">Загрузка...</div>

    <div v-else>
      <div v-if="recipes.length === 0" class="no-recipes">
        Рецепты не найдены
      </div>

      <div v-for="recipe in recipes" :key="recipe.id" class="recipe-card">
        <img
          v-if="recipe.imageName"
          :src="getImageUrl(recipe.imageName)"
          :alt="recipe.name"
          class="recipe-image"
        >
        <div v-else class="no-image">Нет изображения</div>
        <div class="recipe-actions" v-if="isAdmin">
          <button @click="deleteRecipe(recipe.id)" class="delete-btn">
            Удалить рецепт
          </button>
        </div>
        <div class="recipe-info">
          <h2 class="recipe-name">{{ recipe.title }}</h2>
          <p class="description">{{ recipe.description }}</p>
          <div class="footer">
            <div class="recipe-meta">
              <span class="author">Автор: {{ recipe.authorUsername }}</span>
              <span class="cook-time">⏱ {{ recipe.cook_time }} мин</span>
            </div>
            <router-link
              :to = "`/recipes/${recipe.id}`"
              class = "view-button"
            >
              Перейти
            </router-link>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import apiClient from '@/api/api';
import api from "@/api/api";

export default {
  data() {
    return {
      recipes: [],
      loading: true,
      isAdmin: false
    }
  },
  async created() {
    await this.checkAdminStatus();
    try {
      const response = await apiClient.getRecipes('/recipes');
      this.recipes = response.data;
    } catch (error) {
      console.error('Ошибка при загрузке рецептов:', error);
    } finally {
      this.loading = false;
    }
  },
  methods: {
    getImageUrl(imageName) {
      const baseUrl = window.location.origin.replace(/:\d+$/, ':8080');
      return `${baseUrl}/images/${imageName}`;
    },
    async checkAdminStatus() {
      try {
        const response = await apiClient.getCurrentUser();
        this.isAdmin = response.data?.role === 'ADMIN';
      } catch (error) {
        this.isAdmin = false;
      }
    },
    async deleteRecipe(id) {
      if (confirm('Вы уверены, что хотите удалить этот рецепт?')) {
        try {
          await api.deleteRecipe(id);
          this.recipes = this.recipes.filter(r => r.id !== id);
        } catch (error) {
          console.error('Ошибка при удалении:', error);
          alert('Не удалось удалить рецепт');
        }
      }
    }
  }
}
</script>

<style scoped>

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.title {
  color: #666666;
  margin-bottom: 2rem;
}

.recipes-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 2rem;
}

.loading, .no-recipes {
  text-align: center;
  padding: 2rem;
  color: #666;
}

.recipe-card {
  display: flex;
  gap: 1.5rem;
  background: white;
  border-radius: 8px;
  padding: 1.5rem;
  margin-bottom: 1.5rem;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.recipe-image {
  width: 170px;
  height: 170px;
  object-fit: cover;
  border-radius: 8px;
  flex-shrink: 0;
}
.back-button {
  color: #42b983;
  text-decoration: none;
  font-size: 1.1rem;
}
.add-recipe-btn{
  color: #42b983;
  text-decoration: none;
  font-size: 1.1rem;
}
.no-image {
  width: 120px;
  height: 120px;
  background: #f5f5f5;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 8px;
  color: #999;
  flex-shrink: 0;
}

.recipe-info {
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.recipe-name {
  color: #2c3e50;
  margin: 0 0 0.5rem 0;
  font-size: 1.2rem;
}

.description {
  color: #666;
  margin-bottom: 0.5rem;
  line-height: 1.4;
}

.cook-time {
  color: #42b983;
  font-size: 1rem;
  margin-left: 10px;
}
.footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: auto;
}
.view-button {
  background: #42b983;
  color: white;
  padding: 6px 12px;
  border-radius: 4px;
  text-decoration: none;
  font-size: 0.9rem;
  transition: background 0.3s;
}
.view-button:hover{
  background: #3aa876;
}

.delete-btn {
  background: #ff6b6b;
  color: white;
  border: none;
  padding: 5px 10px;
  border-radius: 4px;
  cursor: pointer;
  margin-left: 10px;
}

.recipe-actions {
  margin-top: 10px;
  display: flex;
  justify-content: flex-end;
}
</style>

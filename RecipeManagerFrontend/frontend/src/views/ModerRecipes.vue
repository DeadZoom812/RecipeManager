<template>
  <div class="admin-recipes">
    <h2>Рецепты на модерации</h2>

    <div v-if="pendingRecipes.length === 0" class="no-recipes">
      Нет рецептов для модерации
    </div>

    <div v-for="recipe in pendingRecipes" :key="recipe.id" class="recipe-card">
      <h3>{{ recipe.title }}</h3>
      <p>Автор: {{ recipe.authorUsername }}</p>
      <p>Время приготовления: {{ recipe.cook_time }} мин</p>

      <div class="actions">
        <button @click="approveRecipe(recipe.id)" class="approve-btn">Одобрить</button>
        <button @click="rejectRecipe(recipe.id)" class="reject-btn">Отклонить</button>
        <router-link :to="`/recipes/${recipe.id}`" class="view-btn">Просмотреть</router-link>
      </div>
    </div>
  </div>
</template>

<script>
import apiClient from '@/api/api';

export default {
  data() {
    return {
      pendingRecipes: []
    };
  },
  async created() {
    await this.loadPendingRecipes();
  },
  methods: {
    async loadPendingRecipes() {
      try {
        const response = await apiClient.getPendingRecipes();
        this.pendingRecipes = response.data;
      } catch (error) {
        console.error('Ошибка загрузки рецептов:', error);
      }
    },
    async approveRecipe(id) {
      try {
        await apiClient.approveRecipe(id);
        this.pendingRecipes = this.pendingRecipes.filter(r => r.id !== id);
      } catch (error) {
        console.error('Ошибка одобрения рецепта:', error);
      }
    },
    async rejectRecipe(id) {
      try {
        await apiClient.rejectRecipe(id);
        this.pendingRecipes = this.pendingRecipes.filter(r => r.id !== id);
      } catch (error) {
        console.error('Ошибка отклонения рецепта:', error);
      }
    }
  }
};
</script>

<style scoped>
.admin-recipes {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}

.recipe-card {
  border: 1px solid #ddd;
  padding: 15px;
  margin-bottom: 15px;
  border-radius: 5px;
}

.actions {
  display: flex;
  gap: 10px;
  margin-top: 10px;
}

.approve-btn {
  background-color: #42b983;
  color: white;
}

.reject-btn {
  background-color: #ff6b6b;
  color: white;
}

.view-btn {
  background-color: #3498db;
  color: white;
  text-decoration: none;
  padding: 5px 10px;
  border-radius: 3px;
}
</style>

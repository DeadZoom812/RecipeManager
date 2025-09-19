<template>
  <div class="recipe-detail">
    <div class="header">
      <h1 class="recipe-name">{{ recipe.title }}</h1>
      <router-link to="/recipes" class="back-button">← Назад</router-link>
    </div>

    <button
      @click="toggleFavorite"
      :class="['favorite-btn', { 'is-favorite': isFavorite }]"
    >
      {{ isFavorite ? '❤️ В избранном' : '♡ Добавить в избранное' }}
    </button>

    <div class="author-info">
      <span>Автор: {{ recipe.authorUsername }} </span>
    </div>

    <div class="content">
      <img
        v-if="recipe.imageName"
        :src="getImageUrl(recipe.imageName)"
        :alt="recipe.name"
        class="recipe-image"
      >

      <div class="info-section">
        <div class="cook-time">
          <span>🕒</span> {{ recipe.cook_time }} минут
        </div>

        <div class="ingredients">
          <h2 class="title_ingr">Ингредиенты:</h2>
          <ul>
            <li v-for="(ingredient, index) in recipe.ingredients" :key="index">
              {{ ingredient.name }} - {{ ingredient.weight }} {{(ingredient.unit) }}
              <span class="category">({{(ingredient.category) }})</span>
              <button
                @click="addToShoppingList(ingredient)"
                class="add-button"
              >
                Добавить в список
              </button>
            </li>
          </ul>
          <button
            @click="addAllToShoppingList"
            class="add-all-button"
          >
            Добавить все ингредиенты
          </button>
        </div>

        <div class="steps">
          <h2 class="steps_cook">Шаги приготовления:</h2>
          <ol class="steps-list">
            <li v-for="(steps, index) in recipe.steps" :key="index">
              <span class="step-number">Шаг {{ steps.stepNumber}}:</span>
              {{ steps.description || steps.step }}
            </li>
          </ol>
        </div>
      </div>
    </div>
    <Comments
      v-if="recipe.id"
      :recipe-id="recipe.id"
      :is-authenticated="isAuthenticated"
      :current-user="currentUser"
    />
  </div>
</template>

<script>
import apiClient from '@/api/api';
import api from "@/api/api";
import Comments from "@/views/Comments.vue";

export default {
  components: {Comments},
  data() {
    return {
      recipe: {
        ingredients: [],
        steps: [],
        currentUser: null
      },
      isFavorite: false,
      isAuthenticated: false
    }
  },
  mounted(){
    console.log("Recipde ID:", this.$route.params.id);
  },
  async created() {
    await this.checkAuth();
    const response = await apiClient.getRecipeDetail(`${this.$route.params.id}`);
    this.recipe = response.data;

    if (this.isAuthenticated) {
      await this.checkFavoriteStatus();
    }
  },
  methods: {
    getImageUrl(imageName) {
      const baseUrl = window.location.origin.replace(/:\d+$/, ':8080');
      return `${baseUrl}/images/${imageName}`;
    },
    async addToShoppingList(ingredient) {
      try {
        await api.addToShoppingList({
          name: ingredient.name,
          weight: ingredient.weight,
          unit: ingredient.unit,
          category: ingredient.category,
          purchased: ingredient.purchased
        });
        alert(`${ingredient.name} добавлен в список покупок!`);
      } catch (error) {
        console.error('Ошибка при добавлении:', error);
        alert('Не удалось добавить ингредиент');
      }
    },

    async addAllToShoppingList() {
      try {
        const promises = this.recipe.ingredients.map(ingredient =>
          api.addToShoppingList({
            name: ingredient.name,
            weight: ingredient.weight,
            unit: ingredient.unit,
            category: ingredient.category,
            purchased: ingredient.purchased
          })
        );

        await Promise.all(promises);
        alert('Все ингредиенты добавлены в список покупок!');
      } catch (error) {
        console.error('Ошибка при добавлении:', error);
        alert('Не удалось добавить некоторые ингредиенты');
      }
    },

    async toggleFavorite() {
      try {
        if (this.isFavorite) {
          await api.removeFromFavorites(this.recipe.id);
        } else {
          await api.addToFavorites(this.recipe.id);
        }
        this.isFavorite = !this.isFavorite;

      } catch (error) {
        if (error.response?.status === 401) {
          this.$router.push('/login');
        } else {
          console.error('Ошибка:', error);
        }
      }
    },
    async checkAuth() {
      try {
        const response = await apiClient.getCurrentUser();
        this.isAuthenticated = response.status === 200;
        this.currentUser = {
          username: response.data.username.trim().toLowerCase(),
          role: response.data.role
        };
        console.log('Current user data:', this.currentUser);
      }
      catch (error) {
        this.isAuthenticated = false;
        this.currentUser = null;
      }
    },
    async checkFavoriteStatus() {
      try {
        const response = await api.checkIsFavorite(this.recipe.id);
        this.isFavorite = response.data;
      } catch (error) {
        console.error('Ошибка проверки статуса избранного:', error);
        this.isFavorite = false;
      }
    },
    getCurrentUserId(){
      const storedId = localStorage.getItem('userId');
      if (storedId) {
        return parseInt(storedId);
      }
    },
    async created() {
      if (this.isAuthenticated) {
        await this.checkFavoriteStatus();
      }
    }
  }
};





</script>

<style scoped>

.recipe-name{
  color: #666666;
}
.title_ingr{
  color: #666666;
}
.steps_cook{
  color: #666666;
}
.recipe-detail {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.back-button {
  color: #42b983;
  text-decoration: none;
  font-size: 1.1rem;
}

.content {
  display: flex;
  gap: 30px;
}

.recipe-image {
  width: 200px;
  height: 200px;
  object-fit: cover;
  border-radius: 8px;
  flex-shrink: 0;
}

.info-section {
  flex: 1;
}

.ingredients ul, .steps ol {
  padding-left: 20px;
}

.ingredients li, .steps li {
  margin-bottom: 8px;
}

.category {
  color: #666666;
  font-size: 0.9em;
}

.cook-time {
  color: white;
  background: #42b983;
  padding: 8px 12px;
  border-radius: 4px;
  display: inline-block;
  margin-bottom: 20px;
}
.ingredients{
  color: #666666;
}
.steps-list {
  color: #666666;
  padding-left: 1.5em;
  line-height: 1.6;
}

.step-number {
  font-weight: bold;
  color: #42b983;
  margin-right: 0.5em;
}

.add-button {
  background: #42b983;
  color: white;
  border: none;
  padding: 5px 10px;
  border-radius: 4px;
  margin-left: 10px;
  cursor: pointer;
  font-size: 0.8rem;
}

.add-all-button {
  background: #218838;
  color: white;
  border: none;
  padding: 8px 15px;
  border-radius: 4px;
  margin-top: 15px;
  cursor: pointer;
  font-size: 1rem;
}

.add-button:hover, .add-all-button:hover {
  opacity: 0.9;
}

.favorite-btn {
   background: #f8f9fa;
   border: 1px solid #ddd;
   padding: 0.5rem 1rem;
   border-radius: 4px;
   cursor: pointer;
   margin-top: 1rem;
   transition: all 0.3s;
 }

.favorite-btn:hover {
  background: #f0f0f0;
}

.favorite-btn.is-favorite {
  background: #ffebee;
  border-color: #ef9a9a;
  color: #c62828;
}

</style>

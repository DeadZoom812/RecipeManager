<template>
  <div class="favorites-page">
    <h2 class="title">Избранные рецепты</h2>

    <div v-if="loading" class="loading">Загрузка...</div>

    <div v-else>
      <div v-if="favorites.length === 0" class="empty-favorites">
        У вас пока нет избранных рецептов
      </div>

      <div v-else class="favorites-list">
        <div v-for="recipe in favorites" :key="recipe.id" class="recipe-card">
          <router-link :to="`/recipes/${recipe.id}`" class="recipe-link">
            <img
              v-if="recipe.imageName"
              :src="getImageUrl(recipe.imageName)"
              :alt="recipe.title"
              class="recipe-image"
            >
            <div v-else class="no-image">Нет изображения</div>

            <div class="recipe-info">
              <h3 class="recipe-title">{{ recipe.title }}</h3>
              <p class="recipe-description">{{ recipe.description }}</p>
              <div class="recipe-meta">
                <span class="cook-time">⏱ {{ recipe.cook_time }} мин</span>
              </div>
            </div>
          </router-link>

          <button
            @click.stop="removeFromFavorites(recipe.id)"
            class="remove-btn"
          >
            Удалить из избранного
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import api from '@/api/api';

export default {
  data() {
    return {
      favorites: [],
      loading: true
    };
  },
  methods: {
    getImageUrl(imageName) {
      const baseUrl = window.location.origin.replace(/:\d+$/, ':8080');
      return `${baseUrl}/images/${imageName}`;
    },
    async loadFavorites() {
      try {
        this.loading = true;
        const response = await api.getFavorites();
        this.favorites = response.data;
      } catch (error) {
        console.error('Ошибка загрузки избранного:', error);
      } finally {
        this.loading = false;
      }
    },
    async removeFromFavorites(recipeId) {
      try {
        await api.removeFromFavorites(recipeId);
        this.favorites = this.favorites.filter(r => r.id !== recipeId);
      } catch (error) {
        console.error('Ошибка удаления из избранного:', error);
      }
    }
  },
  async created() {
    await this.loadFavorites();
  }
};
</script>

<style scoped>
.favorites-page {
  max-width: 1200px;
  margin: 0 auto;
  padding: 2rem;
}

.title {
  color: #2c3e50;
  margin-bottom: 2rem;
  text-align: center;
}

.favorites-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 2rem;
}

.recipe-card {
  position: relative;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
}

.recipe-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(0, 0, 0, 0.1);
}

.recipe-link {
  text-decoration: none;
  color: inherit;
  display: block;
}

.recipe-image {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.no-image {
  height: 200px;
  background: #f5f5f5;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #999;
}

.recipe-info {
  padding: 1rem;
}

.recipe-title {
  margin: 0 0 0.5rem 0;
  color: #2c3e50;
}

.recipe-description {
  color: #666;
  margin-bottom: 1rem;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.recipe-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.cook-time {
  color: #42b983;
  font-size: 0.9rem;
}

.remove-btn {
  position: absolute;
  top: 10px;
  right: 10px;
  background: rgba(255, 99, 71, 0.9);
  color: white;
  border: none;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  cursor: pointer;
  transition: background 0.3s;
}

.remove-btn:hover {
  background: rgba(255, 99, 71, 1);
}

.empty-favorites {
  text-align: center;
  color: #666;
  padding: 2rem;
  font-size: 1.1rem;
}

.loading {
  text-align: center;
  padding: 2rem;
  color: #666;
}
</style>

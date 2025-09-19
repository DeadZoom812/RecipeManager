<template>
  <div class="recipes-list">
    <div v-if="recipes.length === 0" class="no-recipes">
      Рецепты не найдены
    </div>

    <div v-for="recipe in recipes" :key="recipe.id" class="recipe-card">
      <img
        v-if="recipe.imageName"
        :src="getImageUrl(recipe.imageName)"
        :alt="recipe.title"
        class="recipe-image"
      >
      <div v-else class="no-image">Нет изображения</div>

      <div class="recipe-info">
        <h2 class="recipe-name">{{ recipe.title }}</h2>
        <p class="description">{{ recipe.description }}</p>
        <div class="footer">
          <div class="cook-time">
            Время приготовления: {{ recipe.cook_time }} минут
          </div>
          <router-link
            :to="`/recipes/${recipe.id}`"
            class="view-button"
          >
            Перейти
          </router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  props: {
    recipes: {
      type: Array,
      required: true
    }
  },
  methods: {
    getImageUrl(imageName) {
      const baseUrl = window.location.origin.replace(/:\d+$/, ':8080');
      return `${baseUrl}/images/${imageName}`;
    }
  }
}
</script>

<style scoped>
.recipes-list {
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
}

.no-recipes {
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
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.recipe-image {
  width: 150px;
  height: 150px;
  object-fit: cover;
  border-radius: 8px;
  flex-shrink: 0;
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
  font-size: 0.9rem;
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

.view-button:hover {
  background: #3aa876;
}
</style>

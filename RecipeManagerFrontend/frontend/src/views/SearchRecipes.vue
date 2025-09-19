<template>
  <div class="search-container">
    <h2 class="title">Поиск рецептов по ингредиентам</h2>

    <div class="search-controls">
      <div class="ingredients-input">
        <input
          v-model="newIngredient"
          placeholder="Добавьте ингредиент"
          @keyup.enter="addIngredient"
        >
        <button @click="addIngredient">+</button>
      </div>

      <div class="ingredients-list">
        <div v-for="(ingredient, index) in searchDTO.ingredients"
             :key="index" class="ingredient-tag">
          {{ ingredient }}
          <button @click="removeIngredient(index)">×</button>
        </div>
      </div>

      <div class="search-options">
        <label class="choose1">
          <input type="checkbox" v-model="searchDTO.strictSearch">
          Только рецепты со ВСЕМИ указанными ингредиентами
        </label>
        <label class="choose2">
          <input type="checkbox" v-model="searchDTO.partialMatch">
          Искать по частичному совпадению
        </label>
      </div>

      <button @click="search" class="search-button">Найти рецепты</button>
    </div>

    <div v-if="loading" class="loading">Поиск...</div>

    <div v-if="error" class="error">{{ error }}</div>

    <div v-if="results.length > 0" class="results">
      <h3 class="find_recipes">Найдено рецептов: {{ results.length }}</h3>
      <RecipeList :recipes="results" />
    </div>
    <div v-if="results.length === 0" class="no-recipes">
      По вашему запросу ничего не найдено
    </div>
  </div>
</template>

<script>
import api from '@/api/api';
import RecipeList from '@/components/FindRecipes.vue';

export default {
  components: {
    RecipeList
  },
  data() {
    return {
      newIngredient: '',
      searchDTO: {
        ingredients: [],
        strictSearch: false,
        partialMatch: false
      },
      results: [],
      loading: false,
      error: null
    };
  },
  methods: {
    addIngredient() {
      if (this.newIngredient.trim() && !this.searchDTO.ingredients.includes(this.newIngredient.trim())) {
        this.searchDTO.ingredients.push(this.newIngredient.trim());
        this.newIngredient = '';
      }
    },
    removeIngredient(index) {
      this.searchDTO.ingredients.splice(index, 1);
    },
    async search() {
      if (this.searchDTO.ingredients.length === 0) {
        this.error = 'Добавьте хотя бы один ингредиент';
        return;
      }

      this.loading = true;
      this.error = null;

      try {
        const response = await api.searchRecipes(this.searchDTO);
        this.results = response.data;
      } catch (error) {
        this.error = 'Ошибка при поиске рецептов';
        console.error(error);
      } finally {
        this.loading = false;
      }
    }
  }
};
</script>

<style scoped>
.title{
  color: #666666;
}
.choose1{
  color: #666666;
}
.choose2{
  color: #666666;
}
.find_recipes{
  color: #666666;
}
.search-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}

.no-recipes{
  color: #666666;
}

.ingredients-input {
  display: flex;
  margin-bottom: 10px;
}

.ingredients-input input {
  flex-grow: 1;
  padding: 8px;
  margin-right: 5px;
}

.ingredients-list {
  display: flex;
  flex-wrap: wrap;
  gap: 5px;
  margin-bottom: 15px;
}

.ingredient-tag {
  background: #42b983;
  color: white;
  padding: 5px 10px;
  border-radius: 15px;
  display: flex;
  align-items: center;
}

.ingredient-tag button {
  background: none;
  border: none;
  color: white;
  margin-left: 5px;
  cursor: pointer;
}

.search-options {
  margin-bottom: 15px;
}

.search-button {
  background: #42b983;
  color: white;
  border: none;
  padding: 10px 15px;
  border-radius: 4px;
  cursor: pointer;
}

.loading, .error {
  margin: 15px 0;
  text-align: center;
}

.error {
  color: #ff6b6b;
}
</style>

<template>
  <div class="add-recipe-form">
    <h2>Добавить новый рецепт</h2>

    <form @submit.prevent="submitRecipe" enctype="multipart/form-data">
      <div class="form-group">
        <label>Название рецепта:</label>
        <input v-model="recipe.title" required>
      </div>

      <div class="form-group">
        <label>Время приготовления (мин):</label>
        <input v-model.number="recipe.cook_time" type="number" required>
      </div>

      <div class="form-group">
        <label>Описание:</label>
        <textarea v-model="recipe.description" required></textarea>
      </div>

      <div class="form-group">
        <label>Изображение блюда:</label>
        <input type="file" @change="handleImageUpload" accept="image/*">
      </div>

      <div class="ingredients-section">
        <h3>Ингредиенты</h3>
        <div v-for="(ingredient, index) in recipe.ingredients" :key="index" class="ingredient-item">
          <input v-model="ingredient.name" placeholder="Название" required>
          <input v-model.number="ingredient.weight" type="number" placeholder="Количество" required>
          <select v-model="ingredient.unit" required>
            <option v-for="unit in units" :value="unit" :key="unit">{{ formatUnit(unit) }}</option>
          </select>
          <select v-model="ingredient.category" required>
            <option v-for="category in categories" :value="category" :key="category">
              {{ formatCategory(category) }}
            </option>
          </select>
          <button type="button" @click="removeIngredient(index)">×</button>
        </div>
        <button type="button" @click="addIngredient">+ Добавить ингредиент</button>
      </div>

      <div class="steps-section">
        <h3>Шаги приготовления</h3>
        <div v-for="(step, index) in recipe.steps" :key="index" class="step-item">
          <textarea v-model="step.description" :placeholder="'Шаг ' + (index + 1)" required></textarea>
          <button type="button" @click="removeStep(index)">×</button>
        </div>
        <button type="button" @click="addStep">+ Добавить шаг</button>
      </div>

      <button type="submit" class="submit-btn">Отправить на модерацию</button>
    </form>
  </div>
</template>

<script>
import apiClient from '@/api/api';
import api from "@/api/api";

export default {
  beforeRouteEnter(to, from, next) {
    api.getCurrentUser()
      .then(() => next())
      .catch(() => next('/login'));
  },
  data() {
    return {
      recipe: {
        title: '',
        description: '',
        cook_time: 0,
        image: null,
        ingredients: [],
        steps: []
      },
      units: ['GRAMS', 'MILLILITERS', 'PIECES', 'TEASPOONS', 'TABLESPOONS', 'CUPS'],
      categories: [
        'VEGETABLE', 'FRUIT', 'BERRY', 'MEAT', 'DAIRY', 'CHEESE',
        'FISH', 'SEAFOOD', 'GRAIN', 'FLOUR', 'CEREAL', 'PASTA',
        'BREAD', 'LEGUME', 'NUT', 'SEED', 'MUSHROOM', 'EGG',
        'OIL', 'FAT', 'SPICE', 'HERB', 'CONDIMENT', 'SAUCE',
        'BEVERAGE', 'ALCOHOL', 'SWEETENER', 'CONFECTIONERY',
        'CHOCOLATE', 'FERMENTED', 'CANNED', 'PREPARED', 'OTHER'
      ]
    };
  },
  methods: {
    handleImageUpload(event) {
      this.recipe.image = event.target.files[0];
    },
    addIngredient() {
      this.recipe.ingredients.push({
        name: '',
        weight: 0,
        unit: 'GRAMS',
        category: this.categories[0]
      });
    },
    removeIngredient(index) {
      this.recipe.ingredients.splice(index, 1);
    },
    addStep() {
      this.recipe.steps.push({
        description: '',
        stepNumber: this.recipe.steps.length + 1
      });
    },
    removeStep(index) {
      this.recipe.steps.splice(index, 1);
      this.recipe.steps.forEach((step, i) => {
        step.stepNumber = i + 1;
      });
    },
    formatUnit(unit) {
      const unitsMap = {
        'GRAMS': 'г',
        'MILLILITERS': 'мл',
        'PIECES': 'шт',
        'TEASPOONS': 'ч.л.',
        'TABLESPOONS': 'ст.л.',
        'CUPS': 'стакан'
      };
      return unitsMap[unit] || unit;
    },
    formatCategory(category) {
      const categoriesMap = {
        'VEGETABLE': 'Овощи',
        'FRUIT': 'Фрукты',
        'BERRY': 'Ягоды',
        'MEAT': 'Мясо',
        'DAIRY': 'Молочные продукты',
        'CHEESE': 'Сыры',
        'FISH': 'Рыба',
        'SEAFOOD': 'Морепродукты',
        'GRAIN': 'Зерновые',
        'FLOUR': 'Мучные изделия',
        'CEREAL': 'Крупы',
        'PASTA': 'Паста',
        'BREAD': 'Хлеб',
        'LEGUME': 'Бобовые',
        'NUT': 'Орехи',
        'SEED': 'Семена',
        'MUSHROOM': 'Грибы',
        'EGG': 'Яйца',
        'OIL': 'Масла',
        'FAT': 'Жиры',
        'SPICE': 'Специи',
        'HERB': 'Травы',
        'CONDIMENT': 'Приправы',
        'SAUCE': 'Соусы',
        'BEVERAGE': 'Напитки',
        'ALCOHOL': 'Алкоголь',
        'SWEETENER': 'Подсластители',
        'CONFECTIONERY': 'Кондитерские изделия',
        'CHOCOLATE': 'Шоколад',
        'FERMENTED': 'Ферментированные продукты',
        'CANNED': 'Консервы',
        'PREPARED': 'Готовые продукты',
        'OTHER': 'Другое'
      };
      return categoriesMap[category] || category;
    },
    async submitRecipe() {
      try {
        const formData = new FormData();

        formData.append('title', this.recipe.title);
        formData.append('description', this.recipe.description);
        formData.append('cook_time', this.recipe.cook_time.toString());

        if (this.recipe.image) {
          formData.append('image', this.recipe.image);
        }

        this.recipe.ingredients.forEach((ingredient, index) => {
          formData.append(`ingredients[${index}].name`, ingredient.name);
          formData.append(`ingredients[${index}].weight`, ingredient.weight.toString());
          formData.append(`ingredients[${index}].unit`, ingredient.unit);
          formData.append(`ingredients[${index}].category`, ingredient.category);
        });

        this.recipe.steps.forEach((step, index) => {
          formData.append(`steps[${index}].description`, step.description);
          formData.append(`steps[${index}].stepNumber`, (index + 1).toString());
        });

        await api.addRecipe(formData);

        this.$router.push('/');
        alert('Рецепт отправлен на модерацию!');
      } catch (error) {
        console.error('Ошибка при добавлении рецепта:', error);
        alert('Произошла ошибка: ' + error.message);
      }
    }
  },
  created() {
    this.addIngredient();
    this.addStep();
  }
};
</script>

<style scoped>
.add-recipe-form {
  max-width: 800px;
  margin: 2rem auto;
  padding: 2rem;
  background: #f8f9fa;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.form-group {
  margin-bottom: 1.5rem;
}

.form-group label {
  display: block;
  margin-bottom: 0.5rem;
  color: #666;
  font-weight: 500;
}

.form-group input,
.form-group textarea,
.form-group select {
  width: 100%;
  padding: 0.75rem;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 1rem;
}

.ingredient-item,
.step-item {
  display: flex;
  gap: 1rem;
  margin-bottom: 1rem;
  align-items: center;
}

.ingredient-item > *,
.step-item > * {
  flex: 1;
}

button {
  padding: 0.75rem 1.5rem;
  background-color: #42b983;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 1rem;
  transition: background-color 0.3s;
}

button:hover {
  background-color: #3aa876;
}

.submit-btn {
  background-color: #218838;
  margin-top: 2rem;
  width: 100%;
}

</style>

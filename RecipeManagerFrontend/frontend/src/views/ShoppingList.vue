<template>
  <div class="shopping-list">
    <h2 class="title">Список покупок</h2>
    <div class="controls">
      <button @click="clearList" class="clear-btn">Очистить список</button>
    </div>

    <ul v-if="items.length > 0">
      <li v-for="item in items" :key="item.id" class="shopping-item">
        <input type="checkbox" v-model="item.purchased">
        <span class="list" :class="{ 'completed': item.purchased }">
        {{ item.name }} ({{ formatCategory(item.category) }}) - {{ item.weight }} {{ formatUnit(item.unit) }}
        </span>
        <button @click="removeItem(item.id)" class="remove-btn">
          <i class="fas fa-trash"></i>
        </button>
      </li>
    </ul>
    <p class="list_empty" v-else>Ваш список покупок пуст</p>
  </div>
</template>

<script>
import apiClient from '@/api/api';

export default {
  data() {
    return {
      items: [],
      selectedItems: [],
    };
  },

      async created() {
        await this.loadShoppingList();
        try {
          const response = await apiClient.getCurrentUser();
          if (!response.data) {
            this.$router.push('/login');
          } else {
            await this.loadShoppingList();
          }
        } catch (error) {
          this.$router.push('/login');
        }
      },
      methods: {
        async loadShoppingList() {
          try {
            const userId = localStorage.getItem('userId') || 1;
            const response = await apiClient.getShoppingList(userId);
            this.items = response.data;
          } catch (error) {
            console.error("Ошибка загрузки:", error);
          }
        },
        async removeItem(id) {
          try {
            await apiClient.removeItem(id);
            this.items = this.items.filter(item => item.id !== id);
          } catch (error) {
            console.error("Ошибка удаления:", error);
          }
        },
        async removeSelected() {
          try {
            await Promise.all(
              this.selectedItems.map(id => apiClient.removeItem(id))
            );
            this.items = this.items.filter(item => !this.selectedItems.includes(item.id));
            this.selectedItems = [];
          } catch (error) {
            console.error("Ошибка удаления:", error);
          }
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
        async clearList() {
          await apiClient.clearShoppingList();
          this.items = [];
        }
      }
    }

</script>

<style scoped>
.title{
  color: #666666;
}

.shopping-list {
  max-width: 600px;
  margin: 0 auto;
  padding: 20px;
}

.clear-btn {
  background: #ff6b6b;
  color: white;
  border: none;
  padding: 8px 16px;
  border-radius: 4px;
  margin-bottom: 20px;
  cursor: pointer;
}

.shopping-item {
  display: flex;
  align-items: center;
  padding: 8px 0;
  border-bottom: 1px solid #eee;
}

.completed {
  text-decoration: line-through;
}

.list{
  color: #666666;
}

.remove-btn {
  margin-left: auto;
  background: none;
  border: none;
  color: #ff6b6b;
  cursor: pointer;
}

.list_empty{
  color: #666666;
}
</style>

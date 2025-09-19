<template>
  <div class="profile-page">
    <h2>Профиль пользователя</h2>

    <div class="profile-info">
      <div class="profile-header">
        <h3>{{ profile.name }}</h3>
        <span class="username">{{ "@" + (profile.username) }}</span>
      </div>

      <div class="stats">
        <div class="stat-card">
          <h4>Рецептов создано</h4>
          <span class="count">{{ profile.recipe_count }}</span>
        </div>

        <div class="stat-card">
          <h4>Средний рейтинг</h4>
          <span class="rating">
            {{ profile.avg_rating ? profile.avg_rating.toFixed(1) : 'Нет оценок' }}
            <span v-if="profile.avg_rating">★</span>
          </span>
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
      profile: {
        username: '',
        name: '',
        recipeCount: 0,
        avgRating: null
      }
    };
  },
  async created() {
    const response = await api.getProfile();
    this.profile = response.data;
  }
};
</script>

<style scoped>
.profile-page {
  max-width: 600px;
  margin: 0 auto;
  padding: 2rem;
}

.profile-header {
  margin-bottom: 2rem;
  text-align: center;
}

.stats {
  display: flex;
  gap: 1rem;
  justify-content: center;
}

.stat-card {
  border: 1px solid #ddd;
  border-radius: 8px;
  padding: 1rem;
  text-align: center;
  min-width: 120px;
}

.count, .rating {
  font-size: 1.5rem;
  font-weight: bold;
  color: #42b983;
}
.username{
  font-size: 30px;
}
</style>

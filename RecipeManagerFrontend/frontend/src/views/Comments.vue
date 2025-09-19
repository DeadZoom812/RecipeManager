<template>
  <div class="comments-section">
    <h3>Отзывы и комментарии</h3>

    <div v-if="isAuthenticated" class="add-comment">
      <textarea v-model="newComment" placeholder="Оставьте ваш отзыв"></textarea>
      <div class="rating-selector">
        <span>Оценка:</span>
        <select v-model="rating">
          <option value="5">5 ★</option>
          <option value="4">4 ★</option>
          <option value="3">3 ★</option>
          <option value="2">2 ★</option>
          <option value="1">1 ★</option>
        </select>
      </div>
      <button class="send" @click="submitComment">Отправить</button>
    </div>
    <div v-else class="login-prompt">
      <router-link to="/login">Войдите</router-link>, чтобы оставить комментарий
    </div>

    <div class="comments-list">
      <div v-for="comment in comments" :key="comment.id" class="comment">
        <div class="comment-header">
          <span class="author">{{ comment.authorUsername}}</span>
          <span class="rating">{{ comment.rating }} ★</span>
          <span class="date">{{ formatDate(comment.date) }}</span>
          <button
            v-if="canDeleteComment(comment)"
            @click="deleteComment(comment.id)"
            class="delete-comment-btn"
          >
            ×
          </button>
        </div>
        <div class="comment-text">{{ comment.comment }}</div>
      </div>
    </div>
  </div>
</template>

<script>
import api from '@/api/api';

export default {
  props: {
    recipeId: {
      type: Number,
      required: true
    },
    isAuthenticated: Boolean,
    currentUser: Object
  },
  data() {
    return {
      comments: [],
      newComment: '',
      rating: 5
    };
  },
  watch: {
    recipeId: {
      immediate: true,
      handler(newVal) {
        if (newVal) {
          this.loadComments();
        }
      }
    }
  },
  async created() {
    await this.loadComments();
  },
  methods: {
    async loadComments() {
      try {
        const response = await api.getRecipeComments(this.recipeId);
        this.comments = response.data;
      } catch (error) {
        console.error('Error loading comments:', error);
      }
    },
    async submitComment() {
      if (!this.newComment.trim()) return;

      try {
        await api.addComment({
          recipeId: this.recipeId,
          comment: this.newComment,
          rating: this.rating
        });

        this.newComment = '';
        await this.loadComments();
      } catch (error) {
        console.error('Ошибка при добавлении комментария:', error);
      }
    },
    formatDate(dateString) {
      if (!dateString) return '';
      const date = new Date(dateString);
      return isNaN(date.getTime()) ? '' : date.toLocaleDateString('ru-RU', {
        year: 'numeric',
        month: 'long',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
      });
    },
    canDeleteComment(comment) {
      console.log('Current user:', this.currentUser);
      console.log('Comment author:', comment.authorUsername);
      if (!this.isAuthenticated) return false;

      if (this.currentUser?.role === 'ADMIN') return true;

      const currentUsername = this.currentUser.username?.toLowerCase().trim();
      const commentAuthor = comment.authorUsername?.toLowerCase().trim();

      const canDelete = currentUsername === commentAuthor;
      console.log('Can delete:', canDelete);

      return canDelete;
    },
    async deleteComment(commentId) {
      if (confirm('Вы уверены, что хотите удалить этот комментарий?')) {
        try {
          await api.deleteComment(commentId);
          await this.loadComments();
        } catch (error) {
          console.error('Ошибка при удалении комментария:', error);
          alert('Не удалось удалить комментарий');
        }
      }
    }
  }
};
</script>

<style scoped>
.comments-section {
  margin-top: 2rem;
  border-top: 1px solid #eee;
  padding-top: 1rem;
}

.add-comment {
  margin-bottom: 2rem;
}

.add-comment textarea {
  width: 100%;
  min-height: 100px;
  padding: 0.5rem;
  margin-bottom: 0.5rem;
}

.rating-selector {
  margin-bottom: 0.5rem;
}

.comment {
  border-bottom: 1px solid #eee;
  padding: 1rem 0;
}

.comment-header {
  display: flex;
  gap: 1rem;
  margin-bottom: 0.5rem;
  font-size: 0.9rem;
  color: #666;
}

.comment-header .author {
  font-weight: bold;
}

.comment-header .rating {
  color: #ffc107;
}
.send{
  background: #42b983;
  color: white;
  border: none;
  padding: 5px 10px;
  border-radius: 4px;
  cursor: pointer;
  font-size: 0.9rem;
}

.delete-comment-btn {
  background: none;
  border: none;
  color: #ff6b6b;
  cursor: pointer;
  margin-left: auto;
  font-size: 1.2rem;
  padding: 0 5px;
}

.delete-comment-btn:hover {
  color: #ff0000;
}
</style>

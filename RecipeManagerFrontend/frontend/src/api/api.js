import axios from "axios";

const apiClient = axios.create({
  baseURL: 'http://localhost:8080/api',
  withCredentials: true,
  headers: {
    'Content-Type': 'application/json'
  }
});

apiClient.postForm = function(url, data, config) {
  return this.post(url, data, {
    ...config,
    headers: {
      ...config?.headers,
      'Content-Type': 'multipart/form-data'
    }
  });
};

apiClient.interceptors.request.use(
  (config) => {
    if (config.url.includes('/auth/login') || config.url.includes('/auth/register')) {
      return config;
    }
    const token = localStorage.getItem('token');
    console.log('Токен из localStorage:', token);

    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    else {
      console.warn('Токен не найден в localStorage');
    }

    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

const api = {
  client: apiClient,
  homepage(){
    return apiClient.get('/home');
  },
  getRecipes(){
    return apiClient.get('/recipes')
  },
  getRecipeDetail(id) {
    return apiClient.get(`/recipes/${id}`);
  },
  searchRecipes(searchDTO) {
    return apiClient.post('/search', JSON.stringify(searchDTO), {
      headers: {
        'Content-Type': 'application/json'
      }
    });
  },
  login(credentials){
    return apiClient.post('/auth/login', {
      username: credentials.username,
      password: credentials.password
    }, {
      headers: {
        'Content-Type': 'application/json'
      }
    });
  },
  logout() {
    return apiClient.post('/auth/logout')
      .then(() => {
        localStorage.removeItem('token')
      });
  },
  register(userData) {
    return apiClient.post('/auth/register', userData, {
      headers: {
        'Content-Type': 'application/json'
      }
    });
  },
  getCurrentUser() {
    return apiClient.get('/auth/current-user');
  },
  addToShoppingList(item) {
    return apiClient.post('/shopping-list', item);
  },
  getShoppingList() {
    return apiClient.get('/shopping-list');
  },
  clearShoppingList() {
    return apiClient.delete('/shopping-list');
  },
  removeItem(id) {
    return apiClient.delete(`/shopping-list/${id}`);
  },
  addRecipe(formData) {
    return apiClient.postForm('/recipes', formData, {
      headers: {
        'Authorization': `Bearer ${localStorage.getItem('token')}`
      }
    });
  },
  getPendingRecipes() {
    return apiClient.get('/recipes/pending');
  },

  approveRecipe(id) {
    return apiClient.put(`/recipes/${id}/approve`);
  },

  rejectRecipe(id) {
    return apiClient.put(`/recipes/${id}/reject`);
  },
  addToFavorites(recipeId) {
    return this.client.post(`/favorites/${recipeId}`, {}, {
      headers: {
        'Authorization': `Bearer ${localStorage.getItem('token')}`
      }
    });
  },

  removeFromFavorites(recipeId) {
    return this.client.delete(`/favorites/${recipeId}`);
  },

  getFavorites() {
    return this.client.get('/favorites');
  },

  checkIsFavorite(recipeId) {
    return this.client.get(`/favorites/${recipeId}/check`);
  },
  addComment(commentData) {
    return this.client.post('/comments', commentData);
  },

  getRecipeComments(recipeId) {
    return this.client.get(`/comments/recipes/${recipeId}`);
  },

  getProfile() {
    return this.client.get('/user/profile');
  },
  deleteRecipe(id) {
    return apiClient.delete(`/recipes/${id}`);
  },
  deleteComment(id) {
    return apiClient.delete(`/comments/${id}`);
  }
};
export default api;


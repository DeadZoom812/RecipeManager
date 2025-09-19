import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: () => import('../views/HomeView.vue'),
    },
    {
      path: '/recipes',
      name: 'recipes',
      component: () => import('../views/RecipesView.vue')
    },
    {
      path: '/recipes/:id',
      name: 'recipe_details',
      component: () => import('../views/RecipeDetails.vue')
    },
    {
      path: '/shopping-list',
      name: 'shopping-list',
      component: () => import('../views/ShoppingList.vue')
    },
    {
      path: '/search',
      name: 'search',
      component: () => import('../views/AboutView.vue'),
    },
    {
      path: '/login',
      name: 'login',
      component: () => import('../views/Login.vue')
    },
    {
      path: '/register',
      name: 'register',
      component: () => import('../views/Register.vue')
    },
    {
      path: '/search',
      name: 'search',
      component:() => import('../views/SearchRecipes.vue')
    },
    {
      path: '/add-recipe',
      name: 'add-recipe',
      component:() => import('../views/AddRecipe.vue'),
      meta: { requiresAuth: true }
    },
    {
      path: '/admin/recipes',
      name: 'admin-recipes',
      component: () => import('../views/ModerRecipes.vue'),
      meta: { requiresAdmin: true }
    },
    {
      path: '/favorites',
      name: 'favorites',
      component: () => import('../views/FavoritesRecipes.vue'),
      meta: { requiresAuth: true }
    },
    {
      path: '/profile',
      name: 'profile',
      component: () => import('../views/Profile.vue'),
      meta: { requiresAuth: true }
    }
  ],
})
export default router

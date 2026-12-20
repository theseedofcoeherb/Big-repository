import { createRouter, createWebHistory } from 'vue-router'
import ArticleList from '../views/ArticleList.vue'
import ArticleDetail from '../views/ArticleDetail.vue'

import ArticleCreate from '../views/ArticleCreate.vue'
import ArticleEdit from '../views/ArticleEdit.vue'

const routes = [
    { path: '/', redirect: '/list' },
    { path: '/list', component: ArticleList },
    { path: '/detail/:id', component: ArticleDetail },
    { path: '/create', component: ArticleCreate },
    { path: '/edit/:id', component: ArticleEdit }
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

export default router
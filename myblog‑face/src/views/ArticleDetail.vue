<template>
  <div v‑if="article">
    <h2>{{ article.title }}</h2>
    <p>{{ article.content }}</p>
    <router‑link to="/list">← 返回列表</router‑link>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue‑router'
import { getArticleById } from '../api/articleApi'

const route = useRoute()
const article = ref(null)

async function loadDetail() {
  const id = route.params.id
  const art = await getArticleById(id)
  article.value = art
}

onMounted(()=>{
  loadDetail()
})
</script>

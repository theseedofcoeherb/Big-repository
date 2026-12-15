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
import { getJson } from '../utils/getJson'

const route = useRoute()
const article = ref(null)

async function loadDetail() {
  const id = route.params.id
  const res = await getJson(`http://localhost:8080/articles/${id}`)
  article.value = res.data
}

onMounted(()=>{
  loadDetail()
})
</script>

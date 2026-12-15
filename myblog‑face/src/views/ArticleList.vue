<template>
  <div>
    <h2>文章列表</h2>
    <input v-model="keyword" placeholder="输入关键词搜索文章" />
    <button @click="loadArticles()">搜索</button>
    <ul>
      <li v-for="art in articleList" :key="art.id">
        <router-link :to="'/detail/' + art.id">
          {{ art.title }}
        </router-link>
      </li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getJson } from '../utils/getJson'

const articleList = ref([])
const keyword = ref("")

async function loadArticles() {
  let url = "http://localhost:8080/articles?page=1&size=10"
  if (keyword.value.trim() !== "") {
    url += `&keyword=${keyword.value}`
  }
  const res = await getJson(url)
  articleList.value = res.data.items
}

onMounted(() => {
  loadArticles()
})
</script>
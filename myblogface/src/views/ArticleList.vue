<template>
  <div>
    <h2>文章列表</h2>
    <div style="margin-bottom:12px;">
    <input
    v-model="keyword"
    placeholder="article?"
    @keyup.enter="loadArticles"
    />
    <button @click="loadArticles">search</button>
    </div>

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
import { getArticleList } from '../api/articleApi'
import { getData } from '../api/http'
const articleList = ref([])
const keyword = ref('')

async function loadArticles() {
  const pageData = await getArticleList(1,10)
  articleList.value = pageData.items
}

onMounted(() => {
  loadArticles()
})
</script>

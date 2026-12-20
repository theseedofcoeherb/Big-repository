<template>
  <div v-if="article">
    <h2>{{ article.title }}</h2>
    <p>{{ article.content }}</p >

    <router-link :to="'/edit/' + article.id">
      <button>编辑本篇文章</button>
    </router-link>
    <br>
    <router-link to="/list">← 返回列表</router-link>
    <br><br>
    <button @click="handleDelete">删除文章</button>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getArticleById, deleteArticle } from '../api/articleApi'

const route = useRoute()
const router = useRouter()
const article = ref(null)

async function loadDetail() {
  const id = route.params.id
  const art = await getArticleById(id)
  article.value = art
}

async function handleDelete() {
  const ok = confirm("确定要删除这篇文章吗？此操作不可恢复！")
  if (!ok) return
  try {
    await deleteArticle(article.value.id)
    alert("删除成功")
    router.push("/list")
  } catch (e) {
    alert("删除失败：" + e.message)
  }
}

onMounted(() => {
  loadDetail()
})
</script>
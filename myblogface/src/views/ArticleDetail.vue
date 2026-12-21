<template>
  <div v-if="article">
    <h2>{{ article.title }}</h2>
    <p>{{ article.content }}</p>

    <div>
      <button @click="handleSummarize" :disabled="aiLoading">摘要</button>
    </div>

    <!-- AI模块UI状态 -->
    <div v-if="aiLoading">思考中，请稍候……</div>
    <div v-if="aiErrMsg" style="color:red">{{ aiErrMsg }}</div>

    <!-- AI输出，标注这是建议 -->
    <div v-if="aiSummary" style="border:1px solid #ccc;padding:8px;margin‑top:10px">
      <h4>AI摘要</h4>
      <p>{{ aiSummary }}</p>
    </div>

    <router‑link :to="'/edit/' + article.id">
      <button>编辑本篇文章</button>
    </router‑link>
    <br>
    <router‑link to="/list">返回列表</router‑link>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { getArticleById, getArticleSummary } from '../api/articleApi'

const route = useRoute()
const article = ref(null)

// AI相关状态
const aiLoading = ref(false)
const aiErrMsg = ref("")
const aiSummary = ref("")

async function loadDetail() {
  const id = route.params.id
  const art = await getArticleById(id)
  article.value = art
}

// 点击按钮，调用AI摘要
async function handleSummarize(){
  aiLoading.value = true
  aiErrMsg.value = ""
  aiSummary.value = ""
  try{
    const res = await getArticleSummary(article.value.id)
    aiSummary.value = res.summary
  }catch(err){
    aiErrMsg.value = "生成摘要失败："+err.message
  }finally {
    aiLoading.value = false
  }
}

onMounted(()=>{
  loadDetail()
})
</script>

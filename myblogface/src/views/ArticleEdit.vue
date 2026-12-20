<template>
  <div>
    <h2>编辑文章</h2>

    <div v-if="loading">加载中...</div>
    <div v-if="successMsg" style="color:green">{{ successMsg }}</div>
    <div v-if="errMsg" style="color:red">{{ errMsg }}</div>

    <form v-if="!loading && article" @submit.prevent="handleSubmit">
      <div>
        <label>标题</label>
        <input v-model="form.title" type="text"/>
      </div>
      <div style="margin-top:8px">
        <label>内容</label>
        <textarea v-model="form.content" rows="6"></textarea>
      </div>
      <button style="margin-top:10px" type="submit">保存修改</button>
    </form>
  </div>
</template>

<script setup>
import { ref,onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getArticleById, updateArticle } from '../api/articleApi'

const route = useRoute()
const router = useRouter()

const article = ref(null)
const form = ref({title:"", content:""})

// UX状态
const loading = ref(false)
const successMsg = ref("")
const errMsg = ref("")

// 页面挂载，先加载原有文章数据回填表单
async function loadData(){
  loading.value = true
  successMsg.value = ""
  errMsg.value = ""
  try{
    const id = route.params.id
    article.value = await getArticleById(id)
    // 回填表单
    form.value.title = article.value.title
    form.value.content = article.value.content
  }catch(err){
    errMsg.value = "加载文章失败："+err.message
  }finally {
    loading.value = false
  }
}

// 提交更新
async function handleSubmit(){
  loading.value = true
  successMsg.value = ""
  errMsg.value = ""
  try{
    const id = route.params.id
    await updateArticle(id, form.value)
    successMsg.value = "修改保存成功"
    // 修改完成跳转到详情页
    router.push(`/detail/${id}`)
  }catch(err){
    errMsg.value = "更新失败："+err.message
  }finally {
    loading.value = false
  }
}

onMounted(()=>{
  loadData()
})
</script>

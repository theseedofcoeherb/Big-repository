<template>
  <div>
    <h2>撰写新文章</h2>

    <!-- 加载状态 -->
    <div v-if="loading">请求提交中，请稍候...</div>

    <!-- 成功提示 -->
    <div v-if="successMsg" style="color:green">{{ successMsg }}</div>

    <!-- 错误提示 -->
    <div v-if="errMsg" style="color:red">{{ errMsg }}</div>

    <!-- 表单 -->
    <form v-if="!loading" @submit.prevent="handleSubmit">
      <div>
        <label>标题</label>
        <input v-model="form.title" type="text" placeholder="请输入标题"/>
      </div>
      <div style="margin-top:8px">
        <label>内容</label>
        <textarea v-model="form.content" rows="6"></textarea>
      </div>
      <button style="margin-top:10px" type="submit">提交创建</button>
    </form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { createArticle } from '../api/articleApi'

const router = useRouter()

// 表单数据
const form = ref({
  title:"",
  content:""
})

// UX状态变量
const loading = ref(false)
const successMsg = ref("")
const errMsg = ref("")

async function handleSubmit(){
  // 重置提示
  successMsg.value = ""
  errMsg.value = ""
  loading.value = true

  try{
    // 调用后端创建接口
    const newArt = await createArticle(form.value)
    successMsg.value = "文章创建成功！"
    // 创建成功，跳转到详情页
    router.push(`/detail/${newArt.id}`)
  }catch(err){
    // 捕获异常，展示后端返回错误信息
    errMsg.value = "oho"+ err.message
  }finally{
    // 无论成功失败，关闭loading
    loading.value = false
  }
}
</script>

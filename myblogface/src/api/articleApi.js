import { getData, http } from './http'

export function getArticleList(page =1, size=10){
    return getData('/articles', { params:{page,size} })
}

// 根据id获取单篇文章
export function getArticleById(id){
    return getData(`/articles/${id}`)
}

export async function createArticle(payload){
    const {data:body} = await http.post('/articles', payload)
    if(body.code !==0){
        throw new Error(body.message || "创建文章失败")
    }
    return body.data
}

export async function updateArticle(id, payload){
    const {data:body} = await http.put(`/articles/${id}`, payload)
    if(body.code !==0){
        throw new Error(body.message || "更新文章失败")
    }
    return body.data
}
export async function deleteArticle(id){
    const {data:body} = await http.delete(`/articles/${id}`)
    if(body.code!==0) throw new Error(body.message||"删除失败")
    return body
}

export async function getArticleSummary(articleId){
    const {data:body} = await http.post('/ai/articles/summarize', { articleId })
    if(body.code !== 0){
        throw new Error(body.message || "生成摘要失败")
    }
    return body.data // {summary:"xxx"}
}
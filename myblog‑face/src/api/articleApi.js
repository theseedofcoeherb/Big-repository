import { getData, http } from './http'

export function getArticleList(page =1, size=10){
    return getData('/articles', { params:{page,size} })
}

// 根据id获取单篇文章
export function getArticleById(id){
    return getData(`/articles/${id}`)
}
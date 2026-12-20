import axios from 'axios'

export const http = axios.create({
    baseURL: 'http://localhost:8080'
})

export async function getData(url, config) {
    // http.get 发送请求；后端返回 {code,message,data}
    const { data: body } = await http.get(url, config)

    // 判断后端返回code，0代表成功
    if (body.code !== 0) {
        throw new Error(body.message || "请求失败")
    }
    // 直接返回Result里面的data，组件不需要再处理code
    return body.data
}
import axios from 'axios'

export const http = axios.create({
    baseURL: 'http://localhost:8080'
})

/**
 * 封装get请求，自动校验Result契约，剥开外层Result，直接返回业务data
 * @param {string} url 接口路径，不需要写http://localhost:8080
 * @param {object} config axios配置，比如params分页参数
 */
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
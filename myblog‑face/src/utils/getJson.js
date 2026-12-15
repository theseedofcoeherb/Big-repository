export async function getJson(url) {
    const res = await fetch(url)
    const body = await res.json()
    // Result契约：code=0代表成功
    if (body.code !== 0) {
        throw new Error(body.message || "请求失败")
    }
    return body
}
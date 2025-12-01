const {defineConfig} = require('@vue/cli-service')
module.exports = defineConfig({
    transpileDependencies: true
})
module.exports = {
    devServer: {
        port: 10000,
        proxy: {
            '/api': { //设置拦截器 拦截器格式 斜杠+拦截器名字，名字可以自己定
                target: 'http://localhost:9090',
                changeOrigin: true, //设置同源
                pathRewrite: {
                    '/api':'' //选择忽略拦截器里面的单词
                }
            }
        }
    }
}

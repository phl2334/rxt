const { defineConfig } = require('@vue/cli-service')
module.exports = defineConfig({
  transpileDependencies: true ,
   devServer: {  //创建代理服务器了
     proxy: {    //具体的代理服务器配置
        "/api": {   //所有需要向真实服务器发送的请求必须携带前缀api
            target: "http://localhost:8080"  ,  //所有向服务端发送的请求都发往指定的地址
            changeOrigin: true , //解决后端校验 Origin 报403
            pathRewrite:{    //重写路径
               '/api' : '/ssmp'    //所有的/api都需要用指定的字符串代替
                  //eg: 比如发送一个请求 /api/test , 代理服务器将会把此字符串解析为
                   //   /ssmp/test请求，然后发送到服务端 http://localhost:8080
            }
        }
     }
  }

})

<template>
    <div id = "login">
         <span class = "userlogin">用户登录</span>
          <span class = "error">{{ error }}</span>
         <div class = "form">
            <span>登录名</span>
            <input class = "text" placeholder="请输入登录名" v-model = "userName">
            <span>密码</span>
            <input class = "text" placeholder="Password" v-model = "pass">
            <div class = "remenber">
                <input type="checkbox"  v-model = "remenber">&nbsp;&nbsp;
                记住密码
            </div>
            <button @click = "login">登录</button>
         </div>
         <div class = "reg">
            没有账号？<span @click = "router.push('/reg')">立即注册</span>
         </div>
    </div>
</template>

<script setup>
import router from '@/router';
import { onMounted, ref } from 'vue';
import userservice from '@/services/user';
import { useDataStore } from '@/stores/data';

//创建一个对象封装表单中的数据
let userName = ref("")
let pass = ref("")
let remenber = ref(true)

//定义一个变量表明密码是明文还是密文
let type = ref("")

//定义一个错误信息
let error = ref("")

//创建仓库
let store = useDataStore()


//从缓存中获取登录信息
onMounted(() =>{
    let u = window.localStorage.getItem("loginuser")
    
    if(u){
        //反序列化
         u = JSON.parse(u)        
         userName.value = u.userName
         pass.value = u.password
    }
})

let login =  async () =>{
     //检测数据
    // if(user.value.userName.trim() == ""){
    //     error.value = "登录名不能为空"
    //     return 
    // }
    // if(user.value.password.trim() == ""){
    //     error.value = "密码不能为空"
    //     return 
    // }

    //判断密码是什么样子
    if(pass.value.substring(0,1) == "$")
        type.value = "mi"
    else 
        type.value = "ming"
    
    let result = (await userservice.login(userName.value , pass.value,type.value)).data
    console.log("result::" , result);

    if(result.code == 200){
        //登录成功
        if(remenber.value)
              //先将用户存储起来
            window.localStorage.setItem("loginuser", JSON.stringify(result.obj))
        else
            window.localStorage.removeItem("loginuser")

        //把登录信息存储到pinia中一份
        store.loginuser = result.obj

        //跳转到首页
        router.push("/index")
    }else 
       error.value = result.errorMsg
}


</script>

<style lang="scss" scoped>
#login{
    width: 100%;
    height: 770px;
    background-image: url("/public/imgs/loginbg.png");
    background-size: cover;

    display: flex ;
    flex-direction: column;
    justify-content: center;
    align-items: center;

    .userlogin{
        font-size: 20px;
        color: white;
        font-weight: bold;
    }

    .error {
        color:red ;
        font-weight: bold;
    }

    .form {
        width: 240px;
        height: 220px ;
        background-color: white;
        display: flex;
        flex-direction: column;
        align-items: start;
        justify-content: center;
        margin-top: 10px;
        border-radius: 10px;
        padding-left: 20px;

       .text{
            width: 90%;
            height: 25px;
            border-radius: 5px;
        }

        span {
            font-size: 15px;
            font-weight: bold;
            margin-top: 5px;
            margin-bottom: 5px;
        }

        .remenber {
            margin-top: 5px;
            margin-bottom: 5px;
            font-size: 15px;

        }

        button {
            width: 92%;
            height: 25px;
            text-align: center;
            background-color: #5CB85C;
            border-radius: 5px;
            border-width: 0px;
        }
    }

    .reg {
        width: 240px;
        height: 30px;
        border: 1px solid #DFDFDF ;
        margin-top: 10px;
        

        span {
            color: #5B9389 ;
            cursor: pointer;
            font-weight: bolder;
        }
    }
}
</style>
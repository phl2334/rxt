<template>
    <div id = "login">
         <span class = "userlogin">用户注册</span>
           <span class = "error">{{ error }}</span>
         <div class = "form">
            <span>登录名</span>
            <input class = "text" placeholder="请输入登录名" v-model = "user.userName">
            <span>昵称</span>
            <input class = "text" placeholder="请输入昵称" v-model = "user.nickName">
            <span>密码</span>
            <input class = "text" placeholder="Password" v-model = "user.password">
            <span>确认密码</span>
            <input class = "text" type = "password" placeholder="请确认密码" v-model = "user.repass">
            <button @click = "reg">注册</button>
         </div>
         <div class = "reg">
            已有账号？<span @click = "router.push('/login')">立即登录</span>
         </div>
    </div>
</template>

<script setup>
import router from '@/router';
import { ref} from 'vue';
import userservice from '@/services/user';

//创建一个对象封装表单中的数据
let user = ref({
    userName: '' ,
    nickName : '' ,
    password : '' ,
    repass : ''
})

//定义一个错误信息
let error = ref("")

//注册用户
let reg = async () =>{
    //检测数据
    if(user.value.userName.trim() == ""){
        error.value = "登录名不能为空"
        return 
    }
     if(user.value.nickName.trim() == ""){
        error.value = "昵称不能为空"
        return 
    }
     if(user.value.password != user.value.repass){
        error.value = "两次密码不一致"
        return 
    }
    
    let result = (await userservice.add(user.value)).data
    console.log("result::" , result);

    if(result.obj == true)
       router.push("/login")
    else 
       error.value = "注册失败"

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

    .error {
        color :red ;
    }

    .userlogin{
        font-size: 20px;
        color: white;
        font-weight: bold;
    }

    .form {
        width: 240px;
        height: 300px ;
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
            margin-top: 5px;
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
<template>
  <div id = "index">
      <!-- logo图标 -->
      <div class = "logo">
             <div class = "img">
                  <img src="../assets/logo.png" alt="">
                  <div >
                      <span class = "font1">融销通</span>
                      <span class = "font2">农产品融销一体平台</span>
                  </div>
             </div>
             <div class = "reg">
                  <span @click="jump('login')">登录</span>  |  <span @click="jump('reg')">注册</span>
             </div>
      </div>
      <!-- 主菜单 -->
      <div class = "menu">
          <el-menu
            :default-active="activeIndex2"
            class="el-menu-demo"
            mode="horizontal"
            background-color="#668D2F"
            text-color="#fff"
            active-text-color="#fff"
            @select="handleSelect"
          >
            <el-menu-item index="1">首页</el-menu-item>
            <el-menu-item index="2" >商品货源</el-menu-item>
            <el-menu-item index="3">求购需求</el-menu-item>
            <el-menu-item index="4">农业知识</el-menu-item>
            <el-menu-item index="5" >专家指导</el-menu-item>
            <el-menu-item index="6">购物车</el-menu-item>
             <el-sub-menu index="7">
              <template #title>融资申请</template>
              <el-menu-item index="7-1">智能匹配</el-menu-item>
              <el-menu-item index="7-2">融资申请</el-menu-item>
            </el-sub-menu>
            <el-sub-menu index="8" v-show="flag">
              <template #title>设置</template>
              <el-menu-item index="8-1">item one</el-menu-item>
              <el-menu-item index="8-2">item two</el-menu-item>
              <el-menu-item index="8-3">item three</el-menu-item>
            </el-sub-menu>
          </el-menu>
      </div>

      <router-view></router-view>
  </div>
</template>

<script setup>
  import router from '@/router'
  import { onMounted, ref } from 'vue'
  const activeIndex2 = ref('1')

  //定义一个变量控制设置菜单是否显示
  let flag = ref(false)

  // 只有在"路径就是 /index"时才补跳到首页组件；
  // 否则刷新 /index/expert 这类子页面时会被强行弹回首页
  onMounted(() =>{
     if (router.currentRoute.value.path === '/index')
        router.push("/index/indexcmp")
  })

  const handleSelect = (key, keyPath) => {
    console.log(key, keyPath)
    if(key == "1")
      router.push("/index/indexcmp")
    else if (key == "2")
       router.push("/index/ps")
else if (key == "3")
         router.push("/index/needs")
      else if (key == "5")
         router.push("/index/expert")
      else if (key == "6")
        router.push("/index/cart")
  }

  //点击登录或者注册按钮去登录页面或者注册页面
  let jump = (type) =>{
      if(type == "login")
         router.push("/login")
      else 
         router.push("/reg")
  }
</script>

<style lang="scss" scoped>
#index {
   width: 100%;
   height: 100%;
   display: flex;
   flex-direction: column;

   .logo{
      width: 100%;
      height: 60px;
      background-color: #F9F9F9;
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding-left: 50px;
      padding-right: 30px;
      box-sizing: border-box;

      img {
         width: 45px;
         height: 45px;
         margin-right: 8px;
      }

      .img {
         display: flex;

         div {
            display: flex;
            flex-direction: column;
            align-items: start;
         }

         .font1 {
             color : green ;
             font-weight: bold;
             font-size: 18px;
         }
         .font2{
            font-size: 12px;
            color: gray ;
            font-weight: bold;
         }
      }

      .reg {
        color: green ;
        font-weight: bold;
        cursor: pointer;
      }
   }

   .menu {
      background-color: #668D2F;
      display: flex;
      margin-bottom: 5px;

      .el-menu-demo {
         width: 80%;
         display: flex;
         justify-content: space-evenly;
         padding-left: 100px;
      }
   }

}
</style>
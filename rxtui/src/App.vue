<template>
  <router-view/>
</template>

<style lang="scss">
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  /*
    脚手架默认这里是 text-align: center，会让所有列表文字（比如专家问答、商品标题）都居中，
    和设计稿的"左对齐"不一致，所以去掉。需要居中的页面（登录/注册）自己在组件里写 text-align: center。
  */
  text-align: left;
  color: #2c3e50;
}


</style>

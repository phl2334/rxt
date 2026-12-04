<template>
  <el-card shadow="hover" class="product-card" @click="goDetail">
  <div id = "ordercmp">
       <!-- 商品的图片 -->
       <div class = "left">
            <img :src="imgUrl(order.picture)" alt="">
       </div>
       <!-- 商品的描述 -->
       <div class = "right">
            <span><span class = "one">[{{ order.type == "goods"?'供':'需' }}]</span>{{ order.content }}</span>
            <span class = "two">￥{{ order.price }}</span>
            <span class = "three">{{ order.ownName }} | {{ order.createTime }}</span>
       </div>
  </div>
    </el-card>
</template>

<script setup>
   import { useRouter } from "vue-router";
   //定义属性order来接收商品对象
   let props = defineProps(["order"])

   const router = useRouter();

   // 图片地址兼容：imgs/xxx.png → /imgs/xxx.png；外链和绝对路径原样保留
   const imgUrl = (p) => {
      if (!p) return "";
      if (/^https?:\/\//.test(p)) return p;
      return p.startsWith("/") ? p : "/" + p;
   };
   const goDetail = () => {
     router.push(`/index/detail/${props.order.orderId}`);
   };
</script>

<style lang="scss" scoped>
#ordercmp{
    width: 95%;
    height: 150px;
    display: flex;
    align-items: center;

    .left {
      width: 150px;
      height: 100%;
      border-radius: 10px;
      margin-right: 10px;

      img {
         width: 150px;
         height: 100%;
         border-radius: 10px;
      }
    }

    .right{
      width: 70%;
      height: 92%;
      display: flex;
      flex-direction: column;
      justify-content: space-between;
      align-items: start;
      font-size: 18px;
      font-weight: 400;

      .one , .three{
        font-size: 12px;
      }
      .two {
        color : red ;
      }
    }

}
</style>
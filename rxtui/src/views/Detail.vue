<template>
  <div class="detail" v-if="detail">
    <div class="left">
      <el-image :src="imgUrl(detail.picture)" fit="cover" class="main-img" />
    </div>
    <div class="right">
      <h2 class="title">{{ detail.content }}</h2>
      <p class="desc">{{ detail.content }}</p>
      <p class="price">￥{{ Number(detail.price).toFixed(2) }}</p>
      <p class="meta">
        发布人：{{ detail.ownName }}　发布时间：{{ detail.createTime }}
      </p>
      <div class="actions">
        <el-button @click="router.back()">返回列表</el-button>
        <el-button type="danger" @click="addCart">加入购物车</el-button>
      </div>
    </div>
  </div>
  <el-empty v-else description="商品不存在或已下架" />
</template>

<script setup>
import cartservice from '@/services/cart'
import { ref, onMounted } from "vue";
import { useRoute, useRouter } from "vue-router";
import { ElMessage } from "element-plus";
import orderservice from "@/services/order";

const route = useRoute();
const router = useRouter();
const detail = ref(null);

onMounted(async () => {
  const orderId = route.params.orderId;

  const res = await orderservice.getById(orderId);
  detail.value = res.data.obj;
});

// 加入购物车（后续接购物车接口）


const addCart = async () => {
  const u = JSON.parse(localStorage.getItem('loginuser') || '{}')
  if (!u.userName) {
    ElMessage.warning('请先登录后再加入购物车')
    return
  }
  await cartservice.add({
    orderId: detail.value.orderId,
    count: 1,
    ownName: u.userName
  })
  ElMessage.success('已加入购物车')
}


// 图片地址兼容：imgs/xxx.png → /imgs/xxx.png；外链和绝对路径原样保留
const imgUrl = (p) => {
  if (!p) return "";
  if (/^https?:\/\//.test(p)) return p;
  return p.startsWith("/") ? p : "/" + p;
};
</script>

<style lang="scss" scoped>
.detail {
  display: flex;
  gap: 30px;
  padding: 100px;
  background: #fff;
  border-radius: 10px;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
  margin-bottom: 20px;
  margin-top: 20px;
  margin-left: 200px;
  margin-right: 200px;

   .left {
    width: 380px;
    flex: none;

    .main-img {
      width: 100%;
      aspect-ratio: 1 / 1;
      border-radius: 10px;
    }
  }

  .right {
    flex: 1;
    display: flex;
    flex-direction: column;
    gap: 16px;

    .title {
      font-size: 24px;
    }

    .desc {
      color: #666;
      line-height: 1.8;
    }

    .price {
      color: red;
      font-size: 28px;
      font-weight: 700;
    }

    .meta {
      color: #999;
      font-size: 13px;
    }

    .actions {
      margin-top: 20px;
    }
  }
}
</style>

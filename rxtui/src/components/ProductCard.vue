<template>
  <el-card shadow="hover" class="product-card" @click="goDetail">
    <div class="img-wrap">
      <el-image :src="imgUrl(item.picture)" fit="cover" class="card-img" />
    </div>

    <div class="card-body">
      <div class="title">{{ item.content.slice(0, 10) }}</div>
      <div class="desc">{{ item.content }}</div>
      <div class="price">￥{{ Number(item.price).toFixed(2) }}</div>
    </div>
  </el-card>
</template>

<script setup>
import { useRouter } from "vue-router";

const props = defineProps({
  item: { type: Object, required: true }
});

const router = useRouter();

// 图片地址兼容：imgs/xxx.png → /imgs/xxx.png；外链和绝对路径原样保留
const imgUrl = (p) => {
  if (!p) return "";
  if (/^https?:\/\//.test(p)) return p;
  return p.startsWith("/") ? p : "/" + p;
};

const goDetail = () => {
  router.push(`/index/detail/${props.item.orderId}`);
};
</script>

<style lang="scss" scoped>
.product-card {
  cursor: pointer;
}

.img-wrap {
  width: 100%;
  aspect-ratio: 4 / 3;
  border-radius: 6px;
  overflow: hidden;
}

.card-img {
  width: 100%;
  height: 100%;
}

.card-body {
  padding: 10px 4px 0;
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.title {
  font-size: 14px;
  font-weight: 600;
  color: #222;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.desc {
  font-size: 12px;
  color: #777;
  line-height: 1.5;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.price {
  color: #e03a2f;
  font-size: 15px;
  font-weight: 700;
}
</style>

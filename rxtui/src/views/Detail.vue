<template>
  <!-- 求购详情：居中布局 -->
  <div class="need-detail" v-if="detail && detail.type === 'needs'">
    <h2 class="n-title">{{ detail.title }}</h2>

    <div class="n-meta">
      <span>发布时间：{{ formatDate(detail.createTime) }}</span>
      <span>最近修改时间：{{ formatDate(detail.updateTime) }}</span>
      <el-popover trigger="hover" placement="bottom" :width="220">
        <div class="buyer-pop">
          <div>买家姓名：{{ detail.ownName }}</div>
          <div>买家地址：{{ detail.address }}</div>
          <div>更新时间：{{ formatDate(detail.updateTime) }}</div>
        </div>
        <template #reference>
          <span class="buyer-link">
            <el-icon><CircleExclamation /></el-icon>买家信息
          </span>
        </template>
      </el-popover>
    </div>

    <el-image :src="imgUrl(detail.picture)" fit="cover" class="n-img" />
    <p class="n-desc">{{ detail.content }}</p>
  </div>

  <!-- 商品详情：左右两栏 -->
  <div class="detail" v-else-if="detail">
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
import { CircleExclamation } from "@element-plus/icons-vue";
import orderservice from "@/services/order";

const route = useRoute();
const router = useRouter();
const detail = ref(null);

onMounted(async () => {
  const orderId = route.params.orderId;
  const res = await orderservice.getById(orderId);
  detail.value = res.data.obj;
});

// 加入购物车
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

// 日期只取年月日
const formatDate = (t) => (t ? String(t).slice(0, 10) : "");
</script>

<style lang="scss" scoped>
/* 求购详情 */
.need-detail {
  margin: 20px 200px;
  background: #fff;
  border-radius: 10px;
  padding: 40px 60px;
  text-align: center;

  .n-title {
    font-size: 26px;
    margin-bottom: 20px;
  }

  .n-meta {
    display: flex;
    justify-content: center;
    align-items: center;
    gap: 30px;
    color: #999;
    font-size: 13px;
    margin-bottom: 30px;
    position: relative;

    .buyer-link {
      color: red;
      cursor: pointer;
      display: inline-flex;
      align-items: center;
      gap: 4px;
      position: absolute;
      right: 0;

      .el-icon {
        color: red;
        font-weight: 700;
      }
    }
  }

  .n-img {
    width: 320px;
    aspect-ratio: 1 / 1;
    border-radius: 8px;
    margin: 0 auto 24px;
  }

  .n-desc {
    color: #666;
  }

  .buyer-pop div {
    margin: 6px 0;
    font-size: 14px;
  }
}

/* 商品详情 */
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

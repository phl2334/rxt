<template>
  <div class="cart">
    <el-empty v-if="!ownName" description="请先登录后查看购物车" />

    <div v-else>
      <!-- 收货地址 -->
      <div class="addr-card">
        <div class="addr-title">我的收货地址</div>
        <div class="addr-body">
          <div class="addr-info">
            <p>收货人：{{ address.receiver }}</p>
            <p>收货地址：{{ address.address }}</p>
            <p>收货手机号：{{ address.phone }}</p>
          </div>
          <el-button type="success" size="small" @click="changeAddr">更换地址</el-button>
        </div>
      </div>

      <!-- 商品列表 -->
      <div class="cart-table">
        <div class="tr header">
          <el-checkbox v-model="checkAll" @change="onCheckAll" />
          <span class="col-goods">商品</span>
          <span class="col-price">单价</span>
          <span class="col-count">数量</span>
          <span class="col-op">操作</span>
        </div>

        <div class="tr" v-for="row in list" :key="row.shoppingId">
          <el-checkbox v-model="row.checked" />
          <div class="goods">
            <el-image :src="imgUrl(row.picture)" fit="cover" class="thumb" />
            <div class="goods-info">
              <div class="g-title">{{ row.title || row.content }}</div>
              <div class="g-desc">{{ row.content }}</div>
            </div>
          </div>
          <span class="price">￥{{ Number(row.price).toFixed(2) }}</span>
          <el-input-number v-model="row.count" :min="1" :max="99" size="small" @change="onChange(row)" />
          <el-button type="success" size="small" @click="onRemove(row)">删除</el-button>
        </div>

        <el-empty v-if="list.length === 0" description="购物车是空的" :image-size="80" />
      </div>

      <!-- 底部结算栏 -->
      <div class="footer">
        <el-button size="small" @click="clearCheck">取消选择</el-button>
        <div class="footer-right">
          <span class="total">总价：￥{{ checkedTotal }}</span>
          <el-button type="danger" size="small" @click="submitOrder">提交订单</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import cartservice from '@/services/cart'

const list = ref([])
const ownName = ref("")
const checkAll = ref(false)
const address = reactive({ receiver: "", address: "", phone: "" })

onMounted(() => {
  const u = JSON.parse(localStorage.getItem('loginuser') || '{}')
  ownName.value = u.userName || ""
  address.receiver = u.realName || u.nickName || u.userName || "未填写"
  address.address = u.address || "未填写"
  address.phone = u.phone || "未填写"
  if (ownName.value) loadList()
})

const loadList = async () => {
  const res = await cartservice.list(ownName.value)
  list.value = (res.data.obj || []).map((r) => ({ ...r, checked: false }))
}

// 全选 / 取消全选
const onCheckAll = (val) => {
  list.value.forEach((r) => (r.checked = val))
}

// 数量改动 → 调更新接口
const onChange = async (row) => {
  await cartservice.update({ shoppingId: row.shoppingId, count: row.count, ownName: row.ownName })
}

// 删除
const onRemove = async (row) => {
  await ElMessageBox.confirm('确定删除该商品？', '提示', { type: 'warning' })
  await cartservice.remove(row.shoppingId)
  ElMessage.success('已删除')
  loadList()
}

// 取消选择
const clearCheck = () => {
  checkAll.value = false
  list.value.forEach((r) => (r.checked = false))
}

// 只统计勾选商品的总价
const checkedTotal = computed(() =>
  list.value
    .filter((r) => r.checked)
    .reduce((sum, r) => sum + Number(r.price) * r.count, 0)
    .toFixed(2)
)

// 提交订单（后续接下单接口）
const submitOrder = () => {
  const chosen = list.value.filter((r) => r.checked)
  if (!chosen.length) {
    ElMessage.warning('请先勾选要购买的商品')
    return
  }
  ElMessage.success('下单功能后续接入')
}

const changeAddr = () => ElMessage.info('地址修改后续接入')

// 图片地址兼容（和详情页同一套）
const imgUrl = (p) => {
  if (!p) return ""
  if (/^https?:\/\//.test(p)) return p
  return p.startsWith("/") ? p : "/" + p
}
</script>

<style lang="scss" scoped>
.cart {
  padding: 20px 200px;
  background: #f9f9f9;

  .addr-card {
    background: #fff;
    border: 1px dashed #668d2f;
    border-radius: 8px;
    padding: 16px 20px;
    margin-bottom: 16px;

    .addr-title {
      font-size: 16px;
      font-weight: 600;
      margin-bottom: 12px;
    }

    .addr-body {
      display: flex;
      justify-content: space-between;
      align-items: center;

      .addr-info p {
        margin: 4px 0;
        font-size: 14px;
        color: #333;
      }
    }
  }

  // 商品表格
  .cart-table {
    background: #fff;
    border-radius: 8px;
    overflow: hidden;

    .tr {
      display: flex;
      align-items: center;
      padding: 14px 20px;
      border-bottom: 1px solid #eee;
      gap: 12px;

      &.header {
        background: #f5f5f5;
        font-weight: 600;
        color: #333;
      }
    }

    .col-goods { flex: 1; }
    .col-price, .col-count, .col-op { width: 120px; text-align: center; }

    .goods {
      flex: 1;
      display: flex;
      gap: 12px;
      align-items: center;

      .thumb {
        width: 80px;
        height: 80px;
        border-radius: 6px;
        flex: none;
      }

      .goods-info {
        .g-title {
          font-weight: 600;
          margin-bottom: 6px;
        }
        .g-desc {
          color: #888;
          font-size: 13px;
          line-height: 1.5;
        }
      }
    }

    .price {
      width: 120px;
      text-align: center;
      color: red;
      font-weight: 600;
    }
  }

  // 底部栏
  .footer {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-top: 16px;

    .footer-right {
      display: flex;
      align-items: center;
      gap: 16px;

      .total {
        color: red;
        font-weight: 700;
        font-size: 16px;
      }
    }
  }
}
</style>

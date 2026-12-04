<template>
  <div class="searchinput">
    <el-input v-model="key" clearable style="width: 280px;height: 35px;" @keydown.enter="search()" @clear="loadList" />
    <div class="icon" @click="search()"><el-icon color="white"><Search /></el-icon></div>
    <div class="searchtext">
      热门搜索:
      <span @click="search('苹果')">苹果</span>&nbsp;&nbsp;&nbsp;
      <span @click="search('新疆哈密瓜')">新疆哈蜜瓜</span>&nbsp;&nbsp;&nbsp;
      <span @click="search('樱桃')">樱桃</span>&nbsp;&nbsp;&nbsp;
    </div>
  </div>

  <div class="goods-grid">
    <ProductCard v-for="item in goodsList" :key="item.orderId" :item="item" />
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import ProductCard from "@/components/ProductCard.vue";
import orderservice from "@/services/order";
import { Search } from "@element-plus/icons-vue";

const key = ref("");
const goodsList = ref([]);

async function loadList() {
  const res = await orderservice.getAll();
  goodsList.value = (res.data.obj || []).filter(Boolean);
}

let search = async (content) => {

  if (typeof content === "string") key.value = content;

  let ps = (await orderservice.getAllOrders(key.value)).data;

  goodsList.value = (ps.obj || []).filter(Boolean);

  console.log("ps:::", ps.obj);
};

onMounted(loadList);
</script>

<style lang="scss" scoped>
.goods-grid {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 16px;
  margin-left: 200px;
  margin-right: 200px;
}
.searchtext {
  font-size: 15px;
  font-weight: 500;
  margin-top: 5px;
  margin-bottom: 10px;

  span {
    color: #1544bb;
    cursor: pointer;
  }
}
.searchinput {
  display: flex;
  margin-left: 200px;
  .icon {
    width: 35px;
    height: 35px;
    border-radius: 5px;
    background-color: #668d2f;
    line-height: 35px;
    cursor: pointer;
  }
}
</style>

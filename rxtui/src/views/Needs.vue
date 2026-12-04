<template>
  <div class="needs">
    <div class="searchinput">
      <el-input
        v-model="key"
        clearable
        style="width: 280px; height: 35px"
        placeholder=""
        @keydown.enter="search()"
        @clear="loadList"
      />
      <div class="icon" @click="search()">
        <el-icon color="white"><Search /></el-icon>
      </div>
      <div class="searchtext">
        热门搜索:
        <span @click="search('苹果')">苹果</span>&nbsp;&nbsp;&nbsp;
        <span @click="search('新疆哈密瓜')">新疆哈密瓜</span>&nbsp;&nbsp;&nbsp;
        <span @click="search('樱桃')">樱桃</span>&nbsp;&nbsp;&nbsp;
        <span @click="search('西红柿')">西红柿</span>&nbsp;&nbsp;&nbsp;
        <span @click="search('水稻')">水稻</span>&nbsp;&nbsp;&nbsp;
        <span @click="search('玉米')">玉米</span>&nbsp;&nbsp;&nbsp;
        <span @click="search('赣南脐橙')">赣南脐橙</span>
      </div>
    </div>

    <div class="need-list">
      <div
        class="row"
        v-for="item in needList"
        :key="item.orderId"
        @click="goDetail(item.orderId)"
      >
        <div class="col-content">
          <span class="tag">[求购]</span>{{ item.content }}
        </div>
        <div class="col-title">{{ item.title }}</div>
        <div class="col-date">{{ formatDate(item.createTime) }}</div>
      </div>

      <el-empty v-if="needList.length === 0" description="暂无求购信息" :image-size="80" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useRouter } from "vue-router";
import { Search } from "@element-plus/icons-vue";
import orderservice from "@/services/order";

const router = useRouter();
const key = ref("");
const needList = ref([]);

// 只保留求购类型（type === 'needs'）
const filterNeeds = (arr) => (arr || []).filter((o) => o && o.type === "needs");

async function loadList() {
  const res = await orderservice.getAll();
  needList.value = filterNeeds(res.data.obj);
}

let search = async (content) => {
  if (typeof content === "string") key.value = content;
  const ps = (await orderservice.getAllOrders(key.value)).data;
  needList.value = filterNeeds(ps.obj);
};

const goDetail = (id) => router.push(`/index/detail/${id}`);

const formatDate = (t) => (t ? String(t).slice(0, 10) : "");

onMounted(loadList);
</script>

<style lang="scss" scoped>
.needs {
  margin-left: 200px;
  margin-right: 200px;

  .searchinput {
    display: flex;
    align-items: center;
    flex-wrap: wrap;

    .icon {
      width: 35px;
      height: 35px;
      border-radius: 5px;
      background-color: #668d2f;
      line-height: 35px;
      cursor: pointer;
    }
  }

  .searchtext {
    width: 100%;
    font-size: 15px;
    font-weight: 500;
    margin-top: 5px;
    margin-bottom: 10px;

    span {
      color: #1544bb;
      cursor: pointer;
    }
  }

  .need-list {
    background: #fff;
    border-radius: 8px;
    padding: 0 20px;

    .row {
      display: flex;
      align-items: center;
      padding: 16px 0;
      border-bottom: 1px solid #eee;
      cursor: pointer;

      .col-content {
        flex: 1;
        color: #333;

        .tag {
          color: #999;
          margin-right: 4px;
        }
      }

      .col-title {
        width: 200px;
        color: #333;
      }

      .col-date {
        width: 120px;
        text-align: right;
        color: #999;
        font-size: 13px;
      }
    }
  }
}
</style>

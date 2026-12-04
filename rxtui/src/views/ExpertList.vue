<template>
  <div id="expert-list">
    <div class="search-bar">
      <el-input v-model="searchKey" placeholder="搜索专家" clearable class="search-input" @keyup.enter="doSearch">
        <template #append>
          <el-button class="search-btn" :icon="Search" @click="doSearch" />
        </template>
      </el-input>
    </div>

    <div class="expert-list">
      <div class="expert-card" v-for="e in list" :key="e.id">
        <el-avatar :size="72" :src="expertAvatar" />
        <div class="info">
          <div class="name-row">
            <span class="name">专家姓名：{{ e.name }}</span>
            <span class="title">职称：{{ e.title }}</span>
          </div>
          <div class="detail">从事专业：{{ e.specialty }} 联系电话：{{ e.phone }}</div>
          <div class="detail">单位：{{ e.company }}</div>
        </div>
        <div class="actions">
          <el-button link class="link-btn" @click="toQuestion(e)">向我提问</el-button>
          <el-button link class="link-btn" @click="toAppointment(e)">线下预约</el-button>
        </div>
      </div>
      <div v-if="list.length === 0" class="empty-tip">暂无专家数据</div>
    </div>

    <div class="pagination">
      <el-pagination
        v-model:current-page="page"
        v-model:page-size="pageSize"
        :page-sizes="[5, 10, 20]"
        :total="total"
        layout="total, sizes, prev, pager, next, jumper"
        background
        @size-change="loadData"
        @current-change="loadData"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { Search } from '@element-plus/icons-vue'
import router from '@/router'
import expertservice from '@/services/expert'

const searchKey = ref('')
const list = ref([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(5)

// 专家头像（图片放在 public/imgs/expert-avatar.png，页面里用 /imgs/xxx 这种路径访问）
const expertAvatar = '/imgs/expert-avatar.png'

const getData = async (api, warnMsg) => {
  try {
    const res = await api()
    if (res.data.code === 200) {
      return { list: res.data.obj?.list ?? res.data.obj ?? [], total: res.data.obj?.total ?? 0 }
    }
    return { list: [], total: 0 }
  } catch (e) {
    console.warn(warnMsg, e)
    return { list: [], total: 0 }
  }
}

onMounted(loadData)

async function loadData() {
  const params = {
    page: page.value,
    size: pageSize.value,
    keyword: searchKey.value.trim()
  }
  const result = await getData(() => expertservice.getExpertsByPage(params), '获取专家列表失败')
  list.value = result.list
  total.value = result.total || result.list.length
}

function doSearch() {
  page.value = 1
  loadData()
}

function toQuestion(e) {
  router.push({ path: '/index/expert/question', query: { expertId: e.id, expertName: e.name } })
}

function toAppointment(e) {
  router.push({ path: '/index/expert/appointment', query: { expertId: e.id, expertName: e.name } })
}
</script>

<style lang="scss" scoped>
#expert-list {
  padding: 18px 40px 40px;
  box-sizing: border-box;
  background: #f5f7fa;
  min-height: calc(100vh - 60px - 52px);

  .search-bar {
    background: #fff;
    padding: 16px 28px;
    border-radius: 4px;
    border: 1px solid #e6e6e6;
    margin-bottom: 16px;

    .search-input { width: 360px; }
    .search-btn {
      background: #668D2F !important;
      border-color: #668D2F !important;
    }
  }

  .expert-list {
    background: #fff;
    border-radius: 4px;
    border: 1px solid #e6e6e6;
    padding: 0 28px;

    .expert-card {
      display: flex;
      align-items: center;
      gap: 18px;
      padding: 18px 0;
      border-bottom: 1px dashed #eee;
      &:last-child { border-bottom: none; }

      .info {
        flex: 1;
        text-align: left;

        .name-row {
          .name { font-size: 16px; font-weight: 600; color: #222; margin-right: 14px; }
          .title { font-size: 14px; color: #666; }
        }

        .detail {
          font-size: 13px;
          color: #555;
          margin-top: 6px;
        }
      }

      .actions { display: flex; gap: 20px; }

      .link-btn {
        color: #668D2F !important;
        font-size: 14px;
      }
    }
  }

  .pagination {
    background: #fff;
    border-radius: 4px;
    border: 1px solid #e6e6e6;
    margin-top: 16px;
    padding: 18px 28px;
    display: flex;
    justify-content: center;
  }
}

.empty-tip { text-align: center; color: #999; padding: 40px 0; font-size: 14px; }
</style>

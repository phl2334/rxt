<template>
  <div id="expert-guide">
    <div class="container">
      <!-- 左侧：搜索框 + 问答列表 -->
      <div class="qa-area">
        <div class="search-bar">
          <el-input v-model="searchKey" placeholder="搜索问题" clearable class="search-input" @keyup.enter="doSearch">
            <template #append>
              <el-button class="search-btn" :icon="Search" @click="doSearch" />
            </template>
          </el-input>
          <div class="hot-tags">
            <span class="label">热门搜索：</span>
            <span v-for="tag in hotTags" :key="tag" class="tag" @click="quickSearch(tag)">{{ tag }}</span>
          </div>
        </div>

        <div class="qa-list">
          <div v-for="qa in qaList" :key="qa.id" class="qa-item" @click="openDetail(qa)">
            <span class="q-mark">[问]</span>
            <span class="q-text">{{ qa.question }}</span>
            <span class="meta">提问者：{{ qa.asker }}</span>
            <span class="meta">专家：{{ qa.expertName }}</span>
          </div>
          <div v-if="qaList.length === 0" class="empty-tip">暂无相关问题</div>
        </div>
      </div>

      <!-- 右侧：专家列表 -->
      <div class="expert-area">
        <div class="area-header">
          <span class="header-title">在线问答 | 专家预约</span>
          <span class="more" @click="toExpertList">更多专家>></span>
        </div>
        <div class="area-title">专家列表</div>
        <div class="expert-card" v-for="e in experts" :key="e.id">
          <el-avatar :size="56" :src="expertAvatar" />
          <div class="info">
            <div class="info-row"><span class="label">专家姓名：</span><span class="value">{{ e.name }}</span><span class="label">职称：</span><span class="value">{{ e.title }}</span></div>
            <div class="info-row"><span class="label">从事专业：</span><span class="value">{{ e.specialty }}</span><span class="label">电话：</span><span class="value">{{ e.phone }}</span></div>
            <div class="info-row"><span class="label">单位：</span><span class="value">{{ e.company }}</span></div>
            <div class="actions">
              <el-button link class="link-btn" @click="toQuestion(e)">去提问</el-button>
              <el-button link class="link-btn" @click="toAppointment(e)">去预约</el-button>
            </div>
          </div>
        </div>
        <div v-if="experts.length === 0" class="empty-tip">暂无专家数据</div>
      </div>
    </div>

    <!-- 弹窗：问答详情 -->
    <el-dialog v-model="dialogVisible" title="问答详情" width="620px" :close-on-click-modal="false">
      <div class="detail-box">
        <div class="detail-row"><span class="label">问题：</span><span>{{ currentQA?.question }}</span></div>
        <div class="detail-row"><span class="label">回答：</span><span>{{ currentQA?.answer }}</span></div>
      </div>
      <template #footer>
        <el-button @click="dialogVisible = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { Search } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import router from '@/router'
import expertservice from '@/services/expert'

// ========== 数据 ==========

const hotTags = ['苹果果树种植方法', '新疆哈密瓜甜度控制', '玉米苗灌溉']

// 专家头像（图片放在 public/imgs/ 下面，浏览器直接用 /imgs/xxx 访问）
// 目前 4 位专家统一用这一张卡通头像；以后要区分，可以在 tb_expert 加一个 avatar 字段
const expertAvatar = '/imgs/expert-avatar.png'

const searchKey = ref('')
const dialogVisible = ref(false)
const currentQA = ref(null)
const experts = ref([])
const qaList = ref([])

// ========== 通用请求工具 ==========

const getData = async (api, warnMsg) => {
  try {
    const res = await api()
    return res.data.code === 200 ? (res.data.obj ?? []) : []
  } catch (e) {
    console.warn(warnMsg, e)
    return []
  }
}

// ========== 生命周期 ==========

onMounted(async () => {
  experts.value = await getData(() => expertservice.getExperts(), '获取专家列表失败')
  qaList.value = await getData(() => expertservice.getAllQA(), '获取问答列表失败')
})

// ========== 事件方法 ==========

// 搜索问答
const doSearch = async () => {
  qaList.value = await getData(
    () => expertservice.searchQA(searchKey.value.trim() || ''),
    '搜索问答失败'
  )
}

// 热门标签快速搜索
const quickSearch = (tag) => {
  searchKey.value = tag
  doSearch()
}

// 打开问答详情弹窗
const openDetail = async (qa) => {
  const detail = await getData(() => expertservice.getQADetail(qa.id), '获取问答详情失败')
  currentQA.value = detail && detail.id ? detail : qa
  dialogVisible.value = true
}

// 跳转到提问页，带上专家信息
const toQuestion = (e) => {
  router.push({ path: '/index/expert/question', query: { expertId: e.id, expertName: e.name } })
}

// 跳转到预约页，带上专家信息
const toAppointment = (e) => {
  router.push({ path: '/index/expert/appointment', query: { expertId: e.id, expertName: e.name } })
}

// 跳转到专家一览页
const toExpertList = () => {
  router.push('/index/expert/list')
}
</script>

<style lang="scss" scoped>
#expert-guide {
  padding: 18px 40px 40px;
  box-sizing: border-box;
  background: #f5f7fa;
  min-height: calc(100vh - 60px - 52px);

  .container {
    display: flex;
    gap: 20px;
  }

  /* ========== 左侧问答区 ========== */
  .qa-area {
    flex: 1;
    background: #fff;
    border-radius: 4px;
    padding: 20px 28px;
    border: 1px solid #e6e6e6;

    .search-bar {
      display: flex;
      align-items: center;
      gap: 16px;
      margin-bottom: 6px;

      .search-input { width: 360px; }
      .search-btn {
        background: #668D2F !important;
        border-color: #668D2F !important;
      }

      .hot-tags {
        font-size: 13px;
        color: #666;
        display: flex;
        align-items: center;
        gap: 6px;

        .label { color: #888; }
        .tag {
          color: #668D2F;
          cursor: pointer;
          &:hover { text-decoration: underline; }
        }
      }
    }

    .qa-list {
      border-top: 1px solid #eee;
      margin-top: 14px;

      .qa-item {
        display: flex;
        align-items: center;
        gap: 10px;
        padding: 16px 8px;
        border-bottom: 1px dashed #e5e5e5;
        cursor: pointer;
        transition: background 0.15s;

        &:hover { background: #f4f8ec; }
        &:last-child { border-bottom: none; }

        .q-mark {
          background: #668D2F;
          color: #fff;
          font-size: 12px;
          padding: 2px 6px;
          border-radius: 2px;
          font-weight: 500;
          flex-shrink: 0;
        }
        .q-text {
          font-size: 15px;
          color: #222;
          font-weight: 500;
          flex: 1;
        }
        .meta {
          font-size: 13px;
          color: #888;
          margin-left: auto;
        }
      }
    }
  }

  /* ========== 右侧专家区 ========== */
  .expert-area {
    width: 380px;
    flex-shrink: 0;
    background: #fff;
    border-radius: 4px;
    padding: 18px 20px;
    border: 1px solid #e6e6e6;

    .area-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding-bottom: 10px;
      margin-bottom: 10px;
      border-bottom: 1px solid #eee;

      .header-title {
        font-size: 16px;
        font-weight: 600;
        color: #668D2F;
      }
      .more {
        font-size: 12px;
        color: #668D2F;
        cursor: pointer;
        &:hover { text-decoration: underline; }
      }
    }

    .area-title {
      font-size: 15px;
      font-weight: 600;
      color: #222;
      border-bottom: 2px solid #668D2F;
      padding-bottom: 8px;
      margin-bottom: 12px;
    }

    .expert-card {
      display: flex;
      gap: 12px;
      padding: 14px 0;
      border-bottom: 1px dashed #eee;
      &:last-child { border-bottom: none; }

      .info {
        flex: 1;
        text-align: left;

        .info-row {
          font-size: 12px;
          line-height: 1.8;
          color: #333;

          .label { color: #666; }
          .value { color: #333; }
        }

        .actions {
          margin-top: 4px;
          text-align: right;
        }

        .link-btn {
          color: #668D2F !important;
          font-size: 13px;
          padding: 0 2px;
        }
      }
    }
  }
}

/* 弹窗问答详情 */
.detail-box {
  .detail-row {
    padding: 14px 16px;
    border: 1px dashed #c9c9c9;
    border-radius: 6px;
    margin-bottom: 14px;
    text-align: left;
    .label { font-weight: 600; color: #444; margin-right: 4px; }
  }
}

.empty-tip { text-align: center; color: #999; padding: 20px 0; font-size: 14px; }
</style>
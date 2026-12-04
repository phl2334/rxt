<template>
  <div id="expert-question">
    <div class="page-title">选择一个专家，点击去提问：</div>
    <div class="form-wrap">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入问题标题" />
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <el-input v-model="form.content" type="textarea" :rows="5" placeholder="请输入您的问题内容" />
        </el-form-item>
        <el-form-item label="农作物名称" prop="cropName">
          <el-input v-model="form.cropName" placeholder="请输入农作物名称" />
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入手机号" />
        </el-form-item>
        <el-form-item>
          <el-button type="success" class="submit-btn" @click="onSubmit">去提问</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import expertservice from '@/services/expert'

const route = useRoute()
const router = useRouter()
const formRef = ref(null)

// 表单数据
const form = reactive({
  title: '',
  content: '',
  cropName: '',
  phone: ''
})

// 校验规则
const rules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  content: [{ required: true, message: '请输入内容', trigger: 'blur' }],
  cropName: [{ required: true, message: '请输入农作物名称', trigger: 'blur' }],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ]
}

// 提交提问
const onSubmit = async () => {
  formRef.value.validate(async (valid) => {
    if (!valid) return
    try {
      // 从 localStorage 里取当前登录人（Login.vue 登录成功时存过 loginuser 这个 key）
      // 没登录就记成“游客”，后端那边也有同样的兜底
      const loginUser = JSON.parse(window.localStorage.getItem('loginuser') || 'null')
      const res = await expertservice.askQuestion({
        expertId: route.query.expertId,
        questioner: loginUser?.userName || '游客',
        ...form
      })
      if (res.data.code === 200) {
        ElMessage.success('提问成功！请等待专家回复')
        router.push('/index/expert')
      } else {
        ElMessage.error(res.data.errorMsg || '提问失败')
      }
    } catch {
      ElMessage.error('提交失败')
    }
  })
}
</script>

<style lang="scss" scoped>
#expert-question {
  padding: 24px 40px 40px;
  box-sizing: border-box;
  background: #f5f7fa;
  min-height: calc(100vh - 60px - 52px);

  .page-title {
    font-size: 16px;
    color: #333;
    margin-bottom: 16px;
    font-weight: 500;
  }

  .form-wrap {
    background: #fff;
    padding: 30px 50px;
    border-radius: 4px;
    border: 1px solid #e6e6e6;

    .submit-btn {
      background: #668D2F;
      border-color: #668D2F;
      margin-left: auto;
      display: block;
    }
  }
}
</style>
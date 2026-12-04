<template>
  <div id="expert-appointment">
    <div class="page-title">点击线下预约：</div>
    <div class="form-wrap">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="110px">
        <el-form-item label="地址" prop="address">
          <el-input v-model="form.address" placeholder="请输入地址" />
        </el-form-item>
        <el-form-item label="种植作物" prop="crop">
          <el-input v-model="form.crop" placeholder="请输入种植的作物" />
        </el-form-item>
        <el-form-item label="作物详细信息" prop="cropDetail">
          <el-input v-model="form.cropDetail" type="textarea" :rows="3" placeholder="请输入作物详细信息" />
        </el-form-item>
        <el-form-item label="作物条件" prop="cropCondition">
          <el-input v-model="form.cropCondition" placeholder="请输入作物生长状况" />
        </el-form-item>
        <el-form-item label="土壤条件" prop="soilCondition">
          <el-input v-model="form.soilCondition" placeholder="请输入土壤状况" />
        </el-form-item>
        <el-form-item label="面积" prop="area">
          <el-input v-model="form.area" placeholder="请输入面积" />
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入电话" />
        </el-form-item>
        <el-form-item label="咨询者" prop="consultant">
          <el-input v-model="form.consultant" placeholder="请输入咨询者姓名" />
        </el-form-item>
        <el-form-item>
          <el-button type="success" class="submit-btn" @click="onSubmit">去预约</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import expertservice from '@/services/expert'

const route = useRoute()
const router = useRouter()
const formRef = ref(null)

// 表单数据
const form = reactive({
  address: '',
  crop: '',
  cropDetail: '',
  cropCondition: '',
  soilCondition: '',
  area: '',
  phone: '',
  consultant: ''
})

// 校验规则（全部必填）
const rules = {
  address: [{ required: true, message: '请输入地址', trigger: 'blur' }],
  crop: [{ required: true, message: '请输入种植作物', trigger: 'blur' }],
  cropDetail: [{ required: true, message: '请输入作物详细信息', trigger: 'blur' }],
  cropCondition: [{ required: true, message: '请输入作物条件', trigger: 'blur' }],
  soilCondition: [{ required: true, message: '请输入土壤条件', trigger: 'blur' }],
  area: [{ required: true, message: '请输入面积', trigger: 'blur' }],
  phone: [
    { required: true, message: '请输入电话', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ],
  consultant: [{ required: true, message: '请输入咨询者姓名', trigger: 'blur' }]
}

// 提交预约
const onSubmit = async () => {
  formRef.value.validate(async (valid) => {
    if (!valid) return
    try {
      const res = await expertservice.appointment({
        expertId: route.query.expertId,
        ...form
      })
      if (res.data.code === 200) {
        ElMessage.success('预约成功！专家将尽快与您联系')
        router.push('/index/expert')
      } else {
        ElMessage.error(res.data.errorMsg || '预约失败')
      }
    } catch {
      ElMessage.error('提交失败')
    }
  })
}
</script>

<style lang="scss" scoped>
#expert-appointment {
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
    max-width: 900px;

    .submit-btn {
      background: #668D2F;
      border-color: #668D2F;
      margin-left: auto;
      display: block;
    }
  }
}
</style>
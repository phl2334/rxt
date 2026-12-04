import newAxios from '../util/index'

// 获取所有专家列表
function getExperts() {
  return newAxios.get('/expert/list')
}

// 分页查询专家（专家一览）
// 后端 /expert/page 返回 { list: [...], total: 总数 }，正好给 el-pagination 用
function getExpertsByPage(params) {
  return newAxios.get('/expert/page', { params })
}

// 根据id查询单个专家
function getExpertsById(id) {
  return newAxios.get('/expert/query/' + id)
}

// 搜索问答记录（按关键字）
function searchQA(key) {
  return newAxios.get('/expert/qa/search/' + key)
}

// 获取所有问答记录
function getAllQA() {
  return newAxios.get('/expert/qa/list')
}

// 根据id查询问答详情
function getQADetail(id) {
  return newAxios.get('/expert/qa/' + id)
}

// 向专家提问
function askQuestion(data) {
  return newAxios.post('/expert/qa/add', null, { params: data })
}

// 专家线下预约
function appointment(data) {
  return newAxios.post('/expert/appointment', null, { params: data })
}

let expertservice = {
  getExperts,
  getExpertsByPage,
  getExpertsById,
  searchQA,
  getAllQA,
  getQADetail,
  askQuestion,
  appointment
}

export default expertservice
import request from './request'

// 获取提交列表
export function getSubmissions(params) {
  return request.get('/submissions', { params })
}

// 获取提交详情
export function getSubmission(id) {
  return request.get(`/submissions/${id}`)
}

// 创建提交
export function createSubmission(data) {
  return request.post('/submissions', data)
}

// 审核提交
export function reviewSubmission(id, data) {
  return request.put(`/submissions/${id}/review`, data)
}

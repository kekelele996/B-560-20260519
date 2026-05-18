import request from './request'

// 获取模板列表
export function getTemplates(params) {
  return request.get('/templates', { params })
}

// 获取启用的模板
export function getActiveTemplates() {
  return request.get('/templates/active')
}

// 获取模板详情
export function getTemplate(id) {
  return request.get(`/templates/${id}`)
}

// 创建模板
export function createTemplate(data) {
  return request.post('/templates', data)
}

// 更新模板
export function updateTemplate(id, data) {
  return request.put(`/templates/${id}`, data)
}

// 删除模板
export function deleteTemplate(id) {
  return request.delete(`/templates/${id}`)
}

// 切换模板状态
export function toggleTemplateStatus(id) {
  return request.put(`/templates/${id}/toggle`)
}

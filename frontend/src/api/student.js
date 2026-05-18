import request from './request'

// 获取学生列表
export function getStudents(params) {
  return request.get('/students', { params })
}

// 获取学生详情
export function getStudent(id) {
  return request.get(`/students/${id}`)
}

// 创建学生
export function createStudent(data) {
  return request.post('/students', data)
}

// 更新学生
export function updateStudent(id, data) {
  return request.put(`/students/${id}`, data)
}

// 删除学生
export function deleteStudent(id) {
  return request.delete(`/students/${id}`)
}

// 获取统计数据
export function getStatistics() {
  return request.get('/students/statistics')
}

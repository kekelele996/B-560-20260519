<template>
  <div class="student-list">
    <div class="page-header">
      <h1 class="page-title">学生管理</h1>
      <el-button type="primary" @click="$router.push('/students/create')">
        <el-icon><Plus /></el-icon>
        新增学生
      </el-button>
    </div>
    
    <!-- 搜索筛选 -->
    <div class="search-card card">
      <el-form :model="query" inline class="search-form">
        <el-form-item label="学号">
          <el-input v-model="query.studentNo" placeholder="请输入学号" clearable />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="query.name" placeholder="请输入姓名" clearable />
        </el-form-item>
        <el-form-item label="班级">
          <el-input v-model="query.className" placeholder="请输入班级" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="query.status" placeholder="请选择状态" clearable style="width: 120px">
            <el-option label="未提交" :value="0" />
            <el-option label="待审核" :value="1" />
            <el-option label="已通过" :value="2" />
            <el-option label="已退回" :value="3" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">
            <el-icon><Search /></el-icon>
            搜索
          </el-button>
          <el-button @click="handleReset">
            <el-icon><Refresh /></el-icon>
            重置
          </el-button>
        </el-form-item>
      </el-form>
    </div>
    
    <!-- 数据表格 -->
    <div class="table-card card">
      <el-table 
        :data="students" 
        v-loading="loading"
        stripe
        style="width: 100%"
        table-layout="fixed"
      >
        <el-table-column prop="studentNo" label="学号" width="110" />
        <el-table-column prop="name" label="姓名" width="80" />
        <el-table-column prop="gender" label="性别" width="60" />
        <el-table-column prop="phone" label="手机号" width="120" />
        <el-table-column prop="className" label="班级" width="120" />
        <el-table-column prop="major" label="专业" min-width="120" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" width="90">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)" size="small">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" width="150">
          <template #default="{ row }">
            {{ formatDate(row.createdAt) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button 
              v-if="row.status === 0 || row.status === 3"
              type="success" 
              link 
              size="small" 
              @click="openSubmitDialog(row)"
            >
              提交
            </el-button>
            <el-button type="primary" link size="small" @click="handleEdit(row)">
              编辑
            </el-button>
            <el-button type="primary" link size="small" @click="handleView(row)">
              详情
            </el-button>
            <el-popconfirm 
              title="确定要删除该学生吗？" 
              @confirm="handleDelete(row)"
            >
              <template #reference>
                <el-button type="danger" link size="small">删除</el-button>
              </template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>
      
      <el-pagination
        v-model:current-page="query.page"
        v-model:page-size="query.size"
        :page-sizes="[10, 20, 50, 100]"
        :total="total"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="fetchStudents"
        @current-change="fetchStudents"
      />
    </div>
    
    <!-- 详情对话框 -->
    <el-dialog v-model="detailVisible" title="学生详情" width="600px">
      <el-descriptions :column="2" border v-if="currentStudent">
        <el-descriptions-item label="学号">{{ currentStudent.studentNo }}</el-descriptions-item>
        <el-descriptions-item label="姓名">{{ currentStudent.name }}</el-descriptions-item>
        <el-descriptions-item label="性别">{{ currentStudent.gender }}</el-descriptions-item>
        <el-descriptions-item label="出生日期">{{ currentStudent.birthDate }}</el-descriptions-item>
        <el-descriptions-item label="身份证号">{{ currentStudent.idCard }}</el-descriptions-item>
        <el-descriptions-item label="手机号">{{ currentStudent.phone }}</el-descriptions-item>
        <el-descriptions-item label="邮箱">{{ currentStudent.email || '-' }}</el-descriptions-item>
        <el-descriptions-item label="民族">{{ currentStudent.ethnicity || '-' }}</el-descriptions-item>
        <el-descriptions-item label="政治面貌">{{ currentStudent.politicalStatus || '-' }}</el-descriptions-item>
        <el-descriptions-item label="健康状况">{{ currentStudent.healthStatus || '-' }}</el-descriptions-item>
        <el-descriptions-item label="班级">{{ currentStudent.className || '-' }}</el-descriptions-item>
        <el-descriptions-item label="专业">{{ currentStudent.major || '-' }}</el-descriptions-item>
        <el-descriptions-item label="学院">{{ currentStudent.college || '-' }}</el-descriptions-item>
        <el-descriptions-item label="入学年份">{{ currentStudent.enrollmentYear || '-' }}</el-descriptions-item>
        <el-descriptions-item label="家庭住址" :span="2">{{ currentStudent.address || '-' }}</el-descriptions-item>
        <el-descriptions-item label="紧急联系人">{{ currentStudent.emergencyContact || '-' }}</el-descriptions-item>
        <el-descriptions-item label="紧急联系电话">{{ currentStudent.emergencyPhone || '-' }}</el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">{{ currentStudent.remarks || '-' }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
    
    <!-- 提交对话框 -->
    <el-dialog v-model="submitDialogVisible" title="提交学生信息" width="500px">
      <el-form label-width="100px">
        <el-form-item label="选择模板">
          <el-select 
            v-model="selectedTemplateId" 
            placeholder="请选择信息采集模板" 
            style="width: 100%"
            v-loading="templatesLoading"
          >
            <el-option 
              v-for="t in activeTemplates" 
              :key="t.id" 
              :label="t.name" 
              :value="t.id" 
            />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-text type="info" size="small">
            提交后，学生状态将变为"待审核"，等待管理员审核。
          </el-text>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="submitDialogVisible = false">取消</el-button>
        <el-button 
          type="primary" 
          :loading="submitting" 
          :disabled="!selectedTemplateId"
          @click="handleSubmitStudent"
        >
          确认提交
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getStudents, deleteStudent } from '@/api/student'
import { getActiveTemplates } from '@/api/template'
import { createSubmission } from '@/api/submission'
import { Plus, Search, Refresh } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import dayjs from 'dayjs'

const router = useRouter()

const loading = ref(false)
const students = ref([])
const total = ref(0)
const detailVisible = ref(false)
const currentStudent = ref(null)

// 提交相关
const submitDialogVisible = ref(false)
const selectedTemplateId = ref(null)
const activeTemplates = ref([])
const templatesLoading = ref(false)
const submitting = ref(false)
const submitStudentId = ref(null)

const query = reactive({
  page: 1,
  size: 10,
  studentNo: '',
  name: '',
  className: '',
  status: null
})

const fetchStudents = async () => {
  loading.value = true
  try {
    const res = await getStudents(query)
    if (res.code === 200) {
      students.value = res.data.records
      total.value = res.data.total
    }
  } catch (error) {
    console.error('获取学生列表失败', error)
  } finally {
    loading.value = false
  }
}

const fetchActiveTemplates = async () => {
  templatesLoading.value = true
  try {
    const res = await getActiveTemplates()
    if (res.code === 200) {
      activeTemplates.value = res.data
    }
  } catch (error) {
    console.error('获取模板列表失败', error)
  } finally {
    templatesLoading.value = false
  }
}

const handleSearch = () => {
  query.page = 1
  fetchStudents()
}

const handleReset = () => {
  query.studentNo = ''
  query.name = ''
  query.className = ''
  query.status = null
  query.page = 1
  fetchStudents()
}

const handleEdit = (row) => {
  router.push(`/students/${row.id}/edit`)
}

const handleView = (row) => {
  currentStudent.value = row
  detailVisible.value = true
}

const handleDelete = async (row) => {
  try {
    const res = await deleteStudent(row.id)
    if (res.code === 200) {
      ElMessage.success('删除成功')
      fetchStudents()
    }
  } catch (error) {
    console.error('删除失败', error)
  }
}

const openSubmitDialog = (row) => {
  submitStudentId.value = row.id
  selectedTemplateId.value = null
  submitDialogVisible.value = true
  fetchActiveTemplates()
}

const handleSubmitStudent = async () => {
  if (!selectedTemplateId.value || !submitStudentId.value) return
  
  submitting.value = true
  try {
    const res = await createSubmission({
      templateId: selectedTemplateId.value,
      studentId: submitStudentId.value
    })
    if (res.code === 200) {
      ElMessage.success('提交成功，状态已变更为待审核')
      submitDialogVisible.value = false
      fetchStudents()
    }
  } catch (error) {
    console.error('提交失败', error)
  } finally {
    submitting.value = false
  }
}

const getStatusType = (status) => {
  const types = { 0: 'info', 1: 'warning', 2: 'success', 3: 'danger' }
  return types[status] || 'info'
}

const getStatusText = (status) => {
  const texts = { 0: '未提交', 1: '待审核', 2: '已通过', 3: '已退回' }
  return texts[status] || '未知'
}

const formatDate = (date) => {
  return date ? dayjs(date).format('YYYY-MM-DD HH:mm') : '-'
}

onMounted(() => {
  fetchStudents()
})
</script>

<style lang="scss" scoped>
.student-list {
  .page-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    margin-bottom: 24px;
  }
}

.search-card {
  margin-bottom: 24px;

  .search-form {
    :deep(.el-form-item) {
      margin-bottom: 0;
      margin-right: 16px;
    }
  }
}

.table-card {
  :deep(.el-table) {
    border-radius: 8px;
  }
}
</style>

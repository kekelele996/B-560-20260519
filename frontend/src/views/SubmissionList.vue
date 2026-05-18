<template>
  <div class="submission-list">
    <div class="page-header">
      <h1 class="page-title">提交记录</h1>
    </div>
    
    <!-- 筛选 -->
    <div class="search-card card">
      <el-form :model="query" inline class="search-form">
        <el-form-item label="状态">
          <el-select v-model="query.status" placeholder="请选择状态" clearable style="width: 140px">
            <el-option 
              v-for="option in SubmissionStatus.getOptions()" 
              :key="option.value" 
              :label="option.label" 
              :value="option.value" 
            />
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
        :data="submissions" 
        v-loading="loading"
        stripe
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="templateId" label="模板ID" width="100" />
        <el-table-column prop="studentId" label="学生ID" width="100" />
        <el-table-column prop="status" label="状态" width="120">
          <template #default="{ row }">
            <el-tag :type="SubmissionStatus.getType(row.status)" size="small">
              {{ SubmissionStatus.getText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="submittedAt" label="提交时间" min-width="180">
          <template #default="{ row }">
            {{ formatDate(row.submittedAt) }}
          </template>
        </el-table-column>
        <el-table-column prop="reviewedAt" label="审核时间" min-width="180">
          <template #default="{ row }">
            {{ formatDate(row.reviewedAt) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleView(row)">
              详情
            </el-button>
            <el-button 
              v-if="SubmissionStatus.canReview(row.status)"
              type="success" 
              link 
              size="small" 
              @click="handleReview(row, SubmissionStatus.APPROVED)"
            >
              通过
            </el-button>
            <el-popconfirm 
              v-if="SubmissionStatus.canReview(row.status)"
              title="确定要退回该提交吗？" 
              @confirm="handleReview(row, SubmissionStatus.REJECTED)"
              confirm-button-text="确定"
              cancel-button-text="取消"
            >
              <template #reference>
                <el-button type="danger" link size="small">退回</el-button>
              </template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>
      
      <el-pagination
        v-model:current-page="query.page"
        v-model:page-size="query.size"
        :page-sizes="[10, 20, 50]"
        :total="total"
        layout="total, sizes, prev, pager, next"
        @size-change="fetchSubmissions"
        @current-change="fetchSubmissions"
      />
    </div>
    
    <!-- 详情对话框 -->
    <el-dialog v-model="detailVisible" title="提交详情" width="750px">
      <div v-if="currentSubmission" class="detail-content">
        <!-- 提交基本信息 -->
        <el-divider content-position="left">
          <el-icon><Document /></el-icon>
          提交信息
        </el-divider>
        <el-descriptions :column="2" border>
          <el-descriptions-item label="提交ID">{{ currentSubmission.id }}</el-descriptions-item>
          <el-descriptions-item label="模板ID">{{ currentSubmission.templateId }}</el-descriptions-item>
          <el-descriptions-item label="状态">
            <el-tag :type="SubmissionStatus.getType(currentSubmission.status)" size="small">
              {{ SubmissionStatus.getText(currentSubmission.status) }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="提交时间">{{ formatDate(currentSubmission.submittedAt) }}</el-descriptions-item>
          <el-descriptions-item label="审核时间" :span="2">{{ formatDate(currentSubmission.reviewedAt) }}</el-descriptions-item>
        </el-descriptions>
        
        <!-- 学生详细信息 -->
        <el-divider content-position="left">
          <el-icon><User /></el-icon>
          学生信息（审核参考）
        </el-divider>
        <el-descriptions :column="2" border v-if="studentInfo" v-loading="studentLoading">
          <el-descriptions-item label="学号">{{ studentInfo.studentNo }}</el-descriptions-item>
          <el-descriptions-item label="姓名">{{ studentInfo.name }}</el-descriptions-item>
          <el-descriptions-item label="性别">{{ studentInfo.gender }}</el-descriptions-item>
          <el-descriptions-item label="出生日期">{{ studentInfo.birthDate }}</el-descriptions-item>
          <el-descriptions-item label="身份证号">{{ studentInfo.idCard }}</el-descriptions-item>
          <el-descriptions-item label="手机号">{{ studentInfo.phone }}</el-descriptions-item>
          <el-descriptions-item label="邮箱">{{ studentInfo.email || '-' }}</el-descriptions-item>
          <el-descriptions-item label="民族">{{ studentInfo.ethnicity || '-' }}</el-descriptions-item>
          <el-descriptions-item label="政治面貌">{{ studentInfo.politicalStatus || '-' }}</el-descriptions-item>
          <el-descriptions-item label="健康状况">{{ studentInfo.healthStatus || '-' }}</el-descriptions-item>
          <el-descriptions-item label="班级">{{ studentInfo.className || '-' }}</el-descriptions-item>
          <el-descriptions-item label="专业">{{ studentInfo.major || '-' }}</el-descriptions-item>
          <el-descriptions-item label="学院">{{ studentInfo.college || '-' }}</el-descriptions-item>
          <el-descriptions-item label="入学年份">{{ studentInfo.enrollmentYear || '-' }}</el-descriptions-item>
          <el-descriptions-item label="家庭住址" :span="2">{{ studentInfo.address || '-' }}</el-descriptions-item>
          <el-descriptions-item label="紧急联系人">{{ studentInfo.emergencyContact || '-' }}</el-descriptions-item>
          <el-descriptions-item label="紧急联系电话">{{ studentInfo.emergencyPhone || '-' }}</el-descriptions-item>
        </el-descriptions>
        <el-empty v-else-if="!studentLoading" description="未找到学生信息" />
      </div>
      
      <template #footer>
        <el-button @click="detailVisible = false">关闭</el-button>
        <el-button 
          v-if="currentSubmission && SubmissionStatus.canReview(currentSubmission.status)"
          type="success" 
          @click="handleReviewFromDetail(SubmissionStatus.APPROVED)"
        >
          通过
        </el-button>
        <el-button 
          v-if="currentSubmission && SubmissionStatus.canReview(currentSubmission.status)"
          type="danger" 
          @click="handleReviewFromDetail(SubmissionStatus.REJECTED)"
        >
          退回
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { getSubmissions, reviewSubmission } from '@/api/submission'
import { getStudent } from '@/api/student'
import { SubmissionStatus } from '@/utils/status'
import { SubmissionQuery } from '@/utils/query'
import { Search, Refresh, Document, User } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import dayjs from 'dayjs'

const loading = ref(false)
const submissions = ref([])
const total = ref(0)

const detailVisible = ref(false)
const currentSubmission = ref(null)
const studentInfo = ref(null)
const studentLoading = ref(false)

const query = reactive(SubmissionQuery.create())

const fetchSubmissions = async () => {
  loading.value = true
  try {
    const res = await getSubmissions(query)
    if (res.code === 200) {
      submissions.value = res.data.records
      total.value = res.data.total
    }
  } catch (error) {
    console.error('获取提交记录失败', error)
  } finally {
    loading.value = false
  }
}

const fetchStudentInfo = async (studentId) => {
  studentLoading.value = true
  studentInfo.value = null
  try {
    const res = await getStudent(studentId)
    if (res.code === 200) {
      studentInfo.value = res.data
    }
  } catch (error) {
    console.error('获取学生信息失败', error)
  } finally {
    studentLoading.value = false
  }
}

const handleSearch = () => {
  query.page = 1
  fetchSubmissions()
}

const handleReset = () => {
  SubmissionQuery.reset(query)
  fetchSubmissions()
}

const handleView = (row) => {
  currentSubmission.value = row
  detailVisible.value = true
  if (row.studentId) {
    fetchStudentInfo(row.studentId)
  }
}

const handleReview = async (row, status) => {
  try {
    const res = await reviewSubmission(row.id, { status, reviewComment: '' })
    if (res.code === 200) {
      ElMessage.success(status === 1 ? '审核通过' : '已退回')
      fetchSubmissions()
    }
  } catch (error) {
    console.error('审核失败', error)
  }
}

const handleReviewFromDetail = async (status) => {
  if (!currentSubmission.value) return
  try {
    const res = await reviewSubmission(currentSubmission.value.id, { status, reviewComment: '' })
    if (res.code === 200) {
      ElMessage.success(status === 1 ? '审核通过' : '已退回')
      detailVisible.value = false
      fetchSubmissions()
    }
  } catch (error) {
    console.error('审核失败', error)
  }
}

const formatDate = (date) => {
  return date ? dayjs(date).format('YYYY-MM-DD HH:mm') : '-'
}

onMounted(() => {
  fetchSubmissions()
})
</script>

<style lang="scss" scoped>
.submission-list {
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

.detail-content {
  :deep(.el-divider) {
    margin: 20px 0 16px;
    
    .el-divider__text {
      display: flex;
      align-items: center;
      gap: 6px;
      font-weight: 600;
      color: #303133;
    }
  }
  
  :deep(.el-divider:first-child) {
    margin-top: 0;
  }
}
</style>

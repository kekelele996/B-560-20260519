<template>
  <div class="dashboard">
    <h1 class="page-title">仪表盘</h1>
    
    <!-- 统计卡片 -->
    <div class="stats-grid">
      <div class="stat-card total">
        <div class="stat-icon">
          <el-icon :size="32"><User /></el-icon>
        </div>
        <div class="stat-info">
          <div class="stat-value">{{ stats.totalCount || 0 }}</div>
          <div class="stat-label">学生总数</div>
        </div>
      </div>
      
      <div class="stat-card pending">
        <div class="stat-icon">
          <el-icon :size="32"><Clock /></el-icon>
        </div>
        <div class="stat-info">
          <div class="stat-value">{{ stats.pendingCount || 0 }}</div>
          <div class="stat-label">待审核</div>
        </div>
      </div>
      
      <div class="stat-card approved">
        <div class="stat-icon">
          <el-icon :size="32"><CircleCheck /></el-icon>
        </div>
        <div class="stat-info">
          <div class="stat-value">{{ stats.approvedCount || 0 }}</div>
          <div class="stat-label">已通过</div>
        </div>
      </div>
      
      <div class="stat-card rejected">
        <div class="stat-icon">
          <el-icon :size="32"><CircleClose /></el-icon>
        </div>
        <div class="stat-info">
          <div class="stat-value">{{ stats.rejectedCount || 0 }}</div>
          <div class="stat-label">已退回</div>
        </div>
      </div>
    </div>
    
    <!-- 快捷操作 -->
    <div class="quick-actions card">
      <h2>快捷操作</h2>
      <div class="actions-grid">
        <router-link to="/students/create" class="action-item">
          <div class="action-icon add">
            <el-icon :size="28"><Plus /></el-icon>
          </div>
          <span>新增学生</span>
        </router-link>
        
        <router-link to="/students" class="action-item">
          <div class="action-icon list">
            <el-icon :size="28"><List /></el-icon>
          </div>
          <span>学生列表</span>
        </router-link>
        
        <router-link to="/templates" class="action-item">
          <div class="action-icon template">
            <el-icon :size="28"><Document /></el-icon>
          </div>
          <span>模板管理</span>
        </router-link>
        
        <router-link to="/submissions" class="action-item">
          <div class="action-icon submission">
            <el-icon :size="28"><Finished /></el-icon>
          </div>
          <span>提交记录</span>
        </router-link>
      </div>
    </div>
    
    <!-- 最近学生 -->
    <div class="recent-students card">
      <div class="card-header">
        <h2>最近添加的学生</h2>
        <router-link to="/students" class="view-all">查看全部</router-link>
      </div>
      
      <el-table :data="recentStudents" style="width: 100%" stripe>
        <el-table-column prop="studentNo" label="学号" width="120" />
        <el-table-column prop="name" label="姓名" width="100" />
        <el-table-column prop="gender" label="性别" width="80" />
        <el-table-column prop="className" label="班级" width="150" />
        <el-table-column prop="major" label="专业" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)" size="small">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="添加时间" width="180">
          <template #default="{ row }">
            {{ formatDate(row.createdAt) }}
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getStatistics, getStudents } from '@/api/student'
import { 
  User, Clock, CircleCheck, CircleClose, 
  Plus, List, Document, Finished 
} from '@element-plus/icons-vue'
import dayjs from 'dayjs'

const stats = ref({})
const recentStudents = ref([])

const fetchStats = async () => {
  try {
    const res = await getStatistics()
    if (res.code === 200) {
      stats.value = res.data
    }
  } catch (error) {
    console.error('获取统计数据失败', error)
  }
}

const fetchRecentStudents = async () => {
  try {
    const res = await getStudents({ page: 1, size: 5 })
    if (res.code === 200) {
      recentStudents.value = res.data.records
    }
  } catch (error) {
    console.error('获取学生列表失败', error)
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
  fetchStats()
  fetchRecentStudents()
})
</script>

<style lang="scss" scoped>
.dashboard {
  .page-title {
    margin-bottom: 24px;
  }
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 24px;
  margin-bottom: 24px;
}

.stat-card {
  background: #fff;
  border-radius: 16px;
  padding: 24px;
  display: flex;
  align-items: center;
  gap: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  transition: all 0.3s;

  &:hover {
    transform: translateY(-4px);
    box-shadow: 0 8px 24px rgba(0, 0, 0, 0.12);
  }

  .stat-icon {
    width: 64px;
    height: 64px;
    border-radius: 16px;
    display: flex;
    align-items: center;
    justify-content: center;
    color: #fff;
  }

  .stat-info {
    flex: 1;

    .stat-value {
      font-size: 32px;
      font-weight: 700;
      color: #303133;
      line-height: 1.2;
    }

    .stat-label {
      font-size: 14px;
      color: #909399;
      margin-top: 4px;
    }
  }

  &.total .stat-icon {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  }

  &.pending .stat-icon {
    background: linear-gradient(135deg, #ffd93d 0%, #ff9500 100%);
  }

  &.approved .stat-icon {
    background: linear-gradient(135deg, #6dd5ed 0%, #2193b0 100%);
  }

  &.rejected .stat-icon {
    background: linear-gradient(135deg, #ff416c 0%, #ff4b2b 100%);
  }
}

.quick-actions {
  margin-bottom: 24px;

  h2 {
    font-size: 18px;
    font-weight: 600;
    color: #303133;
    margin-bottom: 20px;
  }
}

.actions-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.action-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12px;
  padding: 24px;
  border-radius: 12px;
  background: #f5f7fa;
  text-decoration: none;
  transition: all 0.3s;

  &:hover {
    background: #ebeef5;
    transform: translateY(-2px);
  }

  .action-icon {
    width: 56px;
    height: 56px;
    border-radius: 12px;
    display: flex;
    align-items: center;
    justify-content: center;
    color: #fff;

    &.add {
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    }

    &.list {
      background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
    }

    &.template {
      background: linear-gradient(135deg, #fc4a1a 0%, #f7b733 100%);
    }

    &.submission {
      background: linear-gradient(135deg, #4568dc 0%, #b06ab3 100%);
    }
  }

  span {
    font-size: 14px;
    color: #606266;
    font-weight: 500;
  }
}

.recent-students {
  .card-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    margin-bottom: 20px;

    h2 {
      font-size: 18px;
      font-weight: 600;
      color: #303133;
    }

    .view-all {
      font-size: 14px;
      color: #667eea;
      text-decoration: none;

      &:hover {
        text-decoration: underline;
      }
    }
  }
}

@media (max-width: 1200px) {
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }

  .actions-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }

  .actions-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>

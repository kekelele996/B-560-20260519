<template>
  <div class="template-list">
    <div class="page-header">
      <h1 class="page-title">模板管理</h1>
      <el-button type="primary" @click="handleCreate" class="create-btn">
        <el-icon><Plus /></el-icon>
        新建模板
      </el-button>
    </div>
    
    <!-- 模板列表 -->
    <div class="table-card card">
      <el-table 
        :data="templates" 
        v-loading="loading"
        stripe
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="模板名称" min-width="200" />
        <el-table-column prop="description" label="描述" min-width="250" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-switch 
              :model-value="row.status === 1"
              @change="handleToggleStatus(row)"
              active-color="#667eea"
            />
          </template>
        </el-table-column>
        <el-table-column prop="startTime" label="开始时间" width="180">
          <template #default="{ row }">
            {{ formatDate(row.startTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="endTime" label="结束时间" width="180">
          <template #default="{ row }">
            {{ formatDate(row.endTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" width="180">
          <template #default="{ row }">
            {{ formatDate(row.createdAt) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleEdit(row)">
              编辑
            </el-button>
            <el-popconfirm 
              title="确定要删除该模板吗？" 
              @confirm="handleDelete(row)"
              confirm-button-text="确定"
              cancel-button-text="取消"
            >
              <template #reference>
                <el-button type="danger" link size="small">删除</el-button>
              </template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>
      
      <el-pagination
        v-model:current-page="page"
        v-model:page-size="size"
        :page-sizes="[10, 20, 50]"
        :total="total"
        layout="total, sizes, prev, pager, next"
        @size-change="fetchTemplates"
        @current-change="fetchTemplates"
      />
    </div>
    
    <!-- 编辑对话框 -->
    <el-dialog 
      v-model="dialogVisible" 
      :title="isEdit ? '编辑模板' : '新建模板'"
      width="580px"
      @closed="resetForm"
      destroy-on-close
    >
      <el-form 
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
        label-position="top"
        class="template-form"
      >
        <el-form-item label="模板名称" prop="name">
          <el-input 
            v-model="form.name" 
            placeholder="请输入模板名称"
            size="large"
          />
        </el-form-item>
        
        <el-form-item label="模板描述" prop="description">
          <el-input 
            v-model="form.description" 
            type="textarea" 
            :rows="4"
            placeholder="请输入模板描述" 
          />
        </el-form-item>
        
        <el-form-item label="有效期">
          <el-date-picker
            v-model="dateRange"
            type="datetimerange"
            range-separator="至"
            start-placeholder="开始时间"
            end-placeholder="结束时间"
            value-format="YYYY-MM-DD HH:mm:ss"
            style="width: 100%"
            size="large"
          />
        </el-form-item>
        
        <el-form-item label="状态">
          <div class="status-switch">
            <el-switch 
              v-model="form.status" 
              :active-value="1" 
              :inactive-value="0"
              active-color="#667eea"
              size="large"
            />
            <span class="status-label">{{ form.status === 1 ? '启用' : '停用' }}</span>
          </div>
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="dialogVisible = false" size="large">取消</el-button>
        <el-button type="primary" :loading="submitting" @click="handleSubmit" size="large">
          {{ isEdit ? '更新' : '创建' }}
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { 
  getTemplates, createTemplate, updateTemplate, 
  deleteTemplate, toggleTemplateStatus 
} from '@/api/template'
import { Plus } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import dayjs from 'dayjs'

const loading = ref(false)
const templates = ref([])
const page = ref(1)
const size = ref(10)
const total = ref(0)

const dialogVisible = ref(false)
const isEdit = ref(false)
const currentId = ref(null)
const formRef = ref(null)
const submitting = ref(false)
const dateRange = ref([])

const form = reactive({
  name: '',
  description: '',
  status: 1,
  startTime: '',
  endTime: ''
})

const rules = {
  name: [
    { required: true, message: '请输入模板名称', trigger: 'blur' }
  ]
}

const fetchTemplates = async () => {
  loading.value = true
  try {
    const res = await getTemplates({ page: page.value, size: size.value })
    if (res.code === 200) {
      templates.value = res.data.records
      total.value = res.data.total
    }
  } catch (error) {
    console.error('获取模板列表失败', error)
  } finally {
    loading.value = false
  }
}

const handleCreate = () => {
  isEdit.value = false
  currentId.value = null
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  currentId.value = row.id
  Object.assign(form, {
    name: row.name,
    description: row.description,
    status: row.status,
    startTime: row.startTime,
    endTime: row.endTime
  })
  if (row.startTime && row.endTime) {
    dateRange.value = [row.startTime, row.endTime]
  }
  dialogVisible.value = true
}

const handleDelete = async (row) => {
  try {
    const res = await deleteTemplate(row.id)
    if (res.code === 200) {
      ElMessage.success('删除成功')
      fetchTemplates()
    }
  } catch (error) {
    console.error('删除失败', error)
  }
}

const handleToggleStatus = async (row) => {
  try {
    const res = await toggleTemplateStatus(row.id)
    if (res.code === 200) {
      ElMessage.success('状态更新成功')
      fetchTemplates()
    }
  } catch (error) {
    console.error('状态更新失败', error)
  }
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitting.value = true
      try {
        const data = { ...form }
        if (dateRange.value && dateRange.value.length === 2) {
          data.startTime = dateRange.value[0]
          data.endTime = dateRange.value[1]
        }
        
        let res
        if (isEdit.value) {
          res = await updateTemplate(currentId.value, data)
        } else {
          res = await createTemplate(data)
        }
        
        if (res.code === 200) {
          ElMessage.success(isEdit.value ? '更新成功' : '创建成功')
          dialogVisible.value = false
          fetchTemplates()
        }
      } catch (error) {
        console.error('保存失败', error)
      } finally {
        submitting.value = false
      }
    }
  })
}

const resetForm = () => {
  Object.assign(form, {
    name: '',
    description: '',
    status: 1,
    startTime: '',
    endTime: ''
  })
  dateRange.value = []
  formRef.value?.resetFields()
}

const formatDate = (date) => {
  return date ? dayjs(date).format('YYYY-MM-DD HH:mm') : '-'
}

onMounted(() => {
  fetchTemplates()
})
</script>

<style lang="scss" scoped>
.template-list {
  .page-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    margin-bottom: 24px;
  }

  .create-btn {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    border: none;
    box-shadow: 0 4px 15px rgba(102, 126, 234, 0.4);
    
    &:hover {
      box-shadow: 0 6px 20px rgba(102, 126, 234, 0.5);
    }
  }
}

.table-card {
  :deep(.el-table) {
    border-radius: 8px;
  }
}

.template-form {
  :deep(.el-form-item__label) {
    font-weight: 600;
    color: #303133;
    padding-bottom: 8px;
  }

  :deep(.el-input__wrapper),
  :deep(.el-textarea__inner) {
    border-radius: 8px;
  }
  
  :deep(.el-textarea__inner) {
    padding: 12px;
  }

  .status-switch {
    display: flex;
    align-items: center;
    gap: 12px;

    .status-label {
      font-size: 14px;
      color: #606266;
      font-weight: 500;
    }
  }
}
</style>

<template>
  <div class="student-form">
    <div class="page-header">
      <h1 class="page-title">{{ isEdit ? '编辑学生' : '新增学生' }}</h1>
      <el-button @click="$router.back()">
        <el-icon><ArrowLeft /></el-icon>
        返回
      </el-button>
    </div>
    
    <div class="form-card card">
      <el-form 
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
        class="student-form-content"
      >
        <el-divider content-position="left">
          <el-icon><User /></el-icon>
          基本信息
        </el-divider>
        
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="学号" prop="studentNo">
              <el-input v-model="form.studentNo" placeholder="请输入学号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="姓名" prop="name">
              <el-input v-model="form.name" placeholder="请输入姓名" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="性别" prop="gender">
              <el-radio-group v-model="form.gender">
                <el-radio value="男">男</el-radio>
                <el-radio value="女">女</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="出生日期" prop="birthDate">
              <el-date-picker 
                v-model="form.birthDate" 
                type="date" 
                placeholder="请选择出生日期"
                value-format="YYYY-MM-DD"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="身份证号" prop="idCard">
              <el-input v-model="form.idCard" placeholder="请输入身份证号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="民族" prop="ethnicity">
              <el-input v-model="form.ethnicity" placeholder="请输入民族" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="政治面貌" prop="politicalStatus">
              <el-select v-model="form.politicalStatus" placeholder="请选择政治面貌" style="width: 100%">
                <el-option label="群众" value="群众" />
                <el-option label="共青团员" value="共青团员" />
                <el-option label="中共党员" value="中共党员" />
                <el-option label="中共预备党员" value="中共预备党员" />
                <el-option label="民主党派" value="民主党派" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="健康状况" prop="healthStatus">
              <el-input v-model="form.healthStatus" placeholder="请输入健康状况" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-divider content-position="left">
          <el-icon><Phone /></el-icon>
          联系方式
        </el-divider>
        
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="手机号" prop="phone">
              <el-input v-model="form.phone" placeholder="请输入手机号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="form.email" placeholder="请输入邮箱" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="24">
          <el-col :span="24">
            <el-form-item label="家庭住址" prop="address">
              <el-input v-model="form.address" placeholder="请输入家庭住址" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="紧急联系人" prop="emergencyContact">
              <el-input v-model="form.emergencyContact" placeholder="请输入紧急联系人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="紧急电话" prop="emergencyPhone">
              <el-input v-model="form.emergencyPhone" placeholder="请输入紧急联系电话" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-divider content-position="left">
          <el-icon><School /></el-icon>
          学籍信息
        </el-divider>
        
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="入学年份" prop="enrollmentYear">
              <el-date-picker 
                v-model="form.enrollmentYear" 
                type="year" 
                placeholder="请选择入学年份"
                value-format="YYYY"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="班级" prop="className">
              <el-input v-model="form.className" placeholder="请输入班级" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="专业" prop="major">
              <el-input v-model="form.major" placeholder="请输入专业" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="学院" prop="college">
              <el-input v-model="form.college" placeholder="请输入学院" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-divider content-position="left">
          <el-icon><Edit /></el-icon>
          其他信息
        </el-divider>
        
        <el-row>
          <el-col :span="24">
            <el-form-item label="备注" prop="remarks">
              <el-input 
                v-model="form.remarks" 
                type="textarea" 
                :rows="4"
                placeholder="请输入备注信息" 
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-form-item class="form-actions">
          <el-button type="primary" size="large" :loading="loading" @click="handleSubmit">
            {{ loading ? '保存中...' : '保存' }}
          </el-button>
          <el-button size="large" @click="$router.back()">取消</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getStudent, createStudent, updateStudent } from '@/api/student'
import { ArrowLeft, User, Phone, School, Edit } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()

const formRef = ref(null)
const loading = ref(false)
const isEdit = computed(() => !!route.params.id)

const form = reactive({
  studentNo: '',
  name: '',
  gender: '',
  birthDate: '',
  idCard: '',
  phone: '',
  email: '',
  ethnicity: '',
  politicalStatus: '',
  address: '',
  emergencyContact: '',
  emergencyPhone: '',
  healthStatus: '',
  enrollmentYear: '',
  className: '',
  major: '',
  college: '',
  remarks: ''
})

const rules = {
  studentNo: [
    { required: true, message: '请输入学号', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  birthDate: [
    { required: true, message: '请选择出生日期', trigger: 'change' }
  ],
  idCard: [
    { required: true, message: '请输入身份证号', trigger: 'blur' },
    { pattern: /^[1-9]\d{5}(18|19|20)\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/, message: '身份证号格式不正确', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ],
  email: [
    { type: 'email', message: '邮箱格式不正确', trigger: 'blur' }
  ],
  emergencyPhone: [
    { 
      validator: (rule, value, callback) => {
        if (!value) {
          callback()
        } else if (!/^1[3-9]\d{9}$/.test(value)) {
          callback(new Error('手机号格式不正确'))
        } else {
          callback()
        }
      }, 
      trigger: 'blur' 
    }
  ]
}

const fetchStudent = async () => {
  if (!route.params.id) return
  
  try {
    const res = await getStudent(route.params.id)
    if (res.code === 200) {
      Object.assign(form, res.data)
      if (form.enrollmentYear) {
        form.enrollmentYear = String(form.enrollmentYear)
      }
    }
  } catch (error) {
    console.error('获取学生信息失败', error)
    ElMessage.error('获取学生信息失败')
  }
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        const data = { ...form }
        if (data.enrollmentYear) {
          data.enrollmentYear = parseInt(data.enrollmentYear)
        }
        
        let res
        if (isEdit.value) {
          res = await updateStudent(route.params.id, data)
        } else {
          res = await createStudent(data)
        }
        
        if (res.code === 200) {
          ElMessage.success(isEdit.value ? '更新成功' : '创建成功')
          router.push('/students')
        }
      } catch (error) {
        console.error('保存失败', error)
      } finally {
        loading.value = false
      }
    }
  })
}

onMounted(() => {
  fetchStudent()
})
</script>

<style lang="scss" scoped>
.student-form {
  .page-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    margin-bottom: 24px;
  }
}

.form-card {
  max-width: 900px;

  :deep(.el-divider) {
    margin: 32px 0 24px;

    .el-divider__text {
      display: flex;
      align-items: center;
      gap: 8px;
      font-size: 16px;
      font-weight: 600;
      color: #303133;
    }
  }

  :deep(.el-divider:first-child) {
    margin-top: 0;
  }
}

.student-form-content {
  max-width: 800px;
}

.form-actions {
  margin-top: 40px;
  padding-top: 24px;
  border-top: 1px solid #ebeef5;

  :deep(.el-form-item__content) {
    justify-content: center;
  }
}
</style>

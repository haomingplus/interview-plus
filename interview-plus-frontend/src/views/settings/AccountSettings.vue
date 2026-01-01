<script setup lang="ts">
/**
 * 账号设置
 */
import { ref, reactive } from 'vue'
import { put } from '@/utils/request'
import { ElMessage } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'

const formRef = ref<FormInstance>()
const loading = ref(false)

const formData = reactive({
  oldPassword: '',
  newPassword: '',
  confirmPassword: '',
})

const rules: FormRules = {
  oldPassword: [{ required: true, message: '请输入旧密码', trigger: 'blur' }],
  newPassword: [{ required: true, message: '请输入新密码', trigger: 'blur' }, { min: 6, max: 20, message: '密码长度为6-20个字符', trigger: 'blur' }],
  confirmPassword: [{ required: true, message: '请确认新密码', trigger: 'blur' }, { validator: (rule, value, callback) => { value !== formData.newPassword ? callback(new Error('两次输入的密码不一致')) : callback() }, trigger: 'blur' }],
}

const handleSubmit = async () => {
  await formRef.value?.validate(async (valid) => {
    if (!valid) return
    loading.value = true
    try {
      await put('/users/me/password', null, { params: { oldPassword: formData.oldPassword, newPassword: formData.newPassword } })
      ElMessage.success('密码修改成功')
      formRef.value?.resetFields()
    } catch (error) {
      console.error('修改密码失败:', error)
    } finally {
      loading.value = false
    }
  })
}
</script>

<template>
  <div class="account-settings">
    <h2 class="settings-title">修改密码</h2>
    <el-form ref="formRef" :model="formData" :rules="rules" label-width="100px" style="max-width: 400px">
      <el-form-item label="旧密码" prop="oldPassword"><el-input v-model="formData.oldPassword" type="password" show-password /></el-form-item>
      <el-form-item label="新密码" prop="newPassword"><el-input v-model="formData.newPassword" type="password" show-password /></el-form-item>
      <el-form-item label="确认密码" prop="confirmPassword"><el-input v-model="formData.confirmPassword" type="password" show-password /></el-form-item>
      <el-form-item><el-button type="primary" :loading="loading" @click="handleSubmit">修改密码</el-button></el-form-item>
    </el-form>
  </div>
</template>

<style lang="scss" scoped>
.settings-title { font-size: 20px; font-weight: 600; margin-bottom: 24px; padding-bottom: 16px; border-bottom: 1px solid var(--el-border-color-light); }
</style>

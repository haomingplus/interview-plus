<script setup lang="ts">
/**
 * 个人资料设置
 */
import { ref, reactive, onMounted } from 'vue'
import { useUserStore } from '@/stores/user'
import { put } from '@/utils/request'
import { ElMessage } from 'element-plus'
import type { FormInstance } from 'element-plus'

const userStore = useUserStore()
const formRef = ref<FormInstance>()
const loading = ref(false)

const formData = reactive({
  nickname: '',
  bio: '',
  company: '',
  position: '',
  location: '',
  website: '',
  github: '',
})

const handleSubmit = async () => {
  loading.value = true
  try {
    const result = await put('/users/me', formData)
    userStore.updateUserInfo(result)
    ElMessage.success('保存成功')
  } catch (error) {
    console.error('保存失败:', error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  if (userStore.userInfo) {
    Object.assign(formData, {
      nickname: userStore.userInfo.nickname || '',
      bio: userStore.userInfo.bio || '',
      company: userStore.userInfo.company || '',
      position: userStore.userInfo.position || '',
      location: userStore.userInfo.location || '',
      website: userStore.userInfo.website || '',
      github: userStore.userInfo.github || '',
    })
  }
})
</script>

<template>
  <div class="profile-settings">
    <h2 class="settings-title">个人资料</h2>
    <el-form ref="formRef" :model="formData" label-width="100px" style="max-width: 500px">
      <el-form-item label="昵称"><el-input v-model="formData.nickname" placeholder="请输入昵称" /></el-form-item>
      <el-form-item label="个人简介"><el-input v-model="formData.bio" type="textarea" :rows="3" placeholder="介绍一下自己" /></el-form-item>
      <el-form-item label="公司"><el-input v-model="formData.company" placeholder="请输入公司名称" /></el-form-item>
      <el-form-item label="职位"><el-input v-model="formData.position" placeholder="请输入职位" /></el-form-item>
      <el-form-item label="所在地"><el-input v-model="formData.location" placeholder="请输入所在地" /></el-form-item>
      <el-form-item label="个人网站"><el-input v-model="formData.website" placeholder="https://" /></el-form-item>
      <el-form-item label="GitHub"><el-input v-model="formData.github" placeholder="https://github.com/username" /></el-form-item>
      <el-form-item><el-button type="primary" :loading="loading" @click="handleSubmit">保存修改</el-button></el-form-item>
    </el-form>
  </div>
</template>

<style lang="scss" scoped>
.settings-title { font-size: 20px; font-weight: 600; margin-bottom: 24px; padding-bottom: 16px; border-bottom: 1px solid var(--el-border-color-light); }
</style>

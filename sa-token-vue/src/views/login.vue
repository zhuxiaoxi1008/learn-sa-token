<template>
  <div class="box">
    <el-card header="用户系统" style="width: 360px">
      <el-tabs v-model="mode">
        <el-tab-pane label="登录" name="login" />
        <el-tab-pane label="注册" name="register" />
      </el-tabs>

      <el-form ref="formRef" :model="form" :rules="rules" label-width="70px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="form.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input
            v-model="form.password"
            type="password"
            show-password
            placeholder="请输入密码"
            @keyup.enter="onSubmit"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" :loading="loading" @click="onSubmit" style="width: 100%">
            {{ mode === 'login' ? '登 录' : '注 册' }}
          </el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { loginApi, registerApi } from '@/api/auth'
import { ElMessage, type FormRules } from "element-plus"
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const formRef = ref<any>()
const loading = ref(false)
const mode = ref<'login' | 'register'>('login')

const form = reactive({ username: '', password: '' })

const rules: FormRules = {
  username: [{ required: true, message: '用户名不能为空', trigger: 'blur' }],
  password: [
    { required: true, message: '密码不能为空', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度6-20位', trigger: 'blur' },
  ],
}

async function onSubmit() {
  await formRef.value?.validate()
  loading.value = true
  try {
    if (mode.value === 'register') {
      const res = await registerApi(form)
      ElMessage.success(res.msg)               // 注册成功 → 切回登录
      mode.value = 'login'
    } else {
      const res = await loginApi(form)
      localStorage.setItem('token', res.data) // 存 token，请求拦截器自动携带
      ElMessage.success('登录成功')
      router.push('/')
    }
  } catch {
    // 错误提示已在 request 拦截器统一处理，这里无需重复
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.box {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
}
</style>

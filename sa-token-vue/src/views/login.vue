<template>
  <div class="login-box">
    <h3>登录</h3>
    <div>
      <label>用户名：</label>
      <input v-model="form.username" placeholder="请输入用户名" />
    </div>
    <div>
      <label>密码：</label>
      <input v-model="form.password" type="password" placeholder="请输入密码" />
    </div>
    <button @click="handleLogin">登录</button>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import request from '@/utils/request'
import router from '@/router'

const form = ref({
  username: 'admin',
  password: 'admin'
})

const handleLogin = async () => {
  try {
    // GET 传参，拼接在 url 上，和你示例一致
    const res = await request.get('/user/doLogin', {
      params: {
        username: form.value.username,
        password: form.value.password,
        deviceType: 'PC'
      }
    })
    let tokenValue = res.data.tokenValue
    localStorage.setItem('token', tokenValue)
    console.log('登录结果：', res)
    // alert('登录成功')
    router.push({ path: '/' })
  } catch (err) {
    alert('登录失败')
  }
}
</script>

<style scoped>
.login-box {
  width: 300px;
  margin: 80px auto;
}
div {
  margin: 10px 0;
}
input {
  width: 180px;
  padding: 4px;
}
button {
  padding: 5px 12px;
}
</style>

<template>
  <div>
    <h1>Welcome to Vue 3!</h1>
    <p>当前用户信息：
      <span v-if="data != null">{{ data }}</span>
      <span v-else> 请重新登录</span>
    </p>
  </div>
</template>

<script setup>

import request from '@/utils/request'
import { ref } from 'vue'

const data = ref(null)


const init = async () => {
  const res = await request.get('/user/tokenInfo')
  console.log(res)
  if (res.code == 200) {
    data.value = res.data
  }
}

onMounted(() => {
  init()
})




</script>

<style scoped>
h1 {
  color: #42b983;
}
</style>
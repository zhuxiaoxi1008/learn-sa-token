<template>
  <div>
    <h1>Welcome to Vue 3!</h1>
    <p>当前用户信息：{{ data }}</p>
  </div>
</template>

<script setup>

import request from '@/utils/request'
import { ref } from 'vue'

const data = ref(null)

request.get('/user/tokenInfo').then(res => {
  data.value = res.data
})


</script>

<style scoped>
h1 {
  color: #42b983;
}
</style>
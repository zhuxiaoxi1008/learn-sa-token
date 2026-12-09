<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getProjectList, deleteProject, openSafe } from '@/api/project'

// 项目列表（真实项目由后端返回；没写后端查询逻辑时用假数据）
const projectList = ref([
  { id: 1, name: '项目1' },
  { id: 2, name: '项目2' },
  { id: 3, name: '项目3' },
])

const loadList = async () => {
  // const res = await getProjectList()
  // projectList.value = res.data ?? []
}

/**
 * 删除项目 —— 含二级认证重试逻辑
 * 流程：确认 → 删除 → 若提示需二级认证 → 弹密码框 → openSafe → 重试删除
 */
const handleDelete = async (projectId: number) => {
  // ① 危险操作确认
  const confirmed = await ElMessageBox.confirm(
    `确定删除项目 ${projectId} 吗？此操作不可恢复！`,
    '危险操作',
    { type: 'warning' }
  ).catch(() => null)
  if (!confirmed) return

  // ② 第一次尝试删除
  const res: any = await deleteProject(projectId)

  // ③ 判断后端 SaResult.msg（不是 message！）
  if (res.code === 5001 && res.msg?.includes('二级认证')) {
    // ④ 弹密码框做二级认证
    const authed = await doSafeAuth()
    if (!authed) return            // 取消或密码错误，终止

    // ⑤ 认证通过（已开启120秒窗口），重试原请求
    const retry: any = await deleteProject(projectId)
    ElMessage.success(retry.msg)
  } else if (res.code === 200) {
    ElMessage.success(res.msg)
  } else {
    ElMessage.error(res.msg)
  }
}

/**
 * 二级认证弹窗：输入密码 → 调 openSafe
 * 返回 true = 认证成功；false = 取消/密码错误
 */
const doSafeAuth = async (): Promise<boolean> => {
  // 最多尝试 3 次，避免无限循环
  for (let i = 0; i < 3; i++) {
    try {
      const { value: password } = await ElMessageBox.prompt(
        '该操作为敏感操作，请输入登录密码完成二级认证',
        '二级认证',
        {
          inputType: 'password',
          inputPlaceholder: '请输入密码',
          inputErrorMessage: '密码不能为空',
          inputValidator: (v: string) => !!v,
        }
      )

      const res: any = await openSafe(password)
      if (res.code === 200) {
        ElMessage.success(res.msg)   // "二级认证成功，有效期 120 秒"
        return true
      }
      // 密码错误 → 提示后继续循环，让用户重输
      ElMessage.error(res.msg)
    } catch {
      // 用户点了取消 / 关闭
      ElMessage.info('已取消二级认证')
      return false
    }
  }
  ElMessage.error('二级认证失败次数过多')
  return false
}

onMounted(loadList)
</script>

<template>
  <el-table :data="projectList" border>
    <el-table-column prop="id" label="ID" width="80" />
    <el-table-column prop="name" label="项目名" />
    <el-table-column label="操作" width="120">
      <template #default="{ row }">
        <el-button type="danger" size="small" @click="handleDelete(row.id)">
          删除
        </el-button>
      </template>
    </el-table-column>
  </el-table>
</template>

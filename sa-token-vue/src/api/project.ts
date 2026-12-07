import request from '@/utils/request'

// 查询列表
export const getProjectList = () => request.get('/project/list')

// 删除项目
export const deleteProject = (projectId: number) =>
  request.get('/project/delete', { params: { projectId } })

// 二级认证
export const openSafe = (password: string) =>
  request.get('/project/openSafe', { params: { password } })

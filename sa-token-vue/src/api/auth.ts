import request from '@/utils/request'

/** 后端统一返回结构：{ code, msg, data } */
interface SaResult<T = any> {
  code: number
  msg: string
  data: T
}

/** 登录/注册共用参数 */
export interface LoginParam {
  username: string
  password: string
}

/** 用户信息 */
export interface SysUserVO {
  id: number
  username: string
  nickname: string
}

/** 注册 */
export function registerApi(data: LoginParam): Promise<SaResult> {
  return request.post('/auth/register', data)
}

/** 登录，data 为 token 字符串 */
export function loginApi(data: LoginParam): Promise<SaResult<string>> {
  return request.post('/auth/login', data)
}

/** 登出 */
export function logoutApi(): Promise<SaResult> {
  return request.post('/auth/logout')
}

/** 获取当前用户信息 */
export function getUserInfoApi(): Promise<SaResult<SysUserVO>> {
  return request.get('/auth/userInfo')
}

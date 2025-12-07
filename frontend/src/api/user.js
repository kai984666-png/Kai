import request from '../utils/request'

/**
 * 用户API
 */
export const userApi = {
  /**
   * 用户注册
   * @param {FormData} formData - 注册表单数据（包含头像文件）
   */
  register(formData) {
    return request({
      url: '/user/register',
      method: 'post',
      data: formData,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  /**
   * 用户登录
   * @param {Object} loginData - 登录数据 {username, password}
   */
  login(loginData) {
    return request({
      url: '/user/login',
      method: 'post',
      data: loginData
    })
  },

  /**
   * 获取用户信息
   * @param {Number} id - 用户ID
   */
  getUserInfo(id) {
    return request({
      url: `/user/${id}`,
      method: 'get'
    })
  }
}




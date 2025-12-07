import request from '../utils/request'

/**
 * 地址API
 */
export const addressApi = {
  /**
   * 添加地址
   * @param {Object} addressData - 地址数据 {userId, detail, recipientName, recipientPhone, isDefault}
   */
  addAddress(addressData) {
    return request({
      url: '/address/add',
      method: 'post',
      data: addressData
    })
  },

  /**
   * 更新地址
   * @param {Object} addressData - 地址数据 {id, userId, detail, recipientName, recipientPhone, isDefault}
   */
  updateAddress(addressData) {
    return request({
      url: '/address/update',
      method: 'put',
      data: addressData
    })
  },

  /**
   * 删除地址
   * @param {Number} id - 地址ID
   */
  deleteAddress(id) {
    return request({
      url: `/address/${id}`,
      method: 'delete'
    })
  },

  /**
   * 设置默认地址
   * @param {Number} userId - 用户ID
   * @param {Number} id - 地址ID
   */
  setDefaultAddress(userId, id) {
    return request({
      url: '/address/set-default',
      method: 'post',
      params: { userId, id }
    })
  },

  /**
   * 根据ID查询地址
   * @param {Number} id - 地址ID
   */
  getAddressById(id) {
    return request({
      url: `/address/${id}`,
      method: 'get'
    })
  },

  /**
   * 查询用户的所有地址
   * @param {Number} userId - 用户ID
   */
  getUserAddresses(userId) {
    return request({
      url: `/address/user/${userId}`,
      method: 'get'
    })
  }
}




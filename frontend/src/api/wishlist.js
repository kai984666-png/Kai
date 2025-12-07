import request from '../utils/request'

/**
 * 想看API
 */
export const wishlistApi = {
  /**
   * 添加想看
   * @param {Number} userId - 用户ID
   * @param {Number} ticketId - 票务ID
   */
  addWishlist(userId, ticketId) {
    return request({
      url: '/wishlist/add',
      method: 'post',
      params: { userId, ticketId }
    })
  },

  /**
   * 取消想看
   * @param {Number} userId - 用户ID
   * @param {Number} ticketId - 票务ID
   */
  removeWishlist(userId, ticketId) {
    return request({
      url: '/wishlist/remove',
      method: 'post',
      params: { userId, ticketId }
    })
  },

  /**
   * 切换想看状态
   * @param {Number} userId - 用户ID
   * @param {Number} ticketId - 票务ID
   */
  toggleWishlist(userId, ticketId) {
    return request({
      url: '/wishlist/toggle',
      method: 'post',
      params: { userId, ticketId }
    })
  },

  /**
   * 查询用户的所有想看列表
   * @param {Number} userId - 用户ID
   */
  getUserWishlist(userId) {
    return request({
      url: `/wishlist/user/${userId}`,
      method: 'get'
    })
  },

  /**
   * 检查是否已收藏
   * @param {Number} userId - 用户ID
   * @param {Number} ticketId - 票务ID
   */
  checkWishlist(userId, ticketId) {
    return request({
      url: '/wishlist/check',
      method: 'get',
      params: { userId, ticketId }
    })
  }
}




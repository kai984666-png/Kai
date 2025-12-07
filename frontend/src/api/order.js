import request from '../utils/request'

/**
 * 订单API
 */
export const orderApi = {
  /**
   * 创建订单（购买票务）
   * @param {Object} orderData - 订单数据 {userId, ticketId}
   */
  createOrder(orderData) {
    return request({
      url: '/order/create',
      method: 'post',
      data: orderData
    })
  },

  /**
   * 获取订单详情
   * @param {Number} id - 订单ID
   */
  getOrderDetail(id) {
    return request({
      url: `/order/${id}`,
      method: 'get'
    })
  },

  /**
   * 查询用户的所有订单
   * @param {Number} userId - 用户ID
   */
  getUserOrders(userId) {
    return request({
      url: `/order/user/${userId}`,
      method: 'get'
    })
  }
}




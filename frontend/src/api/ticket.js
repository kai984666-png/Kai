import request from '../utils/request'

/**
 * 票务API
 */
export const ticketApi = {
  /**
   * 获取票务详情
   * @param {Number} id - 票务ID
   */
  getTicketDetail(id) {
    return request({
      url: `/ticket/${id}`,
      method: 'get'
    })
  },

  /**
   * 查询票务列表
   * @param {Object} params - 查询参数
   * @param {String} params.category - 分类
   * @param {String} params.keyword - 搜索关键词
   * @param {Boolean} params.isHot - 是否热门
   * @param {Boolean} params.isFlashSale - 是否秒杀
   * @param {Number} params.pageNum - 页码
   * @param {Number} params.pageSize - 每页大小
   */
  getTicketList(params = {}) {
    return request({
      url: '/ticket/list',
      method: 'get',
      params
    })
  },

  /**
   * 获取热门票务
   */
  getHotTickets() {
    return request({
      url: '/ticket/hot',
      method: 'get'
    })
  },

  /**
   * 获取秒杀票务
   */
  getFlashSaleTickets() {
    return request({
      url: '/ticket/flash-sale',
      method: 'get'
    })
  },

  /**
   * 搜索票务
   * @param {String} keyword - 搜索关键词
   */
  searchTickets(keyword) {
    return request({
      url: '/ticket/search',
      method: 'get',
      params: { keyword }
    })
  }
}




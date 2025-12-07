import request from '../utils/request'

/**
 * 观演人API
 */
export const viewerApi = {
  /**
   * 添加观演人
   * @param {Object} viewerData - 观演人数据 {userId, name, idCard}
   */
  addViewer(viewerData) {
    return request({
      url: '/viewer/add',
      method: 'post',
      data: viewerData
    })
  },

  /**
   * 更新观演人
   * @param {Object} viewerData - 观演人数据 {id, userId, name, idCard}
   */
  updateViewer(viewerData) {
    return request({
      url: '/viewer/update',
      method: 'put',
      data: viewerData
    })
  },

  /**
   * 删除观演人
   * @param {Number} id - 观演人ID
   */
  deleteViewer(id) {
    return request({
      url: `/viewer/${id}`,
      method: 'delete'
    })
  },

  /**
   * 根据ID查询观演人
   * @param {Number} id - 观演人ID
   */
  getViewerById(id) {
    return request({
      url: `/viewer/${id}`,
      method: 'get'
    })
  },

  /**
   * 查询用户的所有观演人
   * @param {Number} userId - 用户ID
   */
  getUserViewers(userId) {
    return request({
      url: `/viewer/user/${userId}`,
      method: 'get'
    })
  }
}




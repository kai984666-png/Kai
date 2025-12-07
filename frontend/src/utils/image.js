/**
 * 图片URL处理工具
 */

/**
 * 获取完整的图片URL
 * @param {String} imagePath - 图片路径（可能是相对路径或完整URL）
 * @returns {String} 完整的图片URL
 */
export function getImageUrl(imagePath) {
  if (!imagePath) {
    return '/default-avatar.png' // 默认头像
  }
  
  // 如果已经是完整URL，直接返回
  if (imagePath.startsWith('http://') || imagePath.startsWith('https://')) {
    return imagePath
  }
  
  // 如果是相对路径，添加 /api 前缀（因为后端context-path是/api）
  if (imagePath.startsWith('/uploads/')) {
    return '/api' + imagePath
  }
  
  // 如果路径以 / 开头，添加 /api 前缀
  if (imagePath.startsWith('/')) {
    return '/api' + imagePath
  }
  
  // 其他情况直接返回
  return imagePath
}




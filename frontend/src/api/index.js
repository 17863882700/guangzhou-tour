import request from './request'

// ===== 前台只读接口 =====

// 轮播图
export const getBanners = () => request.get('/banner/list')

// 公告
export const getNotices = () => request.get('/notice/list')

// 景点
export const getScenicList = (params) => request.get('/scenic/list', { params })
export const getScenicDetail = (id) => request.get(`/scenic/${id}`)

// 美食
export const getFoodList = (params) => request.get('/food/list', { params })
export const getFoodDetail = (id) => request.get(`/food/${id}`)

// 非遗
export const getHeritageList = () => request.get('/heritage/list')

// 攻略
export const getStrategyList = () => request.get('/strategy/list')
export const getStrategyDetail = (id) => request.get(`/strategy/${id}`)

// 评论（按对象查询已通过审核）
export const getCommentList = (params) => request.get('/comment/list', { params })
// 提交评论
export const submitComment = (data) => request.post('/comment/submit', data)

// ===== 认证 =====
export const login = (data) => request.post('/auth/login', data)
export const register = (data) => request.post('/auth/register', data)
export const getMe = () => request.get('/auth/me')
export const updateProfile = (data) => request.put('/auth/profile', data)
export const uploadAvatar = (file) => {
  const fd = new FormData()
  fd.append('file', file)
  return request.post('/auth/upload/avatar', fd, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

// ===== 后台接口 =====
// 景点
export const adminScenicList = () => request.get('/admin/scenic/list')
export const adminScenicDetail = (id) => request.get(`/admin/scenic/${id}`)
export const adminScenicAdd = (data) => request.post('/admin/scenic', data)
export const adminScenicUpdate = (data) => request.put('/admin/scenic', data)
export const adminScenicDelete = (id) => request.delete(`/admin/scenic/${id}`)

// 美食
export const adminFoodList = () => request.get('/admin/food/list')
export const adminFoodDetail = (id) => request.get(`/admin/food/${id}`)
export const adminFoodAdd = (data) => request.post('/admin/food', data)
export const adminFoodUpdate = (data) => request.put('/admin/food', data)
export const adminFoodDelete = (id) => request.delete(`/admin/food/${id}`)

// 非遗
export const adminHeritageList = () => request.get('/admin/heritage/list')
export const adminHeritageDetail = (id) => request.get(`/admin/heritage/${id}`)
export const adminHeritageAdd = (data) => request.post('/admin/heritage', data)
export const adminHeritageUpdate = (data) => request.put('/admin/heritage', data)
export const adminHeritageDelete = (id) => request.delete(`/admin/heritage/${id}`)

// 攻略
export const adminStrategyList = () => request.get('/admin/strategy/list')
export const adminStrategyDetail = (id) => request.get(`/admin/strategy/${id}`)
export const adminStrategyAdd = (data) => request.post('/admin/strategy', data)
export const adminStrategyUpdate = (data) => request.put('/admin/strategy', data)
export const adminStrategyDelete = (id) => request.delete(`/admin/strategy/${id}`)

// 轮播
export const adminBannerList = () => request.get('/admin/banner/list')
export const adminBannerAdd = (data) => request.post('/admin/banner', data)
export const adminBannerUpdate = (data) => request.put('/admin/banner', data)
export const adminBannerDelete = (id) => request.delete(`/admin/banner/${id}`)

// 公告
export const adminNoticeList = () => request.get('/admin/notice/list')
export const adminNoticeAdd = (data) => request.post('/admin/notice', data)
export const adminNoticeUpdate = (data) => request.put('/admin/notice', data)
export const adminNoticeDelete = (id) => request.delete(`/admin/notice/${id}`)

// 评论管理
export const adminCommentList = (params) => request.get('/admin/comment/list', { params })
export const adminCommentReview = (id, status) => request.put(`/admin/comment/${id}/review`, { status })
export const adminCommentTop = (id, isTop) => request.put(`/admin/comment/${id}/top`, { status: isTop })
export const adminCommentDelete = (id) => request.delete(`/admin/comment/${id}`)

// 图片上传（管理员）
export const adminUploadImage = (file) => {
  const fd = new FormData()
  fd.append('file', file)
  return request.post('/admin/upload/image', fd, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

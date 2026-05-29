import request from '../utils/request'

export function getDishList(params) {
  return request.get('/dishes', { params })
}

export function getDishById(id) {
  return request.get(`/dishes/${id}`)
}

export function addDish(data) {
  return request.post('/dishes', data)
}

export function updateDish(id, data) {
  return request.put(`/dishes/${id}`, data)
}

export function deleteDish(id) {
  return request.delete(`/dishes/${id}`)
}

export function updateDishStatus(id, onShelf) {
  return request.put(`/dishes/${id}/status`, null, { params: { onShelf } })
}

export function getDishTypeList() {
  return request.get('/dish-types')
}

export function getDishCommentList(params) {
  return request.get('/dish-comments', { params })
}

export function deleteDishComment(id) {
  return request.delete(`/dish-comments/${id}`)
}

export function getDishFavoriteList(params) {
  return request.get('/dish-favorites', { params })
}

export function deleteDishFavorite(id) {
  return request.delete(`/dish-favorites/${id}`)
}

export function getDishOrderList(params) {
  return request.get('/dish-orders', { params })
}

export function updateOrderStatus(id, status) {
  return request.put(`/dish-orders/${id}/status`, null, { params: { status } })
}

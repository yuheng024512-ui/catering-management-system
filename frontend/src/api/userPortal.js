import request from '../utils/request'

export function addFavorite(dishId) {
  return request.post('/dish-favorites', { dishId })
}

export function removeFavorite(id) {
  return request.delete(`/dish-favorites/${id}`)
}

export function createOrder(data) {
  return request.post('/dish-orders', data)
}

export function getRecommendations(dishId) {
  return request.get(`/dishes/recommend/${dishId}`)
}

export function updateUserProfile(id, data) {
  return request.put(`/users/${id}`, data)
}

export function topUpBalance(id, amount) {
  return request.put(`/users/${id}/topup`, { amount })
}

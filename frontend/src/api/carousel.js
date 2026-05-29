import request from '../utils/request'

export function getCarouselList(params) {
  return request.get('/carousels', { params })
}

export function addCarousel(data) {
  return request.post('/carousels', data)
}

export function updateCarousel(id, data) {
  return request.put(`/carousels/${id}`, data)
}

export function deleteCarousel(id) {
  return request.delete(`/carousels/${id}`)
}

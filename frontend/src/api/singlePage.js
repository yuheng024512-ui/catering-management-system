import request from '../utils/request'

export function getSinglePageList(params) {
  return request.get('/single-pages', { params })
}

export function getSinglePageByKey(pageKey) {
  return request.get(`/single-pages/key/${pageKey}`)
}

export function addSinglePage(data) {
  return request.post('/single-pages', data)
}

export function updateSinglePage(id, data) {
  return request.put(`/single-pages/${id}`, data)
}

export function deleteSinglePage(id) {
  return request.delete(`/single-pages/${id}`)
}

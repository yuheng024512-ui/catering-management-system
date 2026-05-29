import request from '../utils/request'

export function getBaseDataList(params) {
  return request.get('/base-data', { params })
}

export function getBaseDataByType(dataType) {
  return request.get(`/base-data/type/${dataType}`)
}

export function addBaseData(data) {
  return request.post('/base-data', data)
}

export function updateBaseData(id, data) {
  return request.put(`/base-data/${id}`, data)
}

export function deleteBaseData(id) {
  return request.delete(`/base-data/${id}`)
}

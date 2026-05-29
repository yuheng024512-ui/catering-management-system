import request from '../utils/request'

export function getAnnouncementList(params) {
  return request.get('/announcements', { params })
}

export function addAnnouncement(data) {
  return request.post('/announcements', data)
}

export function updateAnnouncement(id, data) {
  return request.put(`/announcements/${id}`, data)
}

export function deleteAnnouncement(id) {
  return request.delete(`/announcements/${id}`)
}

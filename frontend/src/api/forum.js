import request from '../utils/request'

export function getForumPostList(params) {
  return request.get('/forum-posts', { params })
}

export function addForumPost(data) {
  return request.post('/forum-posts', data)
}

export function updateForumPost(id, data) {
  return request.put(`/forum-posts/${id}`, data)
}

export function deleteForumPost(id) {
  return request.delete(`/forum-posts/${id}`)
}

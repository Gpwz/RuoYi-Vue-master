import request from '@/utils/request'

// 查询读者信息（关联用户体系）列表
export function listReader(query) {
  return request({
    url: '/bms/reader/list',
    method: 'get',
    params: query
  })
}

// 查询读者信息（关联用户体系）详细
export function getReader(rdId) {
  return request({
    url: '/bms/reader/' + rdId,
    method: 'get'
  })
}

// 新增读者信息（关联用户体系）
export function addReader(data) {
  return request({
    url: '/bms/reader',
    method: 'post',
    data: data
  })
}

// 修改读者信息（关联用户体系）
export function updateReader(data) {
  return request({
    url: '/bms/reader',
    method: 'put',
    data: data
  })
}

// 删除读者信息（关联用户体系）
export function delReader(rdId) {
  return request({
    url: '/bms/reader/' + rdId,
    method: 'delete'
  })
}

import request from '@/utils/request'

// 查询图书列表
export function listBook(query) {
  return request({
    url: '/bms/book/list',
    method: 'get',
    params: query
  })
}

// 查询图书详情
export function getBook(bkId) {
  return request({
    url: '/bms/book/' + bkId,
    method: 'get'
  })
}

// 新增图书
export function addBook(data) {
  return request({
    url: '/bms/book',
    method: 'post',
    data: data
  })
}

// 修改图书
export function updateBook(data) {
  return request({
    url: '/bms/book',
    method: 'put',
    data: data
  })
}

export function delBook(bkIds) {
  return request({
    url: '/bms/book',
    method: 'delete',
    data: bkIds
  })
}

// 导出图书
export function exportBook(query) {
  return request({
    url: '/bms/book/export',
    method: 'get',
    params: query,
    responseType: 'blob' // 必须设置为blob，否则无法下载Excel
  })
}

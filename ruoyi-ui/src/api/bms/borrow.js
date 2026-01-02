import request from '@/utils/request'

// 查询预约列表
export function listReserve(query) {
  return request({
    url: '/bms/borrow/list',
    method: 'get',
    params: query
  })
}

// 审核预约
export function auditReserve(data) {
  return request({
    url: '/bms/borrow/audit',
    method: 'post',
    params: data
  })
}



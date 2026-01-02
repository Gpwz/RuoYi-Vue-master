import request from '@/utils/request'

// 提交借书预约
export function submitBorrow(data) {
  return request({
    url: '/bms/appointment/borrow',
    method: 'post',
    data: data
  })
}

// 提交还书预约
export function submitReturn(data) {
  return request({
    url: '/bms/appointment/return',
    method: 'post',
    data: data
  })
}

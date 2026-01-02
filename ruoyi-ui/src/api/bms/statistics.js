import request from '@/utils/request'

export function getBookStat() {
  return request({
    url: '/bms/statistics/book',
    method: 'get'
  })
}

export function getBorrowStat(query) {
  return request({
    url: '/bms/statistics/borrow',
    method: 'get',
    params: query
  })
}


export function getPeriodStat() {
  return request({
    url: '/bms/statistics/period',
    method: 'get'
  })
}


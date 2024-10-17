import request from '@/utils/request'

export function delImg(img) {
  return request({
    url: "/minio/delImg?img=" + img,
    method: "delete"
  })
}
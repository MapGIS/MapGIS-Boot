import axios from 'axios'
import storage from 'store'
import { ACCESS_TOKEN } from '@/store/mutation-types'

const mimeMap = {
  xlsx: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
  zip: 'application/zip'
}

const baseUrl = `${window._CONFIG['apiPathManagerPrefix']}`
export function downLoadZip(str, filename) {
  var url = baseUrl + str
  axios({
    method: 'get',
    url: url,
    responseType: 'blob',
    headers: { Authorization: 'Bearer ' + storage.get(ACCESS_TOKEN) }
  }).then(res => {
    resolveBlob(res, mimeMap.zip)
  })
}
/**
 * 解析blob响应内容并下载
 * @param {*} res blob响应内容
 * @param {String} mimeType MIME类型
 */
export function resolveBlob(res, mimeType) {
  const aLink = document.createElement('a')
  var blob = new Blob([res.data], { type: mimeType })
  // //从response的headers中获取filename, 后端response.setHeader("Content-disposition", "attachment; filename=xyz.docx") 设置的文件名;
  var patt = new RegExp('filename=([^;]+\\.[^\\.;]+);*')
  var contentDisposition = decodeURI(res.headers['content-disposition'])
  var result = patt.exec(contentDisposition)
  var fileName = result[1]
  fileName = fileName.replace(/"/g, '')
  const blobURL = URL.createObjectURL(blob)
  aLink.style.display = 'none'
  aLink.href = blobURL
  aLink.setAttribute('download', fileName) // 设置下载文件名称
  document.body.appendChild(aLink)
  aLink.click()
  URL.revokeObjectURL(blobURL) // 清除引用
  document.body.removeChild(aLink)
}

/**
 * 下载文件
 * @param url 下载地址
 * @param filename 文件名称
 */
export function downloadBlobFile(url, filename) {
  axios({
    method: 'get',
    url,
    responseType: 'blob',
    headers: { Authorization: 'Bearer ' + storage.get(ACCESS_TOKEN) }
  }).then(res => {
    resolveBlobFile(res, filename)
  })
}

/**
 * 解析blob响应内容并下载
 * @param res blob响应内容
 * @param fileName 文件名称
 */
export function resolveBlobFile(res, fileName) {
  const blob = res.data
  const link = document.createElement('a')
  var binaryData = []
  binaryData.push(blob)
  const blobURL = URL.createObjectURL(new Blob(binaryData))
  link.href = blobURL
  link.download = fileName
  document.body.appendChild(link)
  link.click()
  window.setTimeout(function () {
    URL.revokeObjectURL(blobURL)
    document.body.removeChild(link)
  }, 0)
}

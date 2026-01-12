/**
 * @param {string} path
 * @returns {Boolean}
 */
export function isExternal(path) {
  return /^(https?:|mailto:|tel:)/.test(path)
}

/**
 * @param {string} str
 * @returns {Boolean}
 */
export function validUsername(str) {
  const validMap = ['admin', 'editor']
  return validMap.indexOf(str.trim()) >= 0
}

/**
 * @param {string} url
 * @returns {Boolean}
 */
export function validURL(url) {
  // 定义正则表达式
  const urlPattern = new RegExp(
    '^(https?://)' + // HTTP 或 HTTPS
      '(?:' + // 开始非捕获组
      '(?:[A-Z0-9](?:[A-Z0-9-]{0,61}[A-Z0-9])?\\.)+[A-Z]{2,6}\\.?' + // 域名
      '|(?:\\d{1,3}\\.){3}\\d{1,3}' + // IP 地址
      '|localhost' + // 本地地址
      ')' + // 结束非捕获组
      '(?::\\d+)?' + // 可选端口
      '(?:/?|[/?]\\S+)$', // 可选路径
    'i' // 忽略大小写
  )
  // const reg = /^([hH][tT]{2}[pP]|[hH][tT]{2}[pP][sS]):\/\/[\S]+$/
  return urlPattern.test(url)
}

/**
 * @param {string} str
 * @returns {Boolean}
 */
export function validLowerCase(str) {
  const reg = /^[a-z]+$/
  return reg.test(str)
}

/**
 * @param {string} str
 * @returns {Boolean}
 */
export function validUpperCase(str) {
  const reg = /^[A-Z]+$/
  return reg.test(str)
}

/**
 * @param {string} str
 * @returns {Boolean}
 */
export function validAlphabets(str) {
  const reg = /^[A-Za-z]+$/
  return reg.test(str)
}

/**
 * @param {string} email
 * @returns {Boolean}
 */
export function validEmail(email) {
  const reg =
    /^(([^<>()[\]\\.,;:\s@"]+(\.[^<>()[\]\\.,;:\s@"]+)*)|(".+"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/
  return reg.test(email)
}

/**
 * @param {string} str
 * @returns {Boolean}
 */
export function isString(str) {
  if (typeof str === 'string' || str instanceof String) {
    return true
  }
  return false
}

/**
 * @param {Array} arg
 * @returns {Boolean}
 */
export function isArray(arg) {
  if (typeof Array.isArray === 'undefined') {
    return Object.prototype.toString.call(arg) === '[object Array]'
  }
  return Array.isArray(arg)
}

/**
 * 验证IP地址格式（支持标准IP和localhost）
 * @param {string} ip
 * @returns {Boolean}
 */
export function validIP(ip) {
  const ipRegex = /^(((2(5[0-5]|[0-4]\d))|[0-1]?\d{1,2})(\.((2(5[0-5]|[0-4]\d))|[0-1]?\d{1,2})){3})|localhost$/
  return ipRegex.test(ip)
}

/**
 * 验证Referer URL格式
 * @param {string} url
 * @returns {Boolean}
 */
export function validReferer(url) {
  const urlRegex =
    /^https?:\/\/(www\.)?[-a-zA-Z0-9@:%._+~#=]{1,256}\.[a-zA-Z0-9()]{1,6}\b([-a-zA-Z0-9()@:%_+.~#?&/=]*)$/
  return urlRegex.test(url)
}

/**
 * 验证多个IP地址（用逗号分割）
 * @param {string} ipString
 * @returns {Boolean}
 */
export function validMultipleIP(ipString) {
  if (!ipString || !ipString.trim()) {
    return false
  }

  const ips = ipString
    .split(',')
    .map(ip => ip.trim())
    .filter(ip => ip.length > 0)

  if (ips.length === 0) {
    return false
  }

  return ips.every(ip => validIP(ip))
}

/**
 * 验证多个Referer URL（用逗号分割）
 * @param {string} refererString
 * @returns {Boolean}
 */
export function validMultipleReferer(refererString) {
  if (!refererString || !refererString.trim()) {
    return false
  }

  const referers = refererString
    .split(',')
    .map(ref => ref.trim())
    .filter(ref => ref.length > 0)

  if (referers.length === 0) {
    return false
  }

  return referers.every(referer => validReferer(referer))
}

export const setDocumentTitle = function (title) {
  document.title = title
}

export const setFavicon = function (icon) {
  let favicon = document.querySelector('link[rel="icon"]')
  // console.log('app', favicon)
  if (favicon !== null) {
    favicon.href = icon
  } else {
    favicon = document.createElement('link')
    favicon.rel = 'icon'
    favicon.href = icon
    document.head.appendChild(favicon)
  }
}

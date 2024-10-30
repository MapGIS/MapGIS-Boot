<template>
  <keep-alive :include="this.cachedViews">
    <div style="height: calc(100vh - 96px)" v-show="$route.path === path">
      <iframe :id="iframeId" style="width: 100%; height: 100%; display: block" :src="src" frameborder="no"></iframe>
    </div>
  </keep-alive>
</template>

<script>
export default {
  name: 'InnerLink',
  data() {
    return {
      loading: false
    }
  },
  computed: {
    cachedViews() {
      return this.$store.state.tagsView.cachedViews
    },
    path() {
      return this.$route.path
    },
    iframeId() {
      return 'iframe' + this.path
    },
    src() {
      return this.iframeUrl(this.$route.meta.link, '')
    }
  },
  created() {
    this.$route.meta.hiddenFooter = true
  },
  methods: {
    iframeUrl(url, query) {
      if (Object.keys(query).length > 0) {
        const params = Object.keys(query)
          .map(key => key + '=' + query[key])
          .join('&')
        return url + '?' + params
      }
      return url
    }
  }
}
</script>

<template>
  <page-header-wrapper>
    <a-card :bordered="false" :bodyStyle="{ padding: '12px 24px 24px' }">
      <a-tabs v-model="activeName" @change="handleTabChange">
        <a-tab-pane
          :tab="$t('security.accessControl.service.token')"
          key="tokenManager"
          v-hasPermi="['system:serviceToken:list']"
        >
          <token-manager />
        </a-tab-pane>
      </a-tabs>
    </a-card>
  </page-header-wrapper>
</template>

<script>
import TokenManager from './TokenManager'

export default {
  name: 'Token',
  components: { TokenManager },
  data() {
    return {
      activeName: 'tokenManager'
    }
  },
  watch: {
    // 监听变化
    '$route.query.activeName': {
      deep: true,
      immediate: true,
      handler(activeName) {
        if (activeName === undefined && !['tokenManager'].includes(activeName)) {
          return
        }
        this.handleTabChange(activeName)
      }
    }
  },
  methods: {
    handleTabChange(tab, event) {
      this.activeName = tab
      this.$router.push({
        path: '/security/accessControl',
        query: {
          activeName: tab
        }
      })
    }
  }
}
</script>

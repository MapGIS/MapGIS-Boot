<template>
  <page-header-wrapper v-if="configLoaded">
    <a-card :bordered="false" :bodyStyle="{ padding: '12px 24px 24px' }" v-if="enabledCheck">
      <a-tabs v-model="activeName" @change="handleTabChange">
        <a-tab-pane tab="用户管理" key="userManager">
          <user-manager v-if="activeName === 'userManager'" />
        </a-tab-pane>
        <a-tab-pane tab="用户审核" key="userCheck">
          <user-check v-if="activeName === 'userCheck'" />
        </a-tab-pane>
      </a-tabs>
    </a-card>
    <user-manager v-else style="padding: 24px" />
  </page-header-wrapper>
</template>

<script>
import { getConfigByKey } from '@/api/system/config'
import UserManager from './UserManager.vue'
import UserCheck from './UserCheck.vue'

export default {
  name: 'User',
  components: { UserManager, UserCheck },
  data() {
    return {
      activeName: 'userManager',
      configLoaded: false,
      enabledCheck: false
    }
  },
  watch: {
    // 监听变化
    '$route.query.activeName': {
      deep: true,
      immediate: true,
      handler(activeName) {
        if (activeName === undefined && !['userManager', 'userCheck'].includes(activeName)) {
          return
        }
        this.handleTabChange(activeName)
      }
    }
  },
  async mounted() {
    const configInfoResult = await getConfigByKey('security.register')
    const configInfo = configInfoResult.data

    if (configInfo) {
      const { enabledCheck } = JSON.parse(configInfo.configValue || '{}')

      if (enabledCheck) {
        this.enabledCheck = enabledCheck
      }
    }

    this.configLoaded = true
  },
  methods: {
    handleTabChange(tab, event) {
      this.activeName = tab
      this.$router.push({
        path: '/security/user',
        query: {
          activeName: tab
        }
      })
    }
  }
}
</script>

<style lang="less" scoped></style>

<template>
  <page-header-wrapper>
    <a-card :bordered="false" :bodyStyle="{ height: '100%' }" :style="{ height: '100%' }">
      <div class="security-settings-info-main" :class="{ mobile: isMobile }">
        <div class="security-settings-info-left">
          <a-menu
            :mode="isMobile ? 'horizontal' : 'inline'"
            v-model="currentKey"
            :style="{ border: '0' }"
            type="inner"
            @click="handleMenuClick"
          >
            <a-menu-item v-for="item in configItems" :key="item.key">
              {{ item.title }}
            </a-menu-item>
          </a-menu>
        </div>
        <div class="security-settings-info-right">
          <keep-alive>
            <template v-for="item in configItems">
              <component :is="item.component" :key="item.key" v-if="currentKey.indexOf(item.key) > -1"></component>
            </template>
          </keep-alive>
        </div>
      </div>
    </a-card>
  </page-header-wrapper>
</template>

<script>
import { baseMixin } from '@/store/app-mixin'
import InitPasswordConfig from './InitPasswordConfig'
import RegisterUserConfig from './RegisterUserConfig'
import PasswordProtectedConfig from './PasswordProtectedConfig'
import UserLoginConfig from './UserLoginConfig.vue'
import EmailConfig from './EmailConfig'

export default {
  name: 'SecurityConfig',
  components: {
    InitPasswordConfig,
    RegisterUserConfig,
    PasswordProtectedConfig,
    UserLoginConfig,
    EmailConfig
  },
  mixins: [baseMixin],
  data() {
    return {
      currentKey: ['passwordProtected']
    }
  },
  computed: {
    configItems() {
      return [
        {
          title: this.$t('security.config.sk.security.config'),
          key: 'passwordProtected',
          component: 'PasswordProtectedConfig'
        },
        {
          title: this.$t('security.config.init.sk.config'),
          key: 'initPassword',
          component: 'InitPasswordConfig'
        },
        {
          title: this.$t('security.config.user.register.config'),
          key: 'registerUser',
          component: 'RegisterUserConfig',
          enabled: true
        },
        { title: this.$t('security.config.user.login.config'), key: 'userLogin', component: 'UserLoginConfig' },
        { title: this.$t('security.config.email.config'), key: 'email', component: 'EmailConfig' }
      ].filter(item => {
        return !(item.enabled !== undefined && item.enabled === false)
      })
    },
    currentTitle() {
      const currnetConfig = this.configItems.find(config => {
        return this.currentKey.indexOf(config.key) > -1
      })
      return currnetConfig.title
    }
  },
  watch: {
    // 监听变化
    '$route.query.activeName': {
      deep: true,
      immediate: true,
      handler(activeName) {
        if (
          activeName === undefined &&
          !['passwordProtected', 'initPassword', 'registerUser', 'userLogin', 'email'].includes(activeName)
        ) {
          return
        }
        this.handleMenuClick({ key: activeName })
      }
    }
  },
  methods: {
    handleMenuClick({ key }) {
      this.currentKey = [key]
      this.$router.push({
        path: '/security/securityConfig',
        query: {
          activeName: key
        }
      })
    }
  }
}
</script>

<style lang="less" scoped>
.security-settings-info-main {
  width: 100%;
  display: flex;
  height: 100%;
  overflow: auto;

  &.mobile {
    display: block;

    .security-settings-info-left {
      border-right: unset;
      border-bottom: 1px solid @border-color;
      width: 100%;
      height: 50px;
    }
    .security-settings-info-right {
      padding: 20px 40px;
    }
  }

  .security-settings-info-left {
    border-right: 1px solid @border-color;
    width: 224px;
  }

  .security-settings-info-right {
    flex: 1 1;
    padding: 8px 40px;

    .security-settings-info-view {
      padding-top: 12px;
    }
  }
}
</style>

<template>
  <div :class="wrpCls">
    <a-space size="0">
      <multi-tenant-switch
        v-if="showMultiTenantSwitch && userInfo.userId === 1"
        :class="prefixCls"
        @change="handleSwitchChange"
      />
      <screenfull :class="prefixCls" />
      <notice-icon v-if="showNotice" v-hasPermi="['system:notice:list']" :class="prefixCls" />
      <select-lang v-if="supportInternationalization" :class="prefixCls" style="vertical-align: middle" />
      <avatar-dropdown :menu="showMenu" :current-user="currentUser" :class="prefixCls" />
    </a-space>
  </div>
</template>

<script>
import AvatarDropdown from './AvatarDropdown'
import NoticeIcon from '@/components/NoticeIcon'
import Screenfull from '@/components/Screenfull'
import SelectLang from '@/components/SelectLang'
import MultiTenantSwitch from '@/components/MultiTenantSwitch'
import { mapGetters } from 'vuex'

export default {
  name: 'RightContent',
  components: {
    AvatarDropdown,
    NoticeIcon,
    Screenfull,
    SelectLang,
    MultiTenantSwitch
  },
  props: {
    prefixCls: {
      type: String,
      default: 'ant-pro-global-header-index-action'
    },
    isMobile: {
      type: Boolean,
      default: () => false
    },
    topMenu: {
      type: Boolean,
      required: true
    },
    theme: {
      type: String,
      required: true
    }
  },
  data() {
    return {
      showMenu: true,
      currentUser: {},
      showNotice: true,
      showMultiTenantSwitch: false
    }
  },
  computed: {
    wrpCls() {
      return {
        'ant-pro-global-header-index-right': true,
        [`ant-pro-global-header-index-${this.isMobile || !this.topMenu ? 'light' : this.theme}`]: true
      }
    },
    supportInternationalization() {
      return window._CONFIG['supportInternationalization '] === 'true'
    },
    ...mapGetters(['userInfo'])
  },
  mounted() {
    setTimeout(() => {
      this.currentUser = {
        name: 'MapGIS'
      }
    }, 1500)
  },
  methods: {
    handleSwitchChange(switched) {
      this.showMenu = !switched
    }
  }
}
</script>

<template>
  <div :class="prefixCls" :style="{ width: barWidth, transition: '0.3s all' }">
    <div style="float: left">
      <slot name="extra">{{ extra }}</slot>
    </div>
    <div style="float: right">
      <slot></slot>
    </div>
    <div style="display: flex; justify-content: center; align-items: center">
      <slot name="center"></slot>
    </div>
  </div>
</template>

<script>
export default {
  name: 'FooterToolBar',
  props: {
    prefixCls: {
      type: String,
      default: 'ant-pro-footer-toolbar'
    },
    collapsed: {
      type: Boolean,
      default: false
    },
    isMobile: {
      type: Boolean,
      default: false
    },
    siderWidth: {
      type: Number,
      default: undefined
    },
    extra: {
      type: [String, Object],
      default: ''
    },
    layout: {
      type: String,
      default: 'sidemenu'
    }
  },
  computed: {
    barWidth() {
      if (this.isMobile) return undefined
      else {
        if (this.layout === 'sidemenu') {
          return `calc(100% - ${this.collapsed ? 48 : this.siderWidth || 240}px)`
        } else {
          return '100%'
        }
      }
    }
  }
}
</script>

<style lang="less" scoped></style>

<template>
  <div id="userLayout" :class="['user-layout-wrapper', isMobile && 'mobile']">
    <div class="container" :style="{ backgroundImage: backgourndImageUrl }">
      <div class="user-layout-lang">
        <select-lang v-if="supportInternationalization" class="select-lang-trigger" />
      </div>
      <div class="user-layout-content">
        <div class="top">
          <div class="header">
            <a href="/">
              <template v-if="defaultLogoAndTitle">
                <img :src="logoImageUrl" class="default-logo" alt="logo" />
                <img :src="titleImageUrl" class="default-title" alt="title" />
              </template>
              <template v-else>
                <div style="display: inline-block" class="logo">
                  <img v-if="logo" :src="logo" alt="logo" />
                </div>
                <span class="title">{{ title }}</span>
              </template>
            </a>
          </div>
          <div class="desc"></div>
        </div>
        <router-view />
      </div>
      <div class="footer" v-if="!hideFooter">
        <div class="copyright">{{ fullCopyright }}</div>
      </div>
    </div>
  </div>
</template>

<script>
import { deviceMixin } from '@/store/device-mixin'
import { serverMixin } from '@/store/server-mixin'
import { baseMixin } from '@/store/app-mixin'
import SelectLang from '@/components/SelectLang'
import { updateTheme } from '@/components/SettingDrawer/settingConfig'

export default {
  name: 'UserLayout',
  mixins: [deviceMixin, serverMixin, baseMixin],
  components: {
    SelectLang
  },
  data() {
    return {}
  },
  computed: {
    backgourndImageUrl() {
      // eslint-disable-next-line camelcase, no-undef
      return `url('${__webpack_public_path__}login-bg.png')`
    },
    supportInternationalization() {
      return window._CONFIG['supportInternationalization '] === 'true'
    },
    logoImageUrl() {
      // eslint-disable-next-line camelcase, no-undef
      return `${__webpack_public_path__}logo.svg`
    },
    titleImageUrl() {
      // eslint-disable-next-line camelcase, no-undef
      return `${__webpack_public_path__}title.svg`
    }
  },
  mounted() {
    document.body.classList.add('userLayout')

    updateTheme(this.navTheme, this.primaryColor)
  },
  beforeDestroy() {
    document.body.classList.remove('userLayout')
  }
}
</script>

<style lang="less" scoped>
#userLayout.user-layout-wrapper {
  height: 100%;

  &.mobile {
    .container {
      .main {
        max-width: 368px;
        width: 98%;
      }
    }
  }

  .container {
    width: 100%;
    min-height: 100%;
    background-repeat: no-repeat;
    background-position-x: center;
    background-size: cover;
    position: relative;

    .user-layout-lang {
      width: 100%;
      height: 40px;
      line-height: 44px;
      text-align: right;

      .select-lang-trigger {
        cursor: pointer;
        padding: 12px;
        margin-right: 24px;
        display: inline-flex;
        align-items: center;
        justify-content: center;
        font-size: 18px;
        vertical-align: middle;
      }
    }

    a {
      text-decoration: none;
    }

    .user-layout-content {
      position: absolute;
      transform: translate(-50%, -50%);
      top: 50%;
      left: 50%;

      .top {
        text-align: center;

        .header {
          height: 44px;
          line-height: 44px;

          .badge {
            position: absolute;
            display: inline-block;
            line-height: 1;
            vertical-align: middle;
            margin-left: -12px;
            margin-top: -10px;
            opacity: 0.8;
          }

          .logo {
            vertical-align: top;
            img {
              height: 44px;
              vertical-align: top;
              margin-right: 16px;
              border-style: none;
            }
          }

          .title {
            font-size: 33px;
            color: @heading-color;
            font-family: Avenir, 'Helvetica Neue', Arial, Helvetica, sans-serif;
            font-weight: 600;
            position: relative;
            top: 2px;
          }

          .default-logo {
            height: 50px;
            margin-right: 16px;
          }

          .default-title {
            height: 50px;
            position: relative;
          }
        }
        .desc {
          font-size: 14px;
          color: @text-color;
          margin-top: 12px;
          margin-bottom: 40px;
        }
      }

      .main {
        min-width: 260px;
        width: 368px;
        margin: 0 auto;
      }
    }

    .footer {
      position: absolute;
      width: 100%;
      bottom: 0;
      padding: 0 16px;
      margin: 48px 0 24px;
      text-align: center;

      .links {
        margin-bottom: 8px;
        font-size: 14px;
        a {
          color: @text-color;
          transition: all 0.3s;
          &:not(:last-child) {
            margin-right: 40px;
          }
        }
      }
      .copyright {
        color: @text-color;
        font-size: 14px;
      }
    }
  }
}
</style>

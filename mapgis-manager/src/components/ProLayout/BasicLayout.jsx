import './BasicLayout.less'

import PropTypes from 'ant-design-vue/es/_util/vue-types'

import 'ant-design-vue/es/layout/style'
import Layout from 'ant-design-vue/es/layout'

import { ContainerQuery } from 'vue-container-query'
import { SiderMenuWrapper } from './components'
import { getComponentFromProp, isFun } from './utils/util'
import { SiderMenuProps } from './components/SiderMenu'
import HeaderView, { HeaderViewProps } from './Header'
import WrapContent from './WrapContent'
import ConfigProvider from './components/ConfigProvider'
import PageHeaderWrapper from './components/PageHeaderWrapper'
import CenterMenu from './components/CenterMenu'

export const BasicLayoutProps = {
  ...SiderMenuProps,
  ...HeaderViewProps,
  contentWidth: PropTypes.oneOf(['Fluid', 'Fixed']).def('Fluid'),
  // contentWidth: PropTypes.oneOfType([PropTypes.string, PropTypes.bool]).def('Fluid'),
  locale: PropTypes.oneOfType([PropTypes.string, PropTypes.bool]).def('en-US'),
  breadcrumbRender: PropTypes.func,
  disableMobile: PropTypes.bool.def(false),
  mediaQuery: PropTypes.object.def({}),
  handleMediaQuery: PropTypes.func,
  footerRender: PropTypes.oneOfType([PropTypes.func, PropTypes.bool]).def(undefined),
  hideBreadcrumb: PropTypes.bool
}

const MediaQueryEnum = {
  'screen-xs': {
    maxWidth: 575
  },
  'screen-sm': {
    minWidth: 576,
    maxWidth: 767
  },
  'screen-md': {
    minWidth: 768,
    maxWidth: 991
  },
  'screen-lg': {
    minWidth: 992,
    maxWidth: 1199
  },
  'screen-xl': {
    minWidth: 1200,
    maxWidth: 1599
  },
  'screen-xxl': {
    minWidth: 1600
  }
}

const getCurrentMenus = (layout, isMobile, menus, route) => {
  if (layout !== 'mixmenu' || isMobile) {
    if (layout === 'mixmenu-center') {
      const firstMenus = []

      menus.forEach(item => {
        firstMenus.push({ ...item, children: null })
      })
      return firstMenus
    }
    return menus
  }

  const pathName = route.matched[1].name
  let secondMenus = []
  menus.forEach(item => {
    if (pathName) {
      !item.hidden && item.name === pathName && (secondMenus = item.children)
    } else {
      !item.hidden && (secondMenus = item.children)
    }
  })
  return secondMenus
}

const getRealSiderWidth = (layout, isMobile, menus, route, siderWidth) => {
  const currentMenus = getCurrentMenus(layout, isMobile, menus, route)

  return currentMenus && currentMenus.length > 0 ? siderWidth : 0
}

const getPaddingLeft = (hasLeftPadding, collapsed = undefined, siderWidth) => {
  if (hasLeftPadding) {
    return collapsed ? 48 : siderWidth
  }
  return 0
}

const headerRender = (h, props) => {
  if (props.headerRender === false) {
    return null
  }
  return <HeaderView {...{ props }} />
}

const defaultI18nRender = key => key

const BasicLayout = {
  name: 'BasicLayout',
  functional: true,
  props: BasicLayoutProps,
  render(h, content) {
    const { props, children } = content
    const {
      layout,
      // theme,
      isMobile,
      collapsed,
      menus,
      mediaQuery,
      handleMediaQuery,
      handleCollapse,
      siderWidth,
      fixSiderbar,
      i18nRender = defaultI18nRender
    } = props

    const realSiderWidth = getRealSiderWidth(layout, isMobile, menus, content.parent.$route, siderWidth)

    const footerRender = getComponentFromProp(content, 'footerRender')
    const rightContentRender = getComponentFromProp(content, 'rightContentRender')
    const collapsedButtonRender = getComponentFromProp(content, 'collapsedButtonRender')
    const menuHeaderRender = getComponentFromProp(content, 'menuHeaderRender')
    const breadcrumbRender = getComponentFromProp(content, 'breadcrumbRender')
    const headerContentRender = getComponentFromProp(content, 'headerContentRender')
    const menuRender = getComponentFromProp(content, 'menuRender')
    const hideBreadcrumb = getComponentFromProp(content, 'hideBreadcrumb')

    const isTopMenu = layout === 'topmenu' || layout === 'mixmenu-center'
    const hasSiderMenu = !isTopMenu
    // If it is a fix menu, calculate padding
    // don't need padding in phone mode
    const hasLeftPadding = fixSiderbar && !isTopMenu && !isMobile
    const cdProps = {
      ...props,
      hasSiderMenu,
      footerRender,
      menuHeaderRender,
      rightContentRender,
      collapsedButtonRender,
      breadcrumbRender,
      headerContentRender,
      menuRender
    }

    return (
      <ConfigProvider
        i18nRender={i18nRender}
        contentWidth={props.contentWidth}
        breadcrumbRender={breadcrumbRender}
        hideBreadcrumb={hideBreadcrumb}
      >
        <ContainerQuery query={MediaQueryEnum} onChange={handleMediaQuery}>
          <Layout
            class={{
              'ant-pro-basicLayout': true,
              'ant-pro-topmenu': isTopMenu,
              ...mediaQuery
            }}
          >
            {(layout !== 'mixmenu-center' || isMobile) && (
              <SiderMenuWrapper {...{ props: cdProps }} collapsed={collapsed} onCollapse={handleCollapse} />
            )}

            <Layout
              class={[layout]}
              style={{
                paddingLeft: hasSiderMenu
                  ? `${getPaddingLeft(!!hasLeftPadding, collapsed, realSiderWidth)}px`
                  : undefined,
                minHeight: '100vh'
              }}
            >
              {headerRender(h, {
                ...cdProps,
                mode: 'horizontal'
              })}
              <WrapContent class="ant-pro-basicLayout-content" contentWidth={props.contentWidth}>
                {layout === 'mixmenu-center' && <CenterMenu {...{ props: props }} />}
                {children}
              </WrapContent>
              {(footerRender !== false && <div>{(isFun(footerRender) && footerRender(h)) || footerRender}</div>) ||
                null}
            </Layout>
          </Layout>
        </ContainerQuery>
      </ConfigProvider>
    )
  }
}

BasicLayout.install = function (Vue) {
  Vue.component(PageHeaderWrapper.name, PageHeaderWrapper)
  Vue.component('PageContainer', PageHeaderWrapper)
  Vue.component('ProLayout', BasicLayout)
}

export default BasicLayout

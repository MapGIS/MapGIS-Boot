// eslint-disable-next-line
import { UserLayout, BasicLayout } from '@/layouts'
/**
 * Note: 路由配置项
 *
 * hidden: true                     // 当设置 true 的时候该路由不会再侧边栏出现 如401，login等页面，或者如一些编辑页面/edit/1
 * redirect: noRedirect             // 当设置 noRedirect 的时候该路由在面包屑导航中不可被点击
 * name:'router-name'               // 设定路由的名字，一定要填写不然使用<keep-alive>时会出现各种问题,此名称与页面name一致
 * meta : {
    noCache: false                  // 如果设置为true，则不会被 <keep-alive> 缓存(默认 false)
    title: 'title'                  // 设置该路由在侧边栏和面包屑中展示的名字
    icon: 'svg-name'                // 设置该路由的图标
  }
 */
/**
 * 需在侧栏展示的，如需一级展示请参考总览实现
 * 需要注意为了缓存正常,所有父级需为RouteView
 */
export const staticMenuRouterMap = [
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: 'Index',
    meta: {
      title: '总览',
      noCache: false,
      icon: 'dashboard',
      hiddenHeaderContent: true
    }
  }
]

/**
 * 在侧栏不会显示
 * 其他非菜单的路由 hidden: true
 */
export const otherRouterMap = {
  path: '/',
  name: 'otherRouters',
  component: 'Layout',
  hidden: true,
  children: [
    {
      path: '/account/center',
      name: 'Center',
      component: 'AccountSettings',
      meta: { title: '个人中心', noCache: true },
      hidden: true
    },
    {
      path: '/monitor/job/log',
      name: 'JobLog',
      component: 'JobLog',
      meta: { title: '调度日志', noCache: true },
      permissions: ['monitor:job:list'],
      hidden: true
    },
    {
      path: '/security/role/authUser',
      name: 'AuthUser',
      component: 'AuthUser',
      meta: { title: '分配用户', noCache: true },
      permissions: ['system:role:edit'],
      hidden: true
    },
    {
      path: '/message/notice/form',
      name: 'NoticeForm',
      component: 'NoticeForm',
      meta: { title: '公告编辑', noCache: true },
      permissions: ['system:notice:edit'],
      hidden: true
    },
    {
      path: '/dev/gen/edit',
      name: 'GenEdit',
      component: 'GenEdit',
      meta: { title: '修改生成配置', noCache: true },
      permissions: ['tool:gen:edit'],
      hidden: true
    }
  ]
}

/**
 * 静态路由，不管登录与否都会注册
 * @type { *[] }
 */
export const constantRouterMap = [
  {
    path: '/user',
    component: UserLayout,
    redirect: '/user/login',
    hidden: true,
    children: [
      {
        path: 'login',
        name: 'login',
        meta: { title: '登录' },
        component: () => import(/* webpackChunkName: "user" */ '@/views/user/Login')
      },
      {
        path: 'register',
        name: 'register',
        meta: { title: '注册' },
        component: () => import(/* webpackChunkName: "user" */ '@/views/user/Register')
      }
    ]
  },
  {
    path: '/404',
    component: () => import(/* webpackChunkName: "fail" */ '@/views/exception/404')
  },
  {
    path: '/403',
    component: () => import(/* webpackChunkName: "fail" */ '@/views/exception/403')
  }
]

/**
 * 其他路由里面需要插入到父路由的路由表，可用于修改通过菜单管理配置的菜单的信息
 *
 * Note: 路由配置项
 *
 * path:                            // 需要跟otherRouterMap里面的保持一致，会从otherRouterMap里面移除并将信息附加到本配置中
 * parentPath:                      // 需要插入到的父路由的完整路径(/开头)
 * parentRedirectToThis: true       // 父路由是否重定向到本路由，如果为true，则重定向
 * hideChildrenInParentMenu: true   // 是否隐藏父菜单中所有子菜单，为true，则父菜单会以菜单项的形式存在，而不是菜单组
 */
export const otherInsertToParentRouterMap = []

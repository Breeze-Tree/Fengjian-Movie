import Vue from 'vue'
import Router from 'vue-router'

// in development-env not use lazy-loading, because lazy-loading too many pages will cause webpack hot update too slow. so only in production use lazy-loading;
// detail: https://panjiachen.github.io/vue-element-admin-site/#/lazy-loading

Vue.use(Router)

/* Layout */
import Layout from '../views/layout/Layout'

/**
* hidden: true                   if `hidden:true` will not show in the sidebar(default is false)
* alwaysShow: true               if set true, will always show the root menu, whatever its child routes length
*                                if not set alwaysShow, only more than one route under the children
*                                it will becomes nested mode, otherwise not show the root menu
* redirect: noredirect           if `redirect:noredirect` will no redirect in the breadcrumb
* name:'router-name'             the name is used by <keep-alive> (must set!!!)
* meta : {
    title: 'title'               the name show in submenu and breadcrumb (recommend set)
    icon: 'svg-name'             the icon show in the sidebar,
  }
**/
export const constantRouterMap = [
  { path: '/login', component: () => import('@/views/login/index'), hidden: true },
  { path: '/404', component: () => import('@/views/404'), hidden: true },

  // {
  //   path: '/',
  //   component: Layout,
  //   redirect: '/dashboard',
  //   name: '首页',
  //   hidden: true,
  //   children: [{
  //     path: 'dashboard',
  //     component: () => import('@/views/dashboard/index'),
  //     name: '首页',
  //   meta: { title: '首页', icon: 'dashboard' },
  //   }]
  // },

  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    name: '首页',
    meta: { title: '首页', icon: 'example' },
    hidden: false,
    children: [{
      path: '/dashboard',
      component: () => import('@/views/dashboard/index'),
      name: '首页',
    meta: { title: '首页', icon: 'example' },
    }]
  },
  {
    path: '/banner',
    component: Layout,
    redirect: '/banner/bannerlist',
    name: '轮播图管理',
    meta: { title: '轮播图管理', icon: 'example' },
    children: [
      {
        path: 'bannerlist',
        name: '轮播图列表',
        component: () => import('@/views/movie/banner/bannerlist'),
        meta: { title: '轮播图列表', icon: 'table' }
      },
      {
        path: 'update',
        name: '添加轮播图信息',
        component: () => import('@/views/movie/banner/update'),
        meta: { title: '添加banner信息', icon: 'tree' }
      },
      {
        path: 'update/:id',
        name: 'EduBannerInfoEdit',
        component: () => import('@/views/movie/banner/update'),
        meta: { title: '编辑banner基本信息', noCache: true },
        hidden: true
      }
      // {
      //   path: 'chapter/:id',
      //   name: 'EduCourseChapterEdit',
      //   component: () => import('@/views/movie/movie_info/chapter'),
      //   meta: { title: '编辑课程大纲', noCache: true },
      //   hidden: true
      // },
      // {
      //   path: 'publish/:id',
      //   name: 'EduCoursePublishEdit',
      //   component: () => import('@/views/movie/movie_info/publish'),
      //   meta: { title: '发布课程', noCache: true },
      //   hidden: true
      // }
    ]
  },
    {
    path: '/movie_info',
    component: Layout,
    redirect: '/movie_info/list',
    name: '课程信息管理',
    meta: { title: '课程信息管理', icon: 'example' },
    children: [
      {
        path: 'list',
        name: '课程信息列表',
        component: () => import('@/views/movie/movie_info/list'),
        meta: { title: '课程列表', icon: 'table' }
      },
      {
        path: 'add2',
        name: '添加课程信息',
        component: () => import('@/views/movie/movie_info/add2'),
        meta: { title: '添加课程信息', icon: 'tree' }
      },
      {
              path: 'add/:id',
              name: 'EduCourseInfoEdit',
              component: () => import('@/views/movie/movie_info/add'),
              meta: { title: '修改课程信息', noCache: true },
              hidden: true
            },
            {
              path: 'chapter/:id',
              name: 'EduCourseChapterEdit',
              component: () => import('@/views/movie/movie_info/chapter'),
              meta: { title: '确认课程信息', noCache: true },
              hidden: true
            },
            {
              path: 'publish/:id',
              name: 'EduCoursePublishEdit',
              component: () => import('@/views/movie/movie_info/publish'),
              meta: { title: '发布课程', noCache: true },
              hidden: true
            }
    ]
  },
  {
    path: '/movie_user',
    component: Layout,
    redirect: '/movie_user/list',
    name: '用户信息管理',
    meta: { title: '用户信息管理', icon: 'example' },
    children: [
      {
        path: 'list',
        name: '用户列表',
        component: () => import('@/views/movie/movie_user/index'),
        meta: { title: '用户列表', icon: 'table' }
      },
      {
        path: 'save',
        name: '添加用户',
        component: () => import('@/views/movie/movie_user/form'),
        meta: { title: '添加用户', icon: 'tree' }
      },
      {
        path: 'edit/:id',
        name: '修改用户',
        component: () => import('@/views/movie/movie_user/form'),
        meta: { title: '修改用户', icon: 'tree' },
        hidden: true
      }
    ]
  },{
    path: '/sta',
    component: Layout,
    redirect: '/sta/create',
    name: '统计分析管理',
    meta: { title: '统计分析管理', icon: 'example' },
    children: [
      // {
      //   path: 'create',
      //   name: '生成数据',
      //   component: () => import('@/views/sta/create'),
      //   meta: { title: '生成数据', icon: 'table' }
      // },
      {
        path: 'show',
        name: '图表显示',
        component: () => import('@/views/sta/show'),
        meta: { title: '统计分析', icon: 'tree' }
      },
      {
        path: 'edit/:id',
        name: '修改用户',
        component: () => import('@/views/movie/movie_user/form'),
        meta: { title: '修改用户', icon: 'tree' },
        hidden: true
      }
    ]
  },
  // {
  //   component: Layout,
  //   name: '退出',
  //   meta: { title: '退出', icon: 'example' },
  //   component: () => import('@/views/movie/movie_classf/list'),
  //       meta: { title: '分类列表', icon: 'table' }

  // },


  {
    path: '',
    component: Layout,

    children: [
      {
        path: 'http://localhost:3000',
        name: '退出',
        // redirect: 'http://localhost:3000',
        meta: { title: '返回前端', icon: 'example', target: '_self'  }
      }
    ]
  },

  // {
  //   path: '',
  //   component: Layout,

  //   children: [
  //     {
  //       path: '',
  //       name: '退出',
  //       meta: { title: '退出', icon: 'form', target: '_self' }, // 新增 target: '_self' 属性
  //       beforeEnter(to, from, next) {
  //         window.location.href = 'http://localhost:3000'; // 使用 window.location.href 进行页面跳转
  //       }
  //     }
  //   ]
  // },
  // {
  //   path: '/nested',
  //   component: Layout,
  //  redirect: 'http://localhost:3000',
  //   name: 'Nested',
  //   meta: {
  //     title: 'Nested',
  //     icon: 'nested'
  //   },
  //   children: [
  //     {
  //       path: 'menu1',
  //       component: () => import('@/views/nested/menu1/menu1-1'), // Parent router-view
  //       name: 'Menu1',
  //       meta: { title: 'Menu1' },
  //       children: [
  //         // {
  //         //   path: 'menu1-1',
  //         //   component: () => import('@/views/nested/menu1/menu1-1'),
  //         //   name: 'Menu1-1',
  //         //   meta: { title: 'Menu1-1' }
  //         // },
  //         {
  //           path: 'menu1-2',
  //           component: () => import('@/views/nested/menu1/menu1-2'),
  //           name: 'Menu1-2',
  //           meta: { title: 'Menu1-2' },
  //           children: [
  //             {
  //               path: 'menu1-2-1',
  //               component: () => import('@/views/nested/menu1/menu1-2/menu1-2-1'),
  //               name: 'Menu1-2-1',
  //               meta: { title: 'Menu1-2-1' }
  //             },
  //             {
  //               path: 'menu1-2-2',
  //               component: () => import('@/views/nested/menu1/menu1-2/menu1-2-2'),
  //               name: 'Menu1-2-2',
  //               meta: { title: 'Menu1-2-2' }
  //             }
  //           ]
  //         },
  //         {
  //           path: 'menu1-3',
  //           component: () => import('@/views/nested/menu1/menu1-3'),
  //           name: 'Menu1-3',
  //           meta: { title: 'Menu1-3' }
  //         }
  //       ]
  //     },
  //     {
  //       path: 'menu2',
  //       component: () => import('@/views/nested/menu2/index'),
  //       meta: { title: 'menu2' }
  //     }
  //   ]
  // },

  // {
  //   path: 'external-link',
  //   component: Layout,
  //   children: [
  //     {
  //       path: 'https://panjiachen.github.io/vue-element-admin-site/#/',
  //       meta: { title: 'External Link', icon: 'link' }
  //     }
  //   ]
  // },

  { path: '*', redirect: '/404', hidden: true }
]

export default new Router({
  // mode: 'history', //后端支持可开
  scrollBehavior: () => ({ y: 0 }),
  routes: constantRouterMap
})

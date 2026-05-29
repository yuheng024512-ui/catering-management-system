import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/login/Login.vue')
  },
  {
    path: '/portal',
    component: () => import('../layout/UserLayout.vue'),
    children: [
      {
        path: '',
        redirect: '/portal/home'
      },
      {
        path: 'home',
        name: 'PortalHome',
        component: () => import('../views/portal/HomePage.vue')
      },
      {
        path: 'dishes',
        name: 'PortalDishes',
        component: () => import('../views/portal/DishList.vue')
      },
      {
        path: 'dishes/:id',
        name: 'PortalDishDetail',
        component: () => import('../views/portal/DishDetail.vue')
      },
      {
        path: 'forum',
        name: 'PortalForum',
        component: () => import('../views/portal/ForumPage.vue')
      },
      {
        path: 'announcements',
        name: 'PortalAnnouncements',
        component: () => import('../views/portal/AnnouncementPage.vue')
      },
      {
        path: 'hotel-intro',
        name: 'PortalHotelIntro',
        component: () => import('../views/portal/HotelIntro.vue')
      },
      {
        path: 'contact',
        name: 'PortalContact',
        component: () => import('../views/portal/ContactUs.vue')
      },
      {
        path: 'personal',
        name: 'PortalPersonal',
        component: () => import('../views/portal/PersonalCenter.vue'),
        meta: { requiresAuth: true },
        children: [
          {
            path: '',
            redirect: '/portal/personal/profile'
          },
          {
            path: 'profile',
            name: 'PersonalProfile',
            component: () => import('../views/portal/personal/Profile.vue')
          },
          {
            path: 'favorites',
            name: 'PersonalFavorites',
            component: () => import('../views/portal/personal/Favorites.vue')
          },
          {
            path: 'orders',
            name: 'PersonalOrders',
            component: () => import('../views/portal/personal/Orders.vue')
          }
        ]
      }
    ]
  },
  {
    path: '/',
    component: () => import('../layout/MainLayout.vue'),
    redirect: '/dashboard',
    meta: { requiresAuth: true },
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('../views/dashboard/Dashboard.vue'),
        meta: { title: '首页' }
      },
      {
        path: 'profile',
        name: 'Profile',
        component: () => import('../views/profile/Profile.vue'),
        meta: { title: '个人中心' }
      },
      {
        path: 'admin',
        name: 'AdminList',
        component: () => import('../views/admin/AdminList.vue'),
        meta: { title: '管理员管理', roles: [1] }
      },
      {
        path: 'dish',
        name: 'DishList',
        component: () => import('../views/dish/DishList.vue'),
        meta: { title: '菜品管理' }
      },
      {
        path: 'dish-comment',
        name: 'DishComment',
        component: () => import('../views/dish/DishComment.vue'),
        meta: { title: '菜品评价' }
      },
      {
        path: 'dish-favorite',
        name: 'DishFavorite',
        component: () => import('../views/dish/DishFavorite.vue'),
        meta: { title: '菜品收藏' }
      },
      {
        path: 'dish-order',
        name: 'DishOrder',
        component: () => import('../views/dish/DishOrder.vue'),
        meta: { title: '菜品订单' }
      },
      {
        path: 'supplier',
        name: 'SupplierList',
        component: () => import('../views/supplier/SupplierList.vue'),
        meta: { title: '供应商管理' }
      },
      {
        path: 'announcement',
        name: 'AnnouncementList',
        component: () => import('../views/announcement/AnnouncementList.vue'),
        meta: { title: '公告信息管理' }
      },
      {
        path: 'forum',
        name: 'ForumList',
        component: () => import('../views/forum/ForumList.vue'),
        meta: { title: '论坛管理' }
      },
      {
        path: 'carousel',
        name: 'CarouselList',
        component: () => import('../views/carousel/CarouselList.vue'),
        meta: { title: '轮播图信息' }
      },
      {
        path: 'single-page',
        name: 'SinglePageList',
        component: () => import('../views/singlePage/SinglePageList.vue'),
        meta: { title: '单页数据管理' }
      },
      {
        path: 'user',
        name: 'UserList',
        component: () => import('../views/user/UserList.vue'),
        meta: { title: '用户管理', roles: [1] }
      },
      {
        path: 'base-data',
        name: 'BaseDataList',
        component: () => import('../views/baseData/BaseDataList.vue'),
        meta: { title: '基础数据管理' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  const role = Number(localStorage.getItem('role')) || 0

  if (to.path === '/login') {
    if (token) {
      next(role === 3 ? '/portal/home' : '/dashboard')
    } else {
      next()
    }
  } else if (to.path.startsWith('/portal/personal')) {
    if (!token) {
      next('/login')
    } else {
      next()
    }
  } else if (to.path.startsWith('/portal')) {
    next()
  } else {
    if (!token) {
      next('/login')
    } else if (role === 3) {
      next('/portal/home')
    } else {
      next()
    }
  }
})

export default router

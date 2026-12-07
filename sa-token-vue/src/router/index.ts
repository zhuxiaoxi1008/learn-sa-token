import { createRouter, createWebHistory } from "vue-router";
import HomeView from "../views/HomeView.vue";

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: "/login",
      name: "login",
      component: () => import("@/views/login.vue"),
    },
    {
      path: "/",
      name: "home",
      component: HomeView,
    },
    {
      path: "/project",
      name: "project",
      // route level code-splitting
      // this generates a separate chunk (About.[hash].js) for this route
      // which is lazy-loaded when the route is visited.
      component: () => import("../views/Project.vue"),
    },
  ],
});

// ✅ 新写法：去掉 next，用 return
router.beforeEach((to) => {
  const token = localStorage.getItem("token");
  if (to.path === "/login") {
    return true;              // 直接放行
  }
  return token ? true : "/login";   // 无 token → 重定向到登录页
});

export default router;

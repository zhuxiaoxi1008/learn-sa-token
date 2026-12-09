package com.zxx.mydemo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import cn.dev33.satoken.annotation.SaCheckSafe;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;

@RestController
@RequestMapping("/project")
public class ProjectController {

    /**
     * 查询项目列表 —— 只需登录即可访问
     */
    @RequestMapping("/list")
    public SaResult list() {
        // StpUtil.checkLogin() 由全局拦截器完成（如未配拦截器，可手动加）
        return SaResult.ok("查询项目列表成功，当前账号=" + StpUtil.getLoginId());
    }

    /**
     * 新增项目 —— 普通写操作，登录即可
     */
    @RequestMapping("/add")
    public SaResult add(@RequestParam String projectName) {
        return SaResult.ok("项目 [" + projectName + "] 新增成功");
    }

    /**
     * 删除项目 —— 敏感操作，必须先通过二级认证
     * 方式一：代码式判断（前端可拿到友好提示）
     */
    @RequestMapping("/delete")
    public SaResult delete(@RequestParam Long projectId) {
        // 未通过二级认证时，不执行业务，提示前端去认证
        if (!StpUtil.isSafe()) {
            return SaResult.error("删除失败，请先完成二级认证").setCode(5001);
        }

        // ... 这里执行真实删除逻辑（deleteById 等）
        return SaResult.ok("项目 [" + projectId + "] 删除成功");
    }

    /**
     * 删除项目 v2 —— 注解式（你已引 sa-token-spring-aop，直接生效）
     * 未通过二级认证 → 自动抛 NotSafeException，需全局异常处理器转换为响应
     */
    @SaCheckSafe
    @RequestMapping("/delete2")
    public SaResult delete2(@RequestParam Long projectId) {
        return SaResult.ok("项目 [" + projectId + "] 删除成功（注解版）");
    }

    /**
     * 二级认证接口 —— 验证密码后开启 120 秒认证窗口
     */
    @RequestMapping("/openSafe")
    public SaResult openSafe(@RequestParam String password) {
        // ⚠️ 演示写死，真实项目应从数据库取加密密码比对
        if (!"123456".equals(password)) {
            return SaResult.error("二级认证失败，密码错误");
        }
        // 开启 120 秒二级认证窗口
        StpUtil.openSafe(120);
        return SaResult.ok("二级认证成功，有效期 " + StpUtil.getSafeTime() + " 秒");
    }

    /**
     * 查询二级认证剩余有效时间
     */
    @RequestMapping("/safeTime")
    public SaResult safeTime() {
        long time = StpUtil.getSafeTime();
        return SaResult.ok(time == -2 ? "尚未通过二级认证" : "剩余 " + time + " 秒");
    }
}

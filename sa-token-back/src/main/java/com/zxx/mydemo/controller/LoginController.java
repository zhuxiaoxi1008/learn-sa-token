package com.zxx.mydemo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zxx.mydemo.dto.LoginDTO;
import com.zxx.mydemo.service.ISysUserRoleService;
import com.zxx.mydemo.service.ISysUserService;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class LoginController {

    private final ISysUserService sysUserService;
    private final ISysUserRoleService sysUserRoleService;

    /** 注册 POST /auth/register */
    @PostMapping("/register")
    public SaResult register(@Valid @RequestBody LoginDTO dto) {
        sysUserService.register(dto);
        return SaResult.ok("注册成功");
    }

    /** 登录 POST /auth/login，返回 token */
    @PostMapping("/login")
    public SaResult login(@Valid @RequestBody LoginDTO dto) {
        var user = sysUserService.login(dto);
        StpUtil.login(user.getId());
        return SaResult.ok("登录成功").setData(StpUtil.getTokenValue());
    }

    /** 登出 POST /auth/logout */
    @PostMapping("/logout")
    public SaResult logout() {
        StpUtil.logout();                 // 注销当前会话，token 立即失效
        return SaResult.ok("已退出登录");
    }

    @GetMapping("/userInfo")
    public SaResult userInfo() {
        Map<String, Object> map = new HashMap<>();
        map.put("userInfo",sysUserService.getUserInfo());
        map.put("roles", sysUserRoleService.getRolesByUserId(StpUtil.getLoginIdAsLong()));
        map.put("permissions", sysUserRoleService.getPermissionsByUserId(StpUtil.getLoginIdAsLong()));
        return SaResult.ok("获取用户信息成功").setData(map);
    }
}

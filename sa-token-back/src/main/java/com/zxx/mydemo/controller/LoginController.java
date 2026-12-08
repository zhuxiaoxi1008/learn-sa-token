package com.zxx.mydemo.controller;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zxx.mydemo.entity.User;

import cn.dev33.satoken.secure.SaSecureUtil;
import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;



@RestController
@RequestMapping("/user")
public class LoginController {

    private static final Logger log = LoggerFactory.getLogger(LoginController.class);

    // 👉 删掉！不需要注入 StpInterface，Sa-Token自动调用
    // @Autowired
    // private StpInterface stpInterfaceImpl;

    // 测试登录
    @RequestMapping("doLogin")
    public SaResult doLogin(@RequestParam String username, String password, String deviceType) {
        log.info("username: {}, password: {}, deviceType: {}", username, password, deviceType);
        if ("admin".equals(username) && "admin".equals(password)) {
            
            StpUtil.login(10001);
            
            SaSession session = StpUtil.getSession();
            User user = new User();
            user.setUsername(username);
            user.setPassword(password);
            session.set("user", user);
            // return "登录成功";
            SaTokenInfo tokenInfo = StpUtil.getTokenInfo();
            // tokenInfo.setLoginDeviceType("PC");
            return SaResult.data(tokenInfo);
        }
        // return "登录失败";
        return SaResult.error("登录失败");
    }

    // 查询登录状态
    @RequestMapping("isLogin")
    public String isLogin() {
        return "当前会话是否登录：" + StpUtil.isLogin();
    }

    // 查询 Token 信息
    @RequestMapping("tokenInfo")
    public SaResult tokenInfo() {
        SaSession session = StpUtil.getSession();
        System.out.println(session.get("user").toString());
        // 定义秘钥和明文
        String key = "123456";
        String text = "Sa-Token 一个轻量级java权限认证框架";

        // 加密 
        String ciphertext = SaSecureUtil.aesEncrypt(key, text);
        System.out.println("AES加密后：" + ciphertext);

        // 解密 
        String text2 = SaSecureUtil.aesDecrypt(key, ciphertext);
        System.out.println("AES解密后：" + text2);
        return SaResult.data(StpUtil.getTokenInfo());
    }

    // 测试注销
    @RequestMapping("logout")
    public SaResult logout() {
        StpUtil.logout();
        return SaResult.ok();
    }

    // ✅ 正确获取权限、角色
    @RequestMapping("userInfo")
    public SaResult userInfo() {
        // 先判断是否登录，防止未登录报错
        if (!StpUtil.isLogin()) {
            return SaResult.error("未登录");
        }
        Map<String, Object> map = new HashMap<>();
        map.put("permission", StpUtil.getPermissionList());
        map.put("roles", StpUtil.getRoleList());
        map.put("loginId", StpUtil.getLoginId());
        return SaResult.data(map);
    }

    @GetMapping("dologout/{userId}")
    public SaResult doLogout(@PathVariable Long userId) {
        System.out.println("logou userId: " + userId);
        StpUtil.logout(userId);
        StpUtil.logout(10001);
        return SaResult.ok();
    }

    @GetMapping("kickout/{userId}")
    public SaResult doKickout(@PathVariable ("userId") Long userId) {
        System.out.println("kickout userId: " + userId);
        StpUtil.kickout(userId);
        StpUtil.kickout(10001);
        return SaResult.ok();
    }
    
}

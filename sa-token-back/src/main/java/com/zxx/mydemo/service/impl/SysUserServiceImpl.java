package com.zxx.mydemo.service.impl;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.zxx.mydemo.dto.LoginDTO;
import com.zxx.mydemo.entity.SysUser;
import com.zxx.mydemo.mapper.SysUserMapper;
import com.zxx.mydemo.service.ISysUserService;

import cn.dev33.satoken.secure.BCrypt;
import cn.dev33.satoken.stp.StpUtil;

@Service
@SuppressWarnings("all")
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>   // ★ 补上这行
        implements ISysUserService {

    @Override
    public void register(LoginDTO dto) {
        boolean exists = lambdaQuery()
                .eq(SysUser::getUsername, dto.getUsername())
                .exists();
        if (exists) {
            throw new IllegalArgumentException("用户名已存在");
        }

        SysUser user = new SysUser();
        user.setUsername(dto.getUsername());
        // BCrypt 加密：hashpw(明文) 内部自动 gensalt() 生成随机盐
        user.setPassword(BCrypt.hashpw(dto.getPassword()));
        user.setNickname(dto.getUsername());
        save(user);
    }

    @Override
    public SysUser login(LoginDTO dto) {
        SysUser user = lambdaQuery()
                .eq(SysUser::getUsername, dto.getUsername())
                .one();

        // checkpw(明文, 库中密文) 校验
        if (user == null || !BCrypt.checkpw(dto.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("用户名或密码错误");
        }
        if (user.getStatus() != 1) {
            throw new IllegalArgumentException("用户已被禁用");
        }

        user.setPassword(null);
        return user;
    }

    @Override
    public SysUser getUserInfo() {
        long id = StpUtil.getLoginIdAsLong();
        SysUser user = getById(id);
        if (user == null) {
            throw new IllegalArgumentException("用户不存在");
        }
        user.setPassword(null);
        return user;
    }
}

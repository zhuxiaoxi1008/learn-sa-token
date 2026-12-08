package com.zxx.mydemo.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.zxx.mydemo.dto.LoginDTO;
import com.zxx.mydemo.entity.SysUser;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zxx
 * @since 2026-12-08
 */
public interface ISysUserService extends IService<SysUser> {
    void register(LoginDTO  loginDTO);
    SysUser login(LoginDTO  loginDTO);
    SysUser getUserInfo();

}

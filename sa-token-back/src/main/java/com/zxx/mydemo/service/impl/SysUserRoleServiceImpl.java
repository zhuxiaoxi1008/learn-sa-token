package com.zxx.mydemo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.zxx.mydemo.entity.SysUserRole;
import com.zxx.mydemo.mapper.SysUserRoleMapper;
import com.zxx.mydemo.service.ISysUserRoleService;

import lombok.RequiredArgsConstructor;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zxx
 * @since 2026-12-08
 */
@Service
@RequiredArgsConstructor
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole>
        implements ISysUserRoleService {

    private final SysUserRoleMapper sysUserRoleMapper;

    @Override
    public List<String> getRolesByUserId(Long userId) {
        return sysUserRoleMapper.selectRoleNamesByUserId(userId);
    }

    @Override
    public List<String> getPermissionsByUserId(Long userId) {
        return sysUserRoleMapper.selectPermissionsByUserId(userId);
    }
}

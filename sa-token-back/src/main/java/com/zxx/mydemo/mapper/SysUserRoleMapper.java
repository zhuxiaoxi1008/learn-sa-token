package com.zxx.mydemo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zxx.mydemo.entity.SysUserRole;

@Mapper
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {

    /** 查用户的所有角色名（如 admin、user） */
    List<String> selectRoleNamesByUserId(Long userId);

    /** 查用户的所有权限码（如 sys:user:add） */
    List<String> selectPermissionsByUserId(Long userId);
}

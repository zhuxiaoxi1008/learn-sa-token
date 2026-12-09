package com.zxx.mydemo.service;
import java.util.List;

import com.baomidou.mybatisplus.spring.service.IService;
import com.zxx.mydemo.entity.SysUserRole;


public interface ISysUserRoleService extends IService<SysUserRole> {
    List<String> getRolesByUserId(Long userId);
    List<String> getPermissionsByUserId(Long userId);
}

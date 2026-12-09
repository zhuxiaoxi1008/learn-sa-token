package com.zxx.mydemo.component;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

import com.zxx.mydemo.mapper.SysUserRoleMapper;

import cn.dev33.satoken.stp.StpInterface;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class StpInterfaceImpl implements StpInterface {
	
	Log log = LogFactory.getLog(StpInterfaceImpl.class);

    private final SysUserRoleMapper userRoleMapper;
 
    /**
     * 返回一个账号所拥有的角色标识集合
     * 联表查询：sys_user_role → sys_role
     */
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        Long userId = Long.parseLong(loginId.toString());
        List<String> roles = userRoleMapper.selectRoleNamesByUserId(userId);
        // 没有任何角色时返回空 List，不要返回 null
		log.info("getRoleList: " + roles);
        return roles != null ? roles : List.of();
    }

    /**
     * 返回一个账号所拥有的权限码集合
     * 联表查询：sys_user_role → sys_role_permission → sys_permission
     */
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        Long userId = Long.parseLong(loginId.toString());
        List<String> perms = userRoleMapper.selectPermissionsByUserId(userId);
		log.info("getPermissionList: " + perms);
        return perms != null ? perms : List.of();
    }
}

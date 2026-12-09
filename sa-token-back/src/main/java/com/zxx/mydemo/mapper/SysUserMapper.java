package com.zxx.mydemo.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zxx.mydemo.entity.SysUser;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zxx
 * @since 2026-12-08
 */
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

}

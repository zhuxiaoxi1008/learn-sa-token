package com.zxx.mydemo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 
 * </p>
 *
 * @author zxx
 * @since 2026-12-08
 */
@Getter
@Setter
@ToString
@TableName("sys_user")
public class SysUser implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("username")
    private String username;

    /**
     * BCrypt哈希 $2a$12$...
     */
    @TableField("password")
    private String password;

    @TableField("nickname")
    private String nickname;

    /**
     * 1正常 0禁用
     */
    @TableField("status")
    private Short status;

    @TableField("create_time")
    private LocalDateTime createTime;
}

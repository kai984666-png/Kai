package com.piaowutong.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户实体类
 */
@Data
public class User {
    /**
     * 用户ID
     */
    private Long id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 性别: male/female/other
     */
    private String gender;

    /**
     * 头像地址
     */
    private String avatar;

    /**
     * 感兴趣的票类，JSON格式
     */
    private String interests;

    /**
     * 注册时间
     */
    private LocalDateTime registerDate;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}




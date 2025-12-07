package com.piaowutong.dto;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户视图对象（不包含密码）
 */
@Data
public class UserVO {
    private Long id;
    private String username;
    private String phone;
    private String gender;
    private String avatar;
    private String interests;
    private LocalDateTime registerDate;
}




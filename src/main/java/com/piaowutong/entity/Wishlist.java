package com.piaowutong.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 想看（收藏）实体类
 */
@Data
public class Wishlist {
    /**
     * ID
     */
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 票务ID
     */
    private Long ticketId;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}




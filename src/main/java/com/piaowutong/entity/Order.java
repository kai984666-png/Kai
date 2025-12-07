package com.piaowutong.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 订单实体类
 */
@Data
public class Order {
    /**
     * 订单ID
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
     * 价格
     */
    private BigDecimal price;

    /**
     * 座位信息
     */
    private String seat;

    /**
     * 订单状态
     */
    private String status;

    /**
     * 购买日期
     */
    private LocalDate purchaseDate;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}




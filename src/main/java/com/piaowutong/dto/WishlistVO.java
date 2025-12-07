package com.piaowutong.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 想看视图对象（包含票务信息）
 */
@Data
public class WishlistVO {
    /**
     * 想看ID
     */
    private Long id;

    /**
     * 票务ID
     */
    private Long ticketId;

    /**
     * 票务标题
     */
    private String title;

    /**
     * 分类
     */
    private String category;

    /**
     * 演出日期
     */
    private LocalDate date;

    /**
     * 演出地点
     */
    private String location;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 图片地址
     */
    private String image;

    /**
     * 添加时间
     */
    private LocalDateTime createTime;
}


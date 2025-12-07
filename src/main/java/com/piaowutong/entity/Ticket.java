package com.piaowutong.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 票务实体类
 */
@Data
public class Ticket {
    /**
     * 票务ID
     */
    private Long id;

    /**
     * 票务标题
     */
    private String title;

    /**
     * 分类: drama/concert/sports/festival/talk/comedy/other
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
     * 描述
     */
    private String description;

    /**
     * 是否热门: 0否 1是
     */
    private Boolean isHot;

    /**
     * 是否秒杀: 0否 1是
     */
    private Boolean isFlashSale;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}




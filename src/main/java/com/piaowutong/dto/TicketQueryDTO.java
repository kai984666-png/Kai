package com.piaowutong.dto;

import lombok.Data;

/**
 * 票务查询DTO
 */
@Data
public class TicketQueryDTO {
    /**
     * 分类筛选
     */
    private String category;

    /**
     * 搜索关键词
     */
    private String keyword;

    /**
     * 是否热门
     */
    private Boolean isHot;

    /**
     * 是否秒杀
     */
    private Boolean isFlashSale;

    /**
     * 页码（从1开始）
     */
    private Integer pageNum = 1;

    /**
     * 每页大小
     */
    private Integer pageSize = 10;

    /**
     * 偏移量（内部使用）
     */
    private Integer offset;
}


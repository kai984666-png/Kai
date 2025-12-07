package com.piaowutong.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 票务视图对象
 */
@Data
public class TicketVO {
    private Long id;
    private String title;
    private String category;
    private LocalDate date;
    private String location;
    private BigDecimal price;
    private String image;
    private String description;
    private Boolean isHot;
    private Boolean isFlashSale;
}




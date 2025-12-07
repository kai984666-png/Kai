package com.piaowutong.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 观演人视图对象
 */
@Data
public class ViewerVO {
    private Long id;
    private Long userId;
    private String name;
    private String idCard;
    private LocalDate addDate;
    private LocalDateTime createTime;
}




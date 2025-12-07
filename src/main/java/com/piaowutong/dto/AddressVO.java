package com.piaowutong.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 地址视图对象
 */
@Data
public class AddressVO {
    private Long id;
    private Long userId;
    private String detail;
    private String recipientName;
    private String recipientPhone;
    private Boolean isDefault;
    private LocalDate addDate;
    private LocalDateTime createTime;
}




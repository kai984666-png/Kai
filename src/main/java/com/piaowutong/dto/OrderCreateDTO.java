package com.piaowutong.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 创建订单DTO
 */
@Data
public class OrderCreateDTO {
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotNull(message = "票务ID不能为空")
    private Long ticketId;
}




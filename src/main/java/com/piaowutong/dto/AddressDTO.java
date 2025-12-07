package com.piaowutong.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

/**
 * 地址DTO
 */
@Data
public class AddressDTO {
    private Long id;

    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotBlank(message = "详细地址不能为空")
    private String detail;

    @NotBlank(message = "收件人姓名不能为空")
    private String recipientName;

    @NotBlank(message = "收件人电话不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String recipientPhone;

    private Boolean isDefault;
}




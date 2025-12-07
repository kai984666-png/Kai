package com.piaowutong.controller;

import com.piaowutong.common.Result;
import com.piaowutong.dto.AddressDTO;
import com.piaowutong.dto.AddressVO;
import com.piaowutong.service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 地址控制器
 */
@RestController
@RequestMapping("/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    /**
     * 添加地址
     */
    @PostMapping("/add")
    public Result<AddressVO> addAddress(@Valid @RequestBody AddressDTO addressDTO) {
        AddressVO addressVO = addressService.addAddress(addressDTO);
        return Result.success("添加地址成功", addressVO);
    }

    /**
     * 更新地址
     */
    @PutMapping("/update")
    public Result<AddressVO> updateAddress(@Valid @RequestBody AddressDTO addressDTO) {
        AddressVO addressVO = addressService.updateAddress(addressDTO);
        return Result.success("更新地址成功", addressVO);
    }

    /**
     * 删除地址
     */
    @DeleteMapping("/{id}")
    public Result<?> deleteAddress(@PathVariable Long id) {
        addressService.deleteAddress(id);
        return Result.success("删除地址成功");
    }

    /**
     * 设置默认地址
     */
    @PostMapping("/set-default")
    public Result<?> setDefaultAddress(
            @RequestParam Long userId,
            @RequestParam Long id) {
        addressService.setDefaultAddress(userId, id);
        return Result.success("设置默认地址成功");
    }

    /**
     * 根据ID查询地址
     */
    @GetMapping("/{id}")
    public Result<AddressVO> getAddressById(@PathVariable Long id) {
        AddressVO addressVO = addressService.getAddressById(id);
        return Result.success(addressVO);
    }

    /**
     * 查询用户的所有地址
     */
    @GetMapping("/user/{userId}")
    public Result<List<AddressVO>> getUserAddresses(@PathVariable Long userId) {
        List<AddressVO> addresses = addressService.getUserAddresses(userId);
        return Result.success(addresses);
    }
}




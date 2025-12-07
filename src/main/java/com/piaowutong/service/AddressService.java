package com.piaowutong.service;

import com.piaowutong.dto.AddressDTO;
import com.piaowutong.dto.AddressVO;
import com.piaowutong.entity.Address;
import com.piaowutong.mapper.AddressMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 地址服务类
 */
@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressMapper addressMapper;

    /**
     * 添加地址
     */
    @Transactional
    public AddressVO addAddress(AddressDTO addressDTO) {
        Address address = new Address();
        address.setUserId(addressDTO.getUserId());
        address.setDetail(addressDTO.getDetail());
        address.setRecipientName(addressDTO.getRecipientName());
        address.setRecipientPhone(addressDTO.getRecipientPhone());
        address.setAddDate(LocalDate.now());

        // 如果这是第一个地址，自动设为默认地址
        List<Address> existingAddresses = addressMapper.findByUserId(addressDTO.getUserId());
        if (existingAddresses.isEmpty()) {
            address.setIsDefault(true);
        } else {
            // 如果指定为默认地址，先取消其他默认地址
            if (Boolean.TRUE.equals(addressDTO.getIsDefault())) {
                addressMapper.cancelAllDefault(addressDTO.getUserId());
                address.setIsDefault(true);
            } else {
                address.setIsDefault(false);
            }
        }

        addressMapper.insert(address);
        return convertToVO(address);
    }

    /**
     * 更新地址
     */
    @Transactional
    public AddressVO updateAddress(AddressDTO addressDTO) {
        Address existingAddress = addressMapper.findById(addressDTO.getId());
        if (existingAddress == null) {
            throw new RuntimeException("地址不存在");
        }

        Address address = new Address();
        address.setId(addressDTO.getId());
        address.setDetail(addressDTO.getDetail());
        address.setRecipientName(addressDTO.getRecipientName());
        address.setRecipientPhone(addressDTO.getRecipientPhone());

        // 如果设置为默认地址，先取消其他默认地址
        if (Boolean.TRUE.equals(addressDTO.getIsDefault())) {
            addressMapper.cancelAllDefault(addressDTO.getUserId());
            address.setIsDefault(true);
        } else {
            address.setIsDefault(existingAddress.getIsDefault());
        }

        addressMapper.update(address);
        return convertToVO(addressMapper.findById(addressDTO.getId()));
    }

    /**
     * 删除地址
     */
    @Transactional
    public void deleteAddress(Long id) {
        Address address = addressMapper.findById(id);
        if (address == null) {
            throw new RuntimeException("地址不存在");
        }
        addressMapper.deleteById(id);
    }

    /**
     * 设置默认地址
     */
    @Transactional
    public void setDefaultAddress(Long userId, Long id) {
        Address address = addressMapper.findById(id);
        if (address == null) {
            throw new RuntimeException("地址不存在");
        }
        if (!address.getUserId().equals(userId)) {
            throw new RuntimeException("无权操作该地址");
        }

        // 先取消所有默认地址
        addressMapper.cancelAllDefault(userId);
        // 设置新的默认地址
        addressMapper.setDefault(id);
    }

    /**
     * 根据ID查询地址
     */
    public AddressVO getAddressById(Long id) {
        Address address = addressMapper.findById(id);
        if (address == null) {
            throw new RuntimeException("地址不存在");
        }
        return convertToVO(address);
    }

    /**
     * 查询用户的所有地址
     */
    public List<AddressVO> getUserAddresses(Long userId) {
        List<Address> addresses = addressMapper.findByUserId(userId);
        return addresses.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 转换为VO
     */
    private AddressVO convertToVO(Address address) {
        if (address == null) {
            return null;
        }
        AddressVO vo = new AddressVO();
        BeanUtils.copyProperties(address, vo);
        return vo;
    }
}




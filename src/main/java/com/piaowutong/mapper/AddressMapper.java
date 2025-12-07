package com.piaowutong.mapper;

import com.piaowutong.entity.Address;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 地址Mapper接口
 */
@Mapper
public interface AddressMapper {

    /**
     * 根据ID查询地址
     */
    Address findById(@Param("id") Long id);

    /**
     * 根据用户ID查询所有地址
     */
    List<Address> findByUserId(@Param("userId") Long userId);

    /**
     * 插入地址
     */
    int insert(Address address);

    /**
     * 更新地址
     */
    int update(Address address);

    /**
     * 删除地址
     */
    int deleteById(@Param("id") Long id);

    /**
     * 取消用户的所有默认地址
     */
    int cancelAllDefault(@Param("userId") Long userId);

    /**
     * 设置默认地址
     */
    int setDefault(@Param("id") Long id);
}




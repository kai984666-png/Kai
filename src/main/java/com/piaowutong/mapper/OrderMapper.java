package com.piaowutong.mapper;

import com.piaowutong.dto.OrderVO;
import com.piaowutong.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单Mapper接口
 */
@Mapper
public interface OrderMapper {

    /**
     * 根据ID查询订单
     */
    Order findById(@Param("id") Long id);

    /**
     * 插入订单
     */
    int insert(Order order);

    /**
     * 查询用户的所有订单（包含票务信息）
     */
    List<OrderVO> findByUserId(@Param("userId") Long userId);

    /**
     * 根据订单ID查询订单详情（包含票务信息）
     */
    OrderVO findOrderDetailById(@Param("id") Long id);
}




package com.piaowutong.mapper;

import com.piaowutong.dto.TicketQueryDTO;
import com.piaowutong.entity.Ticket;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 票务Mapper接口
 */
@Mapper
public interface TicketMapper {

    /**
     * 根据ID查询票务
     */
    Ticket findById(@Param("id") Long id);

    /**
     * 查询票务列表（支持条件查询）
     */
    List<Ticket> findList(TicketQueryDTO queryDTO);

    /**
     * 查询热门票务
     */
    List<Ticket> findHotTickets();

    /**
     * 查询秒杀票务
     */
    List<Ticket> findFlashSaleTickets();

    /**
     * 统计票务数量
     */
    int count(TicketQueryDTO queryDTO);
}




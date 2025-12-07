package com.piaowutong.service;

import com.piaowutong.dto.TicketQueryDTO;
import com.piaowutong.dto.TicketVO;
import com.piaowutong.entity.Ticket;
import com.piaowutong.mapper.TicketMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 票务服务类
 */
@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketMapper ticketMapper;

    /**
     * 根据ID查询票务详情
     */
    public TicketVO getTicketById(Long id) {
        Ticket ticket = ticketMapper.findById(id);
        if (ticket == null) {
            throw new RuntimeException("票务不存在");
        }
        return convertToVO(ticket);
    }

    /**
     * 查询票务列表（支持分类、搜索）
     */
    public List<TicketVO> getTicketList(TicketQueryDTO queryDTO) {
        // 计算偏移量
        if (queryDTO.getPageNum() != null && queryDTO.getPageSize() != null) {
            int offset = (queryDTO.getPageNum() - 1) * queryDTO.getPageSize();
            queryDTO.setOffset(offset);
        }
        List<Ticket> tickets = ticketMapper.findList(queryDTO);
        return tickets.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 查询热门票务
     */
    public List<TicketVO> getHotTickets() {
        List<Ticket> tickets = ticketMapper.findHotTickets();
        return tickets.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 查询秒杀票务
     */
    public List<TicketVO> getFlashSaleTickets() {
        List<Ticket> tickets = ticketMapper.findFlashSaleTickets();
        return tickets.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 统计票务数量
     */
    public int countTickets(TicketQueryDTO queryDTO) {
        return ticketMapper.count(queryDTO);
    }

    /**
     * 转换为VO
     */
    private TicketVO convertToVO(Ticket ticket) {
        if (ticket == null) {
            return null;
        }
        TicketVO vo = new TicketVO();
        BeanUtils.copyProperties(ticket, vo);
        return vo;
    }
}


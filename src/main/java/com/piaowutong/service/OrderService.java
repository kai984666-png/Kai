package com.piaowutong.service;

import com.piaowutong.dto.OrderCreateDTO;
import com.piaowutong.dto.OrderVO;
import com.piaowutong.entity.Order;
import com.piaowutong.entity.Ticket;
import com.piaowutong.mapper.OrderMapper;
import com.piaowutong.mapper.TicketMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

/**
 * 订单服务类
 */
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderMapper orderMapper;
    private final TicketMapper ticketMapper;

    /**
     * 创建订单（购买票务）
     */
    @Transactional
    public OrderVO createOrder(OrderCreateDTO createDTO) {
        // 查询票务信息
        Ticket ticket = ticketMapper.findById(createDTO.getTicketId());
        if (ticket == null) {
            throw new RuntimeException("票务不存在");
        }

        // 创建订单
        Order order = new Order();
        order.setUserId(createDTO.getUserId());
        order.setTicketId(createDTO.getTicketId());
        order.setPrice(ticket.getPrice());
        order.setStatus("已购买");
        order.setPurchaseDate(LocalDate.now());
        
        // 生成随机座位信息
        String seat = generateSeat();
        order.setSeat(seat);

        // 插入订单
        orderMapper.insert(order);

        // 返回订单详情
        return orderMapper.findOrderDetailById(order.getId());
    }

    /**
     * 根据ID查询订单详情
     */
    public OrderVO getOrderById(Long id) {
        OrderVO orderVO = orderMapper.findOrderDetailById(id);
        if (orderVO == null) {
            throw new RuntimeException("订单不存在");
        }
        return orderVO;
    }

    /**
     * 查询用户的所有订单
     */
    public List<OrderVO> getUserOrders(Long userId) {
        return orderMapper.findByUserId(userId);
    }

    /**
     * 生成随机座位信息
     */
    private String generateSeat() {
        Random random = new Random();
        String[] areas = {"A区", "B区", "C区", "VIP区"};
        String area = areas[random.nextInt(areas.length)];
        int row = random.nextInt(30) + 1;
        int seat = random.nextInt(20) + 1;
        return area + row + "排" + seat + "座";
    }
}


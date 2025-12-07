package com.piaowutong.controller;

import com.piaowutong.common.Result;
import com.piaowutong.dto.TicketQueryDTO;
import com.piaowutong.dto.TicketVO;
import com.piaowutong.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 票务控制器
 */
@RestController
@RequestMapping("/ticket")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    /**
     * 获取票务详情
     */
    @GetMapping("/{id}")
    public Result<TicketVO> getTicketDetail(@PathVariable Long id) {
        TicketVO ticketVO = ticketService.getTicketById(id);
        return Result.success(ticketVO);
    }

    /**
     * 查询票务列表（支持分类、搜索）
     */
    @GetMapping("/list")
    public Result<Map<String, Object>> getTicketList(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Boolean isHot,
            @RequestParam(required = false) Boolean isFlashSale,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        
        TicketQueryDTO queryDTO = new TicketQueryDTO();
        queryDTO.setCategory(category);
        queryDTO.setKeyword(keyword);
        queryDTO.setIsHot(isHot);
        queryDTO.setIsFlashSale(isFlashSale);
        queryDTO.setPageNum(pageNum);
        queryDTO.setPageSize(pageSize);

        List<TicketVO> list = ticketService.getTicketList(queryDTO);
        int total = ticketService.countTickets(queryDTO);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("total", total);
        result.put("pageNum", pageNum);
        result.put("pageSize", pageSize);

        return Result.success(result);
    }

    /**
     * 获取热门票务
     */
    @GetMapping("/hot")
    public Result<List<TicketVO>> getHotTickets() {
        List<TicketVO> tickets = ticketService.getHotTickets();
        return Result.success(tickets);
    }

    /**
     * 获取秒杀票务
     */
    @GetMapping("/flash-sale")
    public Result<List<TicketVO>> getFlashSaleTickets() {
        List<TicketVO> tickets = ticketService.getFlashSaleTickets();
        return Result.success(tickets);
    }

    /**
     * 搜索票务
     */
    @GetMapping("/search")
    public Result<List<TicketVO>> searchTickets(@RequestParam String keyword) {
        TicketQueryDTO queryDTO = new TicketQueryDTO();
        queryDTO.setKeyword(keyword);
        List<TicketVO> tickets = ticketService.getTicketList(queryDTO);
        return Result.success(tickets);
    }
}




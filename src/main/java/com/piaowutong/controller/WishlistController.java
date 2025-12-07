package com.piaowutong.controller;

import com.piaowutong.common.Result;
import com.piaowutong.dto.WishlistVO;
import com.piaowutong.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 想看控制器
 */
@RestController
@RequestMapping("/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService wishlistService;

    /**
     * 添加想看（收藏）
     */
    @PostMapping("/add")
    public Result<?> addWishlist(
            @RequestParam Long userId,
            @RequestParam Long ticketId) {
        wishlistService.addWishlist(userId, ticketId);
        return Result.success("添加想看成功");
    }

    /**
     * 取消想看（取消收藏）
     */
    @PostMapping("/remove")
    public Result<?> removeWishlist(
            @RequestParam Long userId,
            @RequestParam Long ticketId) {
        wishlistService.removeWishlist(userId, ticketId);
        return Result.success("取消想看成功");
    }

    /**
     * 切换想看状态
     */
    @PostMapping("/toggle")
    public Result<Map<String, Object>> toggleWishlist(
            @RequestParam Long userId,
            @RequestParam Long ticketId) {
        boolean isWishlisted = wishlistService.toggleWishlist(userId, ticketId);
        Map<String, Object> result = new HashMap<>();
        result.put("isWishlisted", isWishlisted);
        result.put("message", isWishlisted ? "添加想看成功" : "取消想看成功");
        return Result.success(result);
    }

    /**
     * 查询用户的所有想看列表
     */
    @GetMapping("/user/{userId}")
    public Result<List<WishlistVO>> getUserWishlist(@PathVariable Long userId) {
        List<WishlistVO> wishlist = wishlistService.getUserWishlist(userId);
        return Result.success(wishlist);
    }

    /**
     * 检查是否已收藏
     */
    @GetMapping("/check")
    public Result<Map<String, Boolean>> checkWishlist(
            @RequestParam Long userId,
            @RequestParam Long ticketId) {
        boolean isWishlisted = wishlistService.isWishlisted(userId, ticketId);
        Map<String, Boolean> result = new HashMap<>();
        result.put("isWishlisted", isWishlisted);
        return Result.success(result);
    }
}




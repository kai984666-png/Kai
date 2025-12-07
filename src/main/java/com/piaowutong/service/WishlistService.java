package com.piaowutong.service;

import com.piaowutong.dto.WishlistVO;
import com.piaowutong.entity.Wishlist;
import com.piaowutong.mapper.WishlistMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 想看服务类
 */
@Service
@RequiredArgsConstructor
public class WishlistService {

    private final WishlistMapper wishlistMapper;

    /**
     * 添加想看（收藏）
     */
    @Transactional
    public void addWishlist(Long userId, Long ticketId) {
        // 检查是否已收藏
        if (wishlistMapper.countByUserIdAndTicketId(userId, ticketId) > 0) {
            throw new RuntimeException("已经添加过想看了");
        }

        // 创建想看记录
        Wishlist wishlist = new Wishlist();
        wishlist.setUserId(userId);
        wishlist.setTicketId(ticketId);
        wishlist.setCreateTime(LocalDateTime.now());

        wishlistMapper.insert(wishlist);
    }

    /**
     * 取消想看（取消收藏）
     */
    @Transactional
    public void removeWishlist(Long userId, Long ticketId) {
        int result = wishlistMapper.delete(userId, ticketId);
        if (result == 0) {
            throw new RuntimeException("取消想看失败，记录不存在");
        }
    }

    /**
     * 切换想看状态（如果已收藏则取消，否则添加）
     */
    @Transactional
    public boolean toggleWishlist(Long userId, Long ticketId) {
        boolean isExist = wishlistMapper.countByUserIdAndTicketId(userId, ticketId) > 0;
        if (isExist) {
            removeWishlist(userId, ticketId);
            return false; // 已取消
        } else {
            addWishlist(userId, ticketId);
            return true; // 已添加
        }
    }

    /**
     * 查询用户的所有想看列表
     */
    public List<WishlistVO> getUserWishlist(Long userId) {
        return wishlistMapper.findByUserId(userId);
    }

    /**
     * 检查是否已收藏
     */
    public boolean isWishlisted(Long userId, Long ticketId) {
        return wishlistMapper.countByUserIdAndTicketId(userId, ticketId) > 0;
    }
}




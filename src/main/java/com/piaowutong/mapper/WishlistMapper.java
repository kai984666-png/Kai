package com.piaowutong.mapper;

import com.piaowutong.dto.WishlistVO;
import com.piaowutong.entity.Wishlist;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 想看Mapper接口
 */
@Mapper
public interface WishlistMapper {

    /**
     * 根据用户ID和票务ID查询
     */
    Wishlist findByUserIdAndTicketId(@Param("userId") Long userId, @Param("ticketId") Long ticketId);

    /**
     * 插入想看记录
     */
    int insert(Wishlist wishlist);

    /**
     * 删除想看记录
     */
    int delete(@Param("userId") Long userId, @Param("ticketId") Long ticketId);

    /**
     * 查询用户的所有想看列表（包含票务信息）
     */
    List<WishlistVO> findByUserId(@Param("userId") Long userId);

    /**
     * 检查是否已收藏
     */
    int countByUserIdAndTicketId(@Param("userId") Long userId, @Param("ticketId") Long ticketId);
}




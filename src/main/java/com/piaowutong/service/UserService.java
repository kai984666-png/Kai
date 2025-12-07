package com.piaowutong.service;

import com.piaowutong.dto.UserLoginDTO;
import com.piaowutong.dto.UserRegisterDTO;
import com.piaowutong.dto.UserVO;
import com.piaowutong.entity.User;
import com.piaowutong.mapper.UserMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 用户服务类
 */
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;
    private final ObjectMapper objectMapper;

    /**
     * 用户注册
     */
    @Transactional
    public UserVO register(UserRegisterDTO registerDTO, String uploadPath) {
        // 检查用户名是否已存在
        if (userMapper.countByUsername(registerDTO.getUsername()) > 0) {
            throw new RuntimeException("用户名已存在");
        }

        // 处理头像上传
        String avatarUrl = null;
        if (registerDTO.getAvatar() != null && !registerDTO.getAvatar().isEmpty()) {
            avatarUrl = uploadAvatar(registerDTO.getAvatar(), uploadPath);
        } else {
            // 使用默认头像
            avatarUrl = "/uploads/default-avatar.png";
        }

        // 处理兴趣数组转JSON
        String interestsJson = null;
        if (registerDTO.getInterests() != null && registerDTO.getInterests().length > 0) {
            try {
                interestsJson = objectMapper.writeValueAsString(registerDTO.getInterests());
            } catch (JsonProcessingException e) {
                throw new RuntimeException("兴趣数据处理失败", e);
            }
        }

        // 创建用户对象
        User user = new User();
        user.setUsername(registerDTO.getUsername());
        user.setPassword(registerDTO.getPassword()); // 实际项目中应该加密
        user.setPhone(registerDTO.getPhone());
        user.setGender(StringUtils.hasText(registerDTO.getGender()) ? registerDTO.getGender() : "male");
        user.setAvatar(avatarUrl);
        user.setInterests(interestsJson);
        user.setRegisterDate(LocalDateTime.now());

        // 插入数据库
        userMapper.insert(user);

        // 转换为VO返回
        return convertToVO(user);
    }

    /**
     * 用户登录
     */
    public UserVO login(UserLoginDTO loginDTO) {
        User user = userMapper.findByUsername(loginDTO.getUsername());
        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 验证密码（实际项目中应该使用加密后的密码比较）
        if (!user.getPassword().equals(loginDTO.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }

        return convertToVO(user);
    }

    /**
     * 根据ID获取用户信息
     */
    public UserVO getUserById(Long id) {
        User user = userMapper.findById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        return convertToVO(user);
    }

    /**
     * 上传头像
     */
    private String uploadAvatar(MultipartFile file, String uploadPath) {
        try {
            // 创建上传目录
            Path uploadDir = Paths.get(uploadPath);
            if (!Files.exists(uploadDir)) {
                Files.createDirectories(uploadDir);
            }

            // 生成唯一文件名
            String originalFilename = file.getOriginalFilename();
            String extension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String filename = UUID.randomUUID().toString() + extension;

            // 保存文件
            Path filePath = uploadDir.resolve(filename);
            Files.copy(file.getInputStream(), filePath);

            // 返回访问路径
            return "/uploads/" + filename;
        } catch (IOException e) {
            throw new RuntimeException("头像上传失败: " + e.getMessage(), e);
        }
    }

    /**
     * 转换为VO
     */
    private UserVO convertToVO(User user) {
        if (user == null) {
            return null;
        }
        UserVO vo = new UserVO();
        BeanUtils.copyProperties(user, vo);
        return vo;
    }
}


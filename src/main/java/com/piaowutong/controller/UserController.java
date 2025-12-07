package com.piaowutong.controller;

import com.piaowutong.common.Result;
import com.piaowutong.dto.UserLoginDTO;
import com.piaowutong.dto.UserRegisterDTO;
import com.piaowutong.dto.UserVO;
import com.piaowutong.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Value("${file.upload.path:D:/uploads/ticket_platform/}")
    private String uploadPath;

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<UserVO> register(@Valid @ModelAttribute UserRegisterDTO registerDTO) {
        UserVO userVO = userService.register(registerDTO, uploadPath);
        return Result.success("注册成功", userVO);
    }

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<UserVO> login(@Valid @RequestBody UserLoginDTO loginDTO) {
        UserVO userVO = userService.login(loginDTO);
        return Result.success("登录成功", userVO);
    }

    /**
     * 获取用户信息
     */
    @GetMapping("/{id}")
    public Result<UserVO> getUserInfo(@PathVariable Long id) {
        UserVO userVO = userService.getUserById(id);
        return Result.success(userVO);
    }
}




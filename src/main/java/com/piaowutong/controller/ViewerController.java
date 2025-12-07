package com.piaowutong.controller;

import com.piaowutong.common.Result;
import com.piaowutong.dto.ViewerDTO;
import com.piaowutong.dto.ViewerVO;
import com.piaowutong.service.ViewerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 观演人控制器
 */
@RestController
@RequestMapping("/viewer")
@RequiredArgsConstructor
public class ViewerController {

    private final ViewerService viewerService;

    /**
     * 添加观演人
     */
    @PostMapping("/add")
    public Result<ViewerVO> addViewer(@Valid @RequestBody ViewerDTO viewerDTO) {
        ViewerVO viewerVO = viewerService.addViewer(viewerDTO);
        return Result.success("添加观演人成功", viewerVO);
    }

    /**
     * 更新观演人
     */
    @PutMapping("/update")
    public Result<ViewerVO> updateViewer(@Valid @RequestBody ViewerDTO viewerDTO) {
        ViewerVO viewerVO = viewerService.updateViewer(viewerDTO);
        return Result.success("更新观演人成功", viewerVO);
    }

    /**
     * 删除观演人
     */
    @DeleteMapping("/{id}")
    public Result<?> deleteViewer(@PathVariable Long id) {
        viewerService.deleteViewer(id);
        return Result.success("删除观演人成功");
    }

    /**
     * 根据ID查询观演人
     */
    @GetMapping("/{id}")
    public Result<ViewerVO> getViewerById(@PathVariable Long id) {
        ViewerVO viewerVO = viewerService.getViewerById(id);
        return Result.success(viewerVO);
    }

    /**
     * 查询用户的所有观演人
     */
    @GetMapping("/user/{userId}")
    public Result<List<ViewerVO>> getUserViewers(@PathVariable Long userId) {
        List<ViewerVO> viewers = viewerService.getUserViewers(userId);
        return Result.success(viewers);
    }
}




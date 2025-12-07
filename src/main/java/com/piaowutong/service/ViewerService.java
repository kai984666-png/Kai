package com.piaowutong.service;

import com.piaowutong.dto.ViewerDTO;
import com.piaowutong.dto.ViewerVO;
import com.piaowutong.entity.Viewer;
import com.piaowutong.mapper.ViewerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 观演人服务类
 */
@Service
@RequiredArgsConstructor
public class ViewerService {

    private final ViewerMapper viewerMapper;

    /**
     * 添加观演人
     */
    @Transactional
    public ViewerVO addViewer(ViewerDTO viewerDTO) {
        // 检查身份证号是否已存在（同一用户下）
        if (viewerMapper.countByIdCardAndUserId(viewerDTO.getIdCard(), viewerDTO.getUserId(), null) > 0) {
            throw new RuntimeException("该身份证号已存在");
        }

        Viewer viewer = new Viewer();
        viewer.setUserId(viewerDTO.getUserId());
        viewer.setName(viewerDTO.getName());
        viewer.setIdCard(viewerDTO.getIdCard());
        viewer.setAddDate(LocalDate.now());

        viewerMapper.insert(viewer);
        return convertToVO(viewer);
    }

    /**
     * 更新观演人
     */
    @Transactional
    public ViewerVO updateViewer(ViewerDTO viewerDTO) {
        Viewer existingViewer = viewerMapper.findById(viewerDTO.getId());
        if (existingViewer == null) {
            throw new RuntimeException("观演人不存在");
        }

        // 检查身份证号是否已被其他观演人使用
        if (viewerMapper.countByIdCardAndUserId(viewerDTO.getIdCard(), viewerDTO.getUserId(), viewerDTO.getId()) > 0) {
            throw new RuntimeException("该身份证号已被其他观演人使用");
        }

        Viewer viewer = new Viewer();
        viewer.setId(viewerDTO.getId());
        viewer.setName(viewerDTO.getName());
        viewer.setIdCard(viewerDTO.getIdCard());

        viewerMapper.update(viewer);
        return convertToVO(viewerMapper.findById(viewerDTO.getId()));
    }

    /**
     * 删除观演人
     */
    @Transactional
    public void deleteViewer(Long id) {
        Viewer viewer = viewerMapper.findById(id);
        if (viewer == null) {
            throw new RuntimeException("观演人不存在");
        }
        viewerMapper.deleteById(id);
    }

    /**
     * 根据ID查询观演人
     */
    public ViewerVO getViewerById(Long id) {
        Viewer viewer = viewerMapper.findById(id);
        if (viewer == null) {
            throw new RuntimeException("观演人不存在");
        }
        return convertToVO(viewer);
    }

    /**
     * 查询用户的所有观演人
     */
    public List<ViewerVO> getUserViewers(Long userId) {
        List<Viewer> viewers = viewerMapper.findByUserId(userId);
        return viewers.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 转换为VO
     */
    private ViewerVO convertToVO(Viewer viewer) {
        if (viewer == null) {
            return null;
        }
        ViewerVO vo = new ViewerVO();
        BeanUtils.copyProperties(viewer, vo);
        return vo;
    }
}


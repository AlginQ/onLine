package com.learning.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.learning.system.dto.CourseReviewDTO;
import com.learning.system.entity.CourseReview;

import java.util.List;
import java.util.Map;

/**
 * 课程评价服务接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
public interface CourseReviewService extends IService<CourseReview> {
    
    /**
     * 发布课程评价
     */
    boolean addReview(CourseReviewDTO reviewDTO, Long userId);
    
    /**
     * 分页获取课程评价
     */
    IPage<CourseReview> getCourseReviews(Long courseId, int current, int size);
    
    /**
     * 获取用户对课程的评价
     */
    CourseReview getUserReview(Long userId, Long courseId);
    
    /**
     * 获取课程评价统计
     */
    Map<String, Object> getCourseReviewStats(Long courseId);
    
    /**
     * 删除评价
     */
    boolean deleteReview(Long reviewId, Long userId);
    
    /**
     * 获取最新评价
     */
    List<CourseReview> getLatestReviews(int limit);
    
    /**
     * 检查用户是否已评价
     */
    boolean hasReviewed(Long userId, Long courseId);
}
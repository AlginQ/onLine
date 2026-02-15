package com.learning.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.learning.system.common.Result;
import com.learning.system.dto.CourseReviewDTO;
import com.learning.system.entity.CourseReview;
import com.learning.system.service.CourseReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 课程评价控制器
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class CourseReviewController {
    
    private final CourseReviewService courseReviewService;
    
    /**
     * 发布课程评价
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PostMapping
    public Result<String> addReview(@RequestBody CourseReviewDTO reviewDTO) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = courseReviewService.addReview(reviewDTO, userId);
            if (success) {
                return Result.success("评价发布成功");
            } else {
                return Result.error("评价发布失败");
            }
        } catch (Exception e) {
            log.error("发布评价失败: ", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 分页获取课程评价
     */
    @GetMapping("/course/{courseId}")
    public Result<IPage<CourseReview>> getCourseReviews(
            @PathVariable Long courseId,
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size) {
        try {
            IPage<CourseReview> reviews = courseReviewService.getCourseReviews(courseId, current, size);
            return Result.success(reviews);
        } catch (Exception e) {
            log.error("获取课程评价失败: ", e);
            return Result.error("获取课程评价失败");
        }
    }
    
    /**
     * 获取课程评价统计
     */
    @GetMapping("/stats/{courseId}")
    public Result<Map<String, Object>> getCourseReviewStats(@PathVariable Long courseId) {
        try {
            Map<String, Object> stats = courseReviewService.getCourseReviewStats(courseId);
            return Result.success(stats);
        } catch (Exception e) {
            log.error("获取评价统计失败: ", e);
            return Result.error("获取评价统计失败");
        }
    }
    
    /**
     * 获取用户对课程的评价
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/user/course/{courseId}")
    public Result<CourseReview> getUserReview(@PathVariable Long courseId) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            CourseReview review = courseReviewService.getUserReview(userId, courseId);
            return Result.success(review);
        } catch (Exception e) {
            log.error("获取用户评价失败: ", e);
            return Result.error("获取用户评价失败");
        }
    }
    
    /**
     * 删除评价
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @DeleteMapping("/{reviewId}")
    public Result<String> deleteReview(@PathVariable Long reviewId) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = courseReviewService.deleteReview(reviewId, userId);
            if (success) {
                return Result.success("评价删除成功");
            } else {
                return Result.error("评价删除失败");
            }
        } catch (Exception e) {
            log.error("删除评价失败: ", e);
            return Result.error("删除评价失败");
        }
    }
    
    /**
     * 获取最新评价
     */
    @GetMapping("/latest")
    public Result<List<CourseReview>> getLatestReviews(
            @RequestParam(defaultValue = "10") int limit) {
        try {
            List<CourseReview> reviews = courseReviewService.getLatestReviews(limit);
            return Result.success(reviews);
        } catch (Exception e) {
            log.error("获取最新评价失败: ", e);
            return Result.error("获取最新评价失败");
        }
    }
}
package com.learning.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learning.system.dto.CourseReviewDTO;
import com.learning.system.entity.CourseReview;
import com.learning.system.mapper.CourseReviewMapper;
import com.learning.system.service.CourseReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 课程评价服务实现类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CourseReviewServiceImpl extends ServiceImpl<CourseReviewMapper, CourseReview> 
        implements CourseReviewService {
    
    private final CourseReviewMapper courseReviewMapper;
    
    @Override
    public boolean addReview(CourseReviewDTO reviewDTO, Long userId) {
        try {
            // 检查是否已评价
            if (hasReviewed(userId, reviewDTO.getCourseId())) {
                throw new RuntimeException("您已经评价过该课程");
            }
            
            CourseReview review = new CourseReview();
            review.setCourseId(reviewDTO.getCourseId());
            review.setUserId(userId);
            review.setRating(reviewDTO.getRating());
            review.setContent(reviewDTO.getContent());
            review.setStatus(1); // 默认已发布
            review.setHelpfulCount(0);
            
            return save(review);
        } catch (Exception e) {
            log.error("添加课程评价失败: ", e);
            return false;
        }
    }
    
    @Override
    public IPage<CourseReview> getCourseReviews(Long courseId, int current, int size) {
        Page<CourseReview> page = new Page<>(current, size);
        return courseReviewMapper.selectByCourseId(page, courseId);
    }
    
    @Override
    public CourseReview getUserReview(Long userId, Long courseId) {
        return courseReviewMapper.selectByUserAndCourse(userId, courseId);
    }
    
    @Override
    public Map<String, Object> getCourseReviewStats(Long courseId) {
        Map<String, Object> stats = new HashMap<>();
        
        // 平均评分
        Double avgRating = courseReviewMapper.selectAvgRating(courseId);
        stats.put("avgRating", avgRating != null ? String.format("%.1f", avgRating) : "0.0");
        
        // 评价总数
        QueryWrapper<CourseReview> wrapper = new QueryWrapper<>();
        wrapper.eq("course_id", courseId).eq("status", 1);
        int totalCount = count(wrapper);
        stats.put("totalCount", totalCount);
        
        // 各星级分布
        List<Object> ratingDistribution = courseReviewMapper.selectRatingDistribution(courseId);
        stats.put("ratingDistribution", ratingDistribution);
        
        return stats;
    }
    
    @Override
    public boolean deleteReview(Long reviewId, Long userId) {
        CourseReview review = getById(reviewId);
        if (review != null && review.getUserId().equals(userId)) {
            return removeById(reviewId);
        }
        return false;
    }
    
    @Override
    public List<CourseReview> getLatestReviews(int limit) {
        return courseReviewMapper.selectLatestReviews(limit);
    }
    
    @Override
    public boolean hasReviewed(Long userId, Long courseId) {
        return getUserReview(userId, courseId) != null;
    }
}
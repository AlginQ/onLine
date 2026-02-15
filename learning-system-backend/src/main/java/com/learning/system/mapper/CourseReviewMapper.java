package com.learning.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.learning.system.entity.CourseReview;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 课程评价Mapper接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Mapper
public interface CourseReviewMapper extends BaseMapper<CourseReview> {
    
    /**
     * 分页获取课程评价
     */
    @Select("SELECT cr.*, u.nickname as userName " +
            "FROM course_review cr " +
            "LEFT JOIN user u ON cr.user_id = u.id " +
            "WHERE cr.course_id = #{courseId} AND cr.status = 1 " +
            "ORDER BY cr.created_time DESC")
    IPage<CourseReview> selectByCourseId(Page<CourseReview> page, @Param("courseId") Long courseId);
    
    /**
     * 获取用户对课程的评价
     */
    @Select("SELECT * FROM course_review WHERE user_id = #{userId} AND course_id = #{courseId}")
    CourseReview selectByUserAndCourse(@Param("userId") Long userId, @Param("courseId") Long courseId);
    
    /**
     * 统计课程平均评分
     */
    @Select("SELECT AVG(rating) FROM course_review WHERE course_id = #{courseId} AND status = 1")
    Double selectAvgRating(@Param("courseId") Long courseId);
    
    /**
     * 统计各星级评价数量
     */
    @Select("SELECT rating, COUNT(*) as count FROM course_review " +
            "WHERE course_id = #{courseId} AND status = 1 " +
            "GROUP BY rating ORDER BY rating DESC")
    List<Object> selectRatingDistribution(@Param("courseId") Long courseId);
    
    /**
     * 获取最新评价
     */
    @Select("SELECT cr.*, u.nickname as userName " +
            "FROM course_review cr " +
            "LEFT JOIN user u ON cr.user_id = u.id " +
            "WHERE cr.status = 1 " +
            "ORDER BY cr.created_time DESC " +
            "LIMIT #{limit}")
    List<CourseReview> selectLatestReviews(@Param("limit") int limit);
}
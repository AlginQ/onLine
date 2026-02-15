package com.learning.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learning.system.entity.UserCourseProgress;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 用户课程进度Mapper接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Mapper
public interface UserCourseProgressMapper extends BaseMapper<UserCourseProgress> {
    
    /**
     * 根据用户ID和课程ID获取学习进度
     */
    @Select("SELECT * FROM user_course_progress WHERE user_id = #{userId} AND course_id = #{courseId}")
    UserCourseProgress selectByUserIdAndCourseId(@Param("userId") Long userId, @Param("courseId") Long courseId);
    
    /**
     * 统计用户学习的课程数量
     */
    @Select("SELECT COUNT(*) FROM user_course_progress WHERE user_id = #{userId} AND status > 0")
    int countStudyingCourses(@Param("userId") Long userId);
    
    /**
     * 统计用户完成的课程数量
     */
    @Select("SELECT COUNT(*) FROM user_course_progress WHERE user_id = #{userId} AND status = 2")
    int countCompletedCourses(@Param("userId") Long userId);
}
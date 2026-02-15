package com.learning.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learning.system.entity.LessonStudyRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 课时学习记录Mapper接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Mapper
public interface LessonStudyRecordMapper extends BaseMapper<LessonStudyRecord> {
    
    /**
     * 根据用户ID、课程ID和课时ID获取学习记录
     */
    @Select("SELECT * FROM lesson_study_record WHERE user_id = #{userId} AND course_id = #{courseId} AND lesson_id = #{lessonId}")
    LessonStudyRecord selectByUserCourseLesson(@Param("userId") Long userId, 
                                              @Param("courseId") Long courseId, 
                                              @Param("lessonId") Long lessonId);
    
    /**
     * 获取用户某课程的所有学习记录
     */
    @Select("SELECT * FROM lesson_study_record WHERE user_id = #{userId} AND course_id = #{courseId} ORDER BY last_study_time DESC")
    List<LessonStudyRecord> selectByUserAndCourse(@Param("userId") Long userId, @Param("courseId") Long courseId);
    
    /**
     * 统计用户已完成的课时数量
     */
    @Select("SELECT COUNT(*) FROM lesson_study_record WHERE user_id = #{userId} AND course_id = #{courseId} AND status = 1")
    int countCompletedLessons(@Param("userId") Long userId, @Param("courseId") Long courseId);
}
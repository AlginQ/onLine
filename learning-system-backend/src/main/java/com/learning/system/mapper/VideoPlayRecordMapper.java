package com.learning.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learning.system.entity.VideoPlayRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 视频播放记录Mapper接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Mapper
public interface VideoPlayRecordMapper extends BaseMapper<VideoPlayRecord> {
    
    /**
     * 根据用户ID和课时ID获取播放记录
     */
    @Select("SELECT * FROM video_play_record WHERE user_id = #{userId} AND lesson_id = #{lessonId}")
    VideoPlayRecord selectByUserAndLesson(@Param("userId") Long userId, @Param("lessonId") Long lessonId);
    
    /**
     * 统计课程播放次数
     */
    @Select("SELECT COUNT(*) FROM video_play_record WHERE course_id = #{courseId}")
    int countCoursePlays(@Param("courseId") Long courseId);
    
    /**
     * 统计课程学习人数
     */
    @Select("SELECT COUNT(DISTINCT user_id) FROM video_play_record WHERE course_id = #{courseId}")
    int countCourseStudents(@Param("courseId") Long courseId);
}
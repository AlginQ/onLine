package com.learning.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.learning.system.entity.CourseNote;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 课程笔记Mapper接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Mapper
public interface CourseNoteMapper extends BaseMapper<CourseNote> {
    
    /**
     * 分页获取课程笔记（公开的）
     */
    @Select("SELECT cn.*, u.nickname as userName " +
            "FROM course_note cn " +
            "LEFT JOIN user u ON cn.user_id = u.id " +
            "WHERE cn.course_id = #{courseId} AND cn.is_public = 1 " +
            "ORDER BY cn.created_time DESC")
    IPage<CourseNote> selectPublicNotes(Page<CourseNote> page, @Param("courseId") Long courseId);
    
    /**
     * 分页获取用户自己的笔记
     */
    @Select("SELECT cn.*, u.nickname as userName, l.title as lessonTitle " +
            "FROM course_note cn " +
            "LEFT JOIN user u ON cn.user_id = u.id " +
            "LEFT JOIN course_lesson l ON cn.lesson_id = l.id " +
            "WHERE cn.user_id = #{userId} AND cn.course_id = #{courseId} " +
            "ORDER BY cn.created_time DESC")
    IPage<CourseNote> selectUserNotes(Page<CourseNote> page, @Param("userId") Long userId, 
                                     @Param("courseId") Long courseId);
    
    /**
     * 获取课时笔记
     */
    @Select("SELECT cn.*, u.nickname as userName " +
            "FROM course_note cn " +
            "LEFT JOIN user u ON cn.user_id = u.id " +
            "WHERE cn.lesson_id = #{lessonId} AND cn.is_public = 1 " +
            "ORDER BY cn.created_time DESC")
    List<CourseNote> selectByLessonId(@Param("lessonId") Long lessonId);
    
    /**
     * 统计课程笔记数量
     */
    @Select("SELECT COUNT(*) FROM course_note WHERE course_id = #{courseId} AND is_public = 1")
    int countPublicNotes(@Param("courseId") Long courseId);
    
    /**
     * 获取用户笔记总数
     */
    @Select("SELECT COUNT(*) FROM course_note WHERE user_id = #{userId}")
    int countUserNotes(@Param("userId") Long userId);
    
    /**
     * 搜索笔记
     */
    @Select("SELECT cn.*, u.nickname as userName, c.title as courseTitle " +
            "FROM course_note cn " +
            "LEFT JOIN user u ON cn.user_id = u.id " +
            "LEFT JOIN course c ON cn.course_id = c.id " +
            "WHERE cn.is_public = 1 AND (cn.title LIKE CONCAT('%',#{keyword},'%') OR cn.content LIKE CONCAT('%',#{keyword},'%')) " +
            "ORDER BY cn.created_time DESC")
    IPage<CourseNote> searchNotes(Page<CourseNote> page, @Param("keyword") String keyword);
}
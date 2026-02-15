package com.learning.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.learning.system.entity.Course;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 课程Mapper接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Mapper
public interface CourseMapper extends BaseMapper<Course> {
    
    /**
     * 分页查询课程列表
     */
    @Select("SELECT c.*, u.nickname as teacherName " +
            "FROM course c " +
            "LEFT JOIN user u ON c.teacher_id = u.id " +
            "WHERE c.status = 1 " +
            "ORDER BY c.created_time DESC")
    IPage<Course> selectCoursePage(Page<Course> page);
    
    /**
     * 根据分类ID查询课程
     */
    @Select("SELECT c.*, u.nickname as teacherName " +
            "FROM course c " +
            "LEFT JOIN user u ON c.teacher_id = u.id " +
            "WHERE c.category_id = #{categoryId} AND c.status = 1 " +
            "ORDER BY c.created_time DESC")
    IPage<Course> selectByCategoryId(Page<Course> page, @Param("categoryId") Long categoryId);
    
    /**
     * 查询推荐课程
     */
    @Select("SELECT c.*, u.nickname as teacherName " +
            "FROM course c " +
            "LEFT JOIN user u ON c.teacher_id = u.id " +
            "WHERE c.is_recommend = 1 AND c.status = 1 " +
            "ORDER BY c.student_count DESC, c.created_time DESC " +
            "LIMIT 10")
    List<Course> selectRecommendedCourses();
    
    /**
     * 根据讲师ID查询课程
     */
    @Select("SELECT c.*, u.nickname as teacherName " +
            "FROM course c " +
            "LEFT JOIN user u ON c.teacher_id = u.id " +
            "WHERE c.teacher_id = #{teacherId} " +
            "ORDER BY c.created_time DESC")
    List<Course> selectByTeacherId(@Param("teacherId") Long teacherId);
}
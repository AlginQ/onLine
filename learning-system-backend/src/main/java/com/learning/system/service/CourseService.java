package com.learning.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.learning.system.dto.CourseCreateDTO;
import com.learning.system.entity.Course;

import java.util.List;

/**
 * 课程服务接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
public interface CourseService extends IService<Course> {
    
    /**
     * 分页查询课程列表
     */
    IPage<Course> getCoursePage(int current, int size);
    
    /**
     * 根据分类ID分页查询课程
     */
    IPage<Course> getCoursePageByCategory(int current, int size, Long categoryId);
    
    /**
     * 获取推荐课程
     */
    List<Course> getRecommendedCourses();
    
    /**
     * 创建课程
     */
    boolean createCourse(CourseCreateDTO courseCreateDTO, Long teacherId);
    
    /**
     * 根据讲师ID查询课程
     */
    List<Course> getCoursesByTeacherId(Long teacherId);
    
    /**
     * 更新课程学习人数
     */
    boolean incrementStudentCount(Long courseId);
}
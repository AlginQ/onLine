package com.learning.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learning.system.dto.CourseCreateDTO;
import com.learning.system.entity.Course;
import com.learning.system.mapper.CourseMapper;
import com.learning.system.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 课程服务实现类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course> implements CourseService {
    
    private final CourseMapper courseMapper;
    
    @Override
    public IPage<Course> getCoursePage(int current, int size) {
        Page<Course> page = new Page<>(current, size);
        return courseMapper.selectCoursePage(page);
    }
    
    @Override
    public IPage<Course> getCoursePageByCategory(int current, int size, Long categoryId) {
        Page<Course> page = new Page<>(current, size);
        return courseMapper.selectByCategoryId(page, categoryId);
    }
    
    @Override
    public List<Course> getRecommendedCourses() {
        return courseMapper.selectRecommendedCourses();
    }
    
    @Transactional
    @Override
    public boolean createCourse(CourseCreateDTO courseCreateDTO, Long teacherId) {
        Course course = new Course();
        course.setTitle(courseCreateDTO.getTitle());
        course.setSubtitle(courseCreateDTO.getSubtitle());
        course.setDescription(courseCreateDTO.getDescription());
        course.setCategoryId(courseCreateDTO.getCategoryId());
        course.setTeacherId(teacherId);
        course.setPrice(courseCreateDTO.getPrice());
        course.setOriginalPrice(courseCreateDTO.getOriginalPrice());
        course.setDifficulty(courseCreateDTO.getDifficulty());
        course.setStatus(0); // 默认为草稿状态
        course.setIsRecommend(0); // 默认不推荐
        course.setLessonCount(0);
        course.setStudentCount(0);
        course.setDuration(0);
        
        return save(course);
    }
    
    @Override
    public List<Course> getCoursesByTeacherId(Long teacherId) {
        return courseMapper.selectByTeacherId(teacherId);
    }
    
    @Override
    public boolean incrementStudentCount(Long courseId) {
        Course course = getById(courseId);
        if (course != null) {
            course.setStudentCount(course.getStudentCount() + 1);
            return updateById(course);
        }
        return false;
    }
}
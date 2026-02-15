package com.learning.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.learning.system.common.Result;
import com.learning.system.dto.CourseCreateDTO;
import com.learning.system.entity.Course;
import com.learning.system.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 课程控制器
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    
    private final CourseService courseService;
    
    /**
     * 分页获取课程列表
     */
    @GetMapping
    public Result<IPage<Course>> getCoursePage(
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long categoryId) {
        
        try {
            IPage<Course> page;
            if (categoryId != null) {
                page = courseService.getCoursePageByCategory(current, size, categoryId);
            } else {
                page = courseService.getCoursePage(current, size);
            }
            return Result.success(page);
        } catch (Exception e) {
            log.error("获取课程列表失败: ", e);
            return Result.error("获取课程列表失败");
        }
    }
    
    /**
     * 获取课程详情
     */
    @GetMapping("/{id}")
    public Result<Course> getCourseById(@PathVariable Long id) {
        try {
            Course course = courseService.getById(id);
            if (course != null) {
                return Result.success(course);
            } else {
                return Result.error("课程不存在");
            }
        } catch (Exception e) {
            log.error("获取课程详情失败: ", e);
            return Result.error("获取课程详情失败");
        }
    }
    
    /**
     * 获取推荐课程
     */
    @GetMapping("/recommended")
    public Result<List<Course>> getRecommendedCourses() {
        try {
            List<Course> courses = courseService.getRecommendedCourses();
            return Result.success(courses);
        } catch (Exception e) {
            log.error("获取推荐课程失败: ", e);
            return Result.error("获取推荐课程失败");
        }
    }
    
    /**
     * 创建课程（仅教师和管理员可操作）
     */
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    @PostMapping
    public Result<String> createCourse(@Valid @RequestBody CourseCreateDTO courseCreateDTO) {
        try {
            // 这里应该从JWT中获取当前用户ID，暂时使用固定值
            Long teacherId = 1L;
            boolean success = courseService.createCourse(courseCreateDTO, teacherId);
            if (success) {
                return Result.success("课程创建成功");
            } else {
                return Result.error("课程创建失败");
            }
        } catch (Exception e) {
            log.error("创建课程失败: ", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 更新课程（仅课程讲师、教师和管理员可操作）
     */
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    @PutMapping("/{id}")
    public Result<String> updateCourse(@PathVariable Long id, @Valid @RequestBody CourseCreateDTO courseUpdateDTO) {
        try {
            Course course = courseService.getById(id);
            if (course == null) {
                return Result.error("课程不存在");
            }
            
            // 更新课程信息
            course.setTitle(courseUpdateDTO.getTitle());
            course.setSubtitle(courseUpdateDTO.getSubtitle());
            course.setDescription(courseUpdateDTO.getDescription());
            course.setCategoryId(courseUpdateDTO.getCategoryId());
            course.setPrice(courseUpdateDTO.getPrice());
            course.setOriginalPrice(courseUpdateDTO.getOriginalPrice());
            course.setDifficulty(courseUpdateDTO.getDifficulty());
            
            boolean success = courseService.updateById(course);
            if (success) {
                return Result.success("课程更新成功");
            } else {
                return Result.error("课程更新失败");
            }
        } catch (Exception e) {
            log.error("更新课程失败: ", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 删除课程（仅管理员可操作）
     */
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public Result<String> deleteCourse(@PathVariable Long id) {
        try {
            boolean success = courseService.removeById(id);
            if (success) {
                return Result.success("课程删除成功");
            } else {
                return Result.error("课程删除失败");
            }
        } catch (Exception e) {
            log.error("删除课程失败: ", e);
            return Result.error("删除课程失败");
        }
    }
}
package com.learning.system.controller;

import com.learning.system.common.Result;
import com.learning.system.dto.StudyProgressDTO;
import com.learning.system.entity.LessonStudyRecord;
import com.learning.system.entity.UserCourseProgress;
import com.learning.system.service.StudyProgressService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 学习进度控制器
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@RestController
@RequestMapping("/study")
@RequiredArgsConstructor
public class StudyProgressController {
    
    private final StudyProgressService studyProgressService;
    
    /**
     * 更新学习进度
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PostMapping("/progress")
    public Result<String> updateProgress(@RequestBody StudyProgressDTO studyProgressDTO) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = studyProgressService.updateStudyProgress(studyProgressDTO, userId);
            if (success) {
                return Result.success("学习进度更新成功");
            } else {
                return Result.error("学习进度更新失败");
            }
        } catch (Exception e) {
            log.error("更新学习进度失败: ", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 获取用户课程学习进度
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/progress/{courseId}")
    public Result<UserCourseProgress> getCourseProgress(@PathVariable Long courseId) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            UserCourseProgress progress = studyProgressService.getUserCourseProgress(userId, courseId);
            return Result.success(progress);
        } catch (Exception e) {
            log.error("获取学习进度失败: ", e);
            return Result.error("获取学习进度失败");
        }
    }
    
    /**
     * 获取用户课程的所有课时学习记录
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/records/{courseId}")
    public Result<List<LessonStudyRecord>> getLessonRecords(@PathVariable Long courseId) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            List<LessonStudyRecord> records = studyProgressService.getUserLessonRecords(userId, courseId);
            return Result.success(records);
        } catch (Exception e) {
            log.error("获取课时记录失败: ", e);
            return Result.error("获取课时记录失败");
        }
    }
    
    /**
     * 获取用户学习统计信息
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/stats")
    public Result<Map<String, Object>> getStudyStats() {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            Map<String, Object> stats = studyProgressService.getUserStudyStats(userId);
            return Result.success(stats);
        } catch (Exception e) {
            log.error("获取学习统计失败: ", e);
            return Result.error("获取学习统计失败");
        }
    }
    
    /**
     * 开始学习课程
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PostMapping("/start/{courseId}")
    public Result<String> startLearning(@PathVariable Long courseId) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = studyProgressService.startLearningCourse(userId, courseId);
            if (success) {
                return Result.success("开始学习成功");
            } else {
                return Result.error("开始学习失败");
            }
        } catch (Exception e) {
            log.error("开始学习失败: ", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 完成课程学习
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PostMapping("/complete/{courseId}")
    public Result<String> completeCourse(@PathVariable Long courseId) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = studyProgressService.completeCourse(userId, courseId);
            if (success) {
                return Result.success("课程完成标记成功");
            } else {
                return Result.error("课程完成标记失败");
            }
        } catch (Exception e) {
            log.error("完成课程失败: ", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 获取最近学习记录
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/recent")
    public Result<List<UserCourseProgress>> getRecentRecords(
            @RequestParam(defaultValue = "10") int limit) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            List<UserCourseProgress> records = studyProgressService.getRecentStudyRecords(userId, limit);
            return Result.success(records);
        } catch (Exception e) {
            log.error("获取最近学习记录失败: ", e);
            return Result.error("获取最近学习记录失败");
        }
    }
}
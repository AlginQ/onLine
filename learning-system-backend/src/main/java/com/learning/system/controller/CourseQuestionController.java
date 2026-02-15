package com.learning.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.learning.system.common.Result;
import com.learning.system.dto.CourseQuestionDTO;
import com.learning.system.entity.CourseQuestion;
import com.learning.system.service.CourseQuestionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 课程问答控制器
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@RestController
@RequestMapping("/questions")
@RequiredArgsConstructor
public class CourseQuestionController {
    
    private final CourseQuestionService courseQuestionService;
    
    /**
     * 提问
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PostMapping
    public Result<String> askQuestion(@RequestBody CourseQuestionDTO questionDTO) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = courseQuestionService.askQuestion(questionDTO, userId);
            if (success) {
                return Result.success("提问成功");
            } else {
                return Result.error("提问失败");
            }
        } catch (Exception e) {
            log.error("提问失败: ", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 分页获取课程问题
     */
    @GetMapping("/course/{courseId}")
    public Result<IPage<CourseQuestion>> getCourseQuestions(
            @PathVariable Long courseId,
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size) {
        try {
            IPage<CourseQuestion> questions = courseQuestionService.getCourseQuestions(courseId, current, size);
            return Result.success(questions);
        } catch (Exception e) {
            log.error("获取课程问题失败: ", e);
            return Result.error("获取课程问题失败");
        }
    }
    
    /**
     * 分页获取用户提问
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/user")
    public Result<IPage<CourseQuestion>> getUserQuestions(
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            IPage<CourseQuestion> questions = courseQuestionService.getUserQuestions(userId, current, size);
            return Result.success(questions);
        } catch (Exception e) {
            log.error("获取用户提问失败: ", e);
            return Result.error("获取用户提问失败");
        }
    }
    
    /**
     * 获取热门问题
     */
    @GetMapping("/hot/{courseId}")
    public Result<IPage<CourseQuestion>> getHotQuestions(
            @PathVariable Long courseId,
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "50") int limit) {
        try {
            IPage<CourseQuestion> questions = courseQuestionService.getHotQuestions(courseId, current, size, limit);
            return Result.success(questions);
        } catch (Exception e) {
            log.error("获取热门问题失败: ", e);
            return Result.error("获取热门问题失败");
        }
    }
    
    /**
     * 获取问题详情
     */
    @GetMapping("/{questionId}")
    public Result<CourseQuestion> getQuestionDetail(@PathVariable Long questionId) {
        try {
            CourseQuestion question = courseQuestionService.getQuestionDetail(questionId);
            return Result.success(question);
        } catch (Exception e) {
            log.error("获取问题详情失败: ", e);
            return Result.error("获取问题详情失败");
        }
    }
    
    /**
     * 删除问题
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @DeleteMapping("/{questionId}")
    public Result<String> deleteQuestion(@PathVariable Long questionId) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = courseQuestionService.deleteQuestion(questionId, userId);
            if (success) {
                return Result.success("问题删除成功");
            } else {
                return Result.error("问题删除失败");
            }
        } catch (Exception e) {
            log.error("删除问题失败: ", e);
            return Result.error("删除问题失败");
        }
    }
    
    /**
     * 标记问题为已解决
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PutMapping("/{questionId}/solve")
    public Result<String> markAsSolved(@PathVariable Long questionId) {
        try {
            boolean success = courseQuestionService.markAsSolved(questionId);
            if (success) {
                return Result.success("问题标记成功");
            } else {
                return Result.error("问题标记失败");
            }
        } catch (Exception e) {
            log.error("标记问题失败: ", e);
            return Result.error("标记问题失败");
        }
    }
    
    /**
     * 获取问题统计
     */
    @GetMapping("/stats/{courseId}")
    public Result<Map<String, Object>> getQuestionStats(@PathVariable Long courseId) {
        try {
            Map<String, Object> stats = courseQuestionService.getQuestionStats(courseId);
            return Result.success(stats);
        } catch (Exception e) {
            log.error("获取问题统计失败: ", e);
            return Result.error("获取问题统计失败");
        }
    }
}
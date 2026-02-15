package com.learning.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.learning.system.common.Result;
import com.learning.system.dto.CourseNoteDTO;
import com.learning.system.entity.CourseNote;
import com.learning.system.service.CourseNoteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 课程笔记控制器
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@RestController
@RequestMapping("/notes")
@RequiredArgsConstructor
public class CourseNoteController {
    
    private final CourseNoteService courseNoteService;
    
    /**
     * 创建笔记
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PostMapping
    public Result<String> createNote(@RequestBody CourseNoteDTO noteDTO) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = courseNoteService.createNote(noteDTO, userId);
            if (success) {
                return Result.success("笔记创建成功");
            } else {
                return Result.error("笔记创建失败");
            }
        } catch (Exception e) {
            log.error("创建笔记失败: ", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 更新笔记
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PutMapping("/{noteId}")
    public Result<String> updateNote(@PathVariable Long noteId, @RequestBody CourseNoteDTO noteDTO) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = courseNoteService.updateNote(noteId, noteDTO, userId);
            if (success) {
                return Result.success("笔记更新成功");
            } else {
                return Result.error("笔记更新失败");
            }
        } catch (Exception e) {
            log.error("更新笔记失败: ", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 删除笔记
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @DeleteMapping("/{noteId}")
    public Result<String> deleteNote(@PathVariable Long noteId) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = courseNoteService.deleteNote(noteId, userId);
            if (success) {
                return Result.success("笔记删除成功");
            } else {
                return Result.error("笔记删除失败");
            }
        } catch (Exception e) {
            log.error("删除笔记失败: ", e);
            return Result.error("删除笔记失败");
        }
    }
    
    /**
     * 分页获取课程公开笔记
     */
    @GetMapping("/course/{courseId}")
    public Result<IPage<CourseNote>> getPublicNotes(
            @PathVariable Long courseId,
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size) {
        try {
            IPage<CourseNote> notes = courseNoteService.getPublicNotes(courseId, current, size);
            return Result.success(notes);
        } catch (Exception e) {
            log.error("获取公开笔记失败: ", e);
            return Result.error("获取公开笔记失败");
        }
    }
    
    /**
     * 分页获取用户自己的笔记
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/user/{courseId}")
    public Result<IPage<CourseNote>> getUserNotes(
            @PathVariable Long courseId,
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            IPage<CourseNote> notes = courseNoteService.getUserNotes(userId, courseId, current, size);
            return Result.success(notes);
        } catch (Exception e) {
            log.error("获取用户笔记失败: ", e);
            return Result.error("获取用户笔记失败");
        }
    }
    
    /**
     * 获取课时笔记
     */
    @GetMapping("/lesson/{lessonId}")
    public Result<List<CourseNote>> getLessonNotes(@PathVariable Long lessonId) {
        try {
            List<CourseNote> notes = courseNoteService.getLessonNotes(lessonId);
            return Result.success(notes);
        } catch (Exception e) {
            log.error("获取课时笔记失败: ", e);
            return Result.error("获取课时笔记失败");
        }
    }
    
    /**
     * 搜索公开笔记
     */
    @GetMapping("/search")
    public Result<IPage<CourseNote>> searchNotes(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size) {
        try {
            IPage<CourseNote> notes = courseNoteService.searchNotes(keyword, current, size);
            return Result.success(notes);
        } catch (Exception e) {
            log.error("搜索笔记失败: ", e);
            return Result.error("搜索笔记失败");
        }
    }
    
    /**
     * 获取用户笔记统计
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/user/stats")
    public Result<Object> getUserNoteStats() {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            Object stats = courseNoteService.getUserNoteStats(userId);
            return Result.success(stats);
        } catch (Exception e) {
            log.error("获取用户笔记统计失败: ", e);
            return Result.error("获取用户笔记统计失败");
        }
    }
    
    /**
     * 获取课程笔记统计
     */
    @GetMapping("/course/stats/{courseId}")
    public Result<Object> getCourseNoteStats(@PathVariable Long courseId) {
        try {
            Object stats = courseNoteService.getCourseNoteStats(courseId);
            return Result.success(stats);
        } catch (Exception e) {
            log.error("获取课程笔记统计失败: ", e);
            return Result.error("获取课程笔记统计失败");
        }
    }
}
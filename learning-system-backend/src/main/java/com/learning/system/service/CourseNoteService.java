package com.learning.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.learning.system.dto.CourseNoteDTO;
import com.learning.system.entity.CourseNote;

import java.util.List;

/**
 * 课程笔记服务接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
public interface CourseNoteService extends IService<CourseNote> {
    
    /**
     * 创建笔记
     */
    boolean createNote(CourseNoteDTO noteDTO, Long userId);
    
    /**
     * 更新笔记
     */
    boolean updateNote(Long noteId, CourseNoteDTO noteDTO, Long userId);
    
    /**
     * 删除笔记
     */
    boolean deleteNote(Long noteId, Long userId);
    
    /**
     * 分页获取课程公开笔记
     */
    IPage<CourseNote> getPublicNotes(Long courseId, int current, int size);
    
    /**
     * 分页获取用户自己的笔记
     */
    IPage<CourseNote> getUserNotes(Long userId, Long courseId, int current, int size);
    
    /**
     * 获取课时笔记
     */
    List<CourseNote> getLessonNotes(Long lessonId);
    
    /**
     * 搜索公开笔记
     */
    IPage<CourseNote> searchNotes(String keyword, int current, int size);
    
    /**
     * 获取用户笔记统计
     */
    Object getUserNoteStats(Long userId);
    
    /**
     * 获取课程笔记统计
     */
    Object getCourseNoteStats(Long courseId);
}
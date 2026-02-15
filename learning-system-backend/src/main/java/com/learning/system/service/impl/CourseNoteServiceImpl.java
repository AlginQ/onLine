package com.learning.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learning.system.dto.CourseNoteDTO;
import com.learning.system.entity.CourseNote;
import com.learning.system.mapper.CourseNoteMapper;
import com.learning.system.service.CourseNoteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 课程笔记服务实现类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CourseNoteServiceImpl extends ServiceImpl<CourseNoteMapper, CourseNote> 
        implements CourseNoteService {
    
    private final CourseNoteMapper courseNoteMapper;
    
    @Override
    public boolean createNote(CourseNoteDTO noteDTO, Long userId) {
        try {
            CourseNote note = new CourseNote();
            note.setUserId(userId);
            note.setCourseId(noteDTO.getCourseId());
            note.setLessonId(noteDTO.getLessonId());
            note.setTitle(noteDTO.getTitle());
            note.setContent(noteDTO.getContent());
            note.setIsPublic(noteDTO.getIsPublic());
            note.setTags(noteDTO.getTags());
            
            return save(note);
        } catch (Exception e) {
            log.error("创建笔记失败: ", e);
            return false;
        }
    }
    
    @Override
    public boolean updateNote(Long noteId, CourseNoteDTO noteDTO, Long userId) {
        try {
            CourseNote note = getById(noteId);
            if (note != null && note.getUserId().equals(userId)) {
                note.setTitle(noteDTO.getTitle());
                note.setContent(noteDTO.getContent());
                note.setIsPublic(noteDTO.getIsPublic());
                note.setTags(noteDTO.getTags());
                return updateById(note);
            }
            return false;
        } catch (Exception e) {
            log.error("更新笔记失败: ", e);
            return false;
        }
    }
    
    @Override
    public boolean deleteNote(Long noteId, Long userId) {
        CourseNote note = getById(noteId);
        if (note != null && note.getUserId().equals(userId)) {
            return removeById(noteId);
        }
        return false;
    }
    
    @Override
    public IPage<CourseNote> getPublicNotes(Long courseId, int current, int size) {
        Page<CourseNote> page = new Page<>(current, size);
        return courseNoteMapper.selectPublicNotes(page, courseId);
    }
    
    @Override
    public IPage<CourseNote> getUserNotes(Long userId, Long courseId, int current, int size) {
        Page<CourseNote> page = new Page<>(current, size);
        return courseNoteMapper.selectUserNotes(page, userId, courseId);
    }
    
    @Override
    public List<CourseNote> getLessonNotes(Long lessonId) {
        return courseNoteMapper.selectByLessonId(lessonId);
    }
    
    @Override
    public IPage<CourseNote> searchNotes(String keyword, int current, int size) {
        Page<CourseNote> page = new Page<>(current, size);
        return courseNoteMapper.searchNotes(page, keyword);
    }
    
    @Override
    public Object getUserNoteStats(Long userId) {
        Map<String, Object> stats = new HashMap<>();
        int totalNotes = courseNoteMapper.countUserNotes(userId);
        stats.put("totalNotes", totalNotes);
        return stats;
    }
    
    @Override
    public Object getCourseNoteStats(Long courseId) {
        Map<String, Object> stats = new HashMap<>();
        int publicNotes = courseNoteMapper.countPublicNotes(courseId);
        stats.put("publicNotes", publicNotes);
        return stats;
    }
}
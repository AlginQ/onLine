package com.learning.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learning.system.dto.CourseQuestionDTO;
import com.learning.system.entity.CourseQuestion;
import com.learning.system.mapper.CourseQuestionMapper;
import com.learning.system.service.CourseQuestionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 课程问答服务实现类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CourseQuestionServiceImpl extends ServiceImpl<CourseQuestionMapper, CourseQuestion> 
        implements CourseQuestionService {
    
    private final CourseQuestionMapper courseQuestionMapper;
    
    @Override
    public boolean askQuestion(CourseQuestionDTO questionDTO, Long userId) {
        try {
            CourseQuestion question = new CourseQuestion();
            question.setCourseId(questionDTO.getCourseId());
            question.setUserId(userId);
            question.setTitle(questionDTO.getTitle());
            question.setContent(questionDTO.getContent());
            question.setAnswerCount(0);
            question.setViewCount(0);
            question.setStatus(0); // 未解决
            
            return save(question);
        } catch (Exception e) {
            log.error("提问失败: ", e);
            return false;
        }
    }
    
    @Override
    public IPage<CourseQuestion> getCourseQuestions(Long courseId, int current, int size) {
        Page<CourseQuestion> page = new Page<>(current, size);
        return courseQuestionMapper.selectByCourseId(page, courseId);
    }
    
    @Override
    public IPage<CourseQuestion> getUserQuestions(Long userId, int current, int size) {
        Page<CourseQuestion> page = new Page<>(current, size);
        return courseQuestionMapper.selectByUserId(page, userId);
    }
    
    @Override
    public IPage<CourseQuestion> getHotQuestions(Long courseId, int current, int size, int limit) {
        Page<CourseQuestion> page = new Page<>(current, size);
        return courseQuestionMapper.selectHotQuestions(page, courseId, limit);
    }
    
    @Override
    public CourseQuestion getQuestionDetail(Long questionId) {
        // 增加浏览次数
        courseQuestionMapper.incrementViewCount(questionId);
        return getById(questionId);
    }
    
    @Override
    public boolean deleteQuestion(Long questionId, Long userId) {
        CourseQuestion question = getById(questionId);
        if (question != null && question.getUserId().equals(userId)) {
            return removeById(questionId);
        }
        return false;
    }
    
    @Override
    public boolean markAsSolved(Long questionId) {
        CourseQuestion question = getById(questionId);
        if (question != null) {
            question.setStatus(1); // 已解决
            return updateById(question);
        }
        return false;
    }
    
    @Override
    public Map<String, Object> getQuestionStats(Long courseId) {
        Map<String, Object> stats = new HashMap<>();
        int totalQuestions = courseQuestionMapper.countByCourseId(courseId);
        stats.put("totalQuestions", totalQuestions);
        return stats;
    }
}
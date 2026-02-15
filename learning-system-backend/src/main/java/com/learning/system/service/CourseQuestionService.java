package com.learning.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.learning.system.dto.CourseQuestionDTO;
import com.learning.system.entity.CourseQuestion;

import java.util.List;
import java.util.Map;

/**
 * 课程问答服务接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
public interface CourseQuestionService extends IService<CourseQuestion> {
    
    /**
     * 提问
     */
    boolean askQuestion(CourseQuestionDTO questionDTO, Long userId);
    
    /**
     * 分页获取课程问题
     */
    IPage<CourseQuestion> getCourseQuestions(Long courseId, int current, int size);
    
    /**
     * 分页获取用户提问
     */
    IPage<CourseQuestion> getUserQuestions(Long userId, int current, int size);
    
    /**
     * 获取热门问题
     */
    IPage<CourseQuestion> getHotQuestions(Long courseId, int current, int size, int limit);
    
    /**
     * 获取问题详情（增加浏览次数）
     */
    CourseQuestion getQuestionDetail(Long questionId);
    
    /**
     * 删除问题
     */
    boolean deleteQuestion(Long questionId, Long userId);
    
    /**
     * 标记问题为已解决
     */
    boolean markAsSolved(Long questionId);
    
    /**
     * 获取问题统计
     */
    Map<String, Object> getQuestionStats(Long courseId);
}
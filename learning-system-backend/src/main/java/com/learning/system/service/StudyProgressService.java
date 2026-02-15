package com.learning.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.learning.system.dto.StudyProgressDTO;
import com.learning.system.entity.LessonStudyRecord;
import com.learning.system.entity.UserCourseProgress;

import java.util.List;
import java.util.Map;

/**
 * 学习进度服务接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
public interface StudyProgressService extends IService<UserCourseProgress> {
    
    /**
     * 更新学习进度
     */
    boolean updateStudyProgress(StudyProgressDTO studyProgressDTO, Long userId);
    
    /**
     * 获取用户课程学习进度
     */
    UserCourseProgress getUserCourseProgress(Long userId, Long courseId);
    
    /**
     * 获取用户课程的所有课时学习记录
     */
    List<LessonStudyRecord> getUserLessonRecords(Long userId, Long courseId);
    
    /**
     * 获取用户学习统计信息
     */
    Map<String, Object> getUserStudyStats(Long userId);
    
    /**
     * 开始学习课程
     */
    boolean startLearningCourse(Long userId, Long courseId);
    
    /**
     * 完成课程学习
     */
    boolean completeCourse(Long userId, Long courseId);
    
    /**
     * 获取用户的最近学习记录
     */
    List<UserCourseProgress> getRecentStudyRecords(Long userId, int limit);
}
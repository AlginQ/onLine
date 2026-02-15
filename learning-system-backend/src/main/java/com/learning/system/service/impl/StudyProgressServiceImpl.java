package com.learning.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learning.system.dto.StudyProgressDTO;
import com.learning.system.entity.Course;
import com.learning.system.entity.LessonStudyRecord;
import com.learning.system.entity.UserCourseProgress;
import com.learning.system.mapper.LessonStudyRecordMapper;
import com.learning.system.mapper.UserCourseProgressMapper;
import com.learning.system.service.CourseService;
import com.learning.system.service.StudyProgressService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学习进度服务实现类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class StudyProgressServiceImpl extends ServiceImpl<UserCourseProgressMapper, UserCourseProgress> 
        implements StudyProgressService {
    
    private final UserCourseProgressMapper progressMapper;
    private final LessonStudyRecordMapper recordMapper;
    private final CourseService courseService;
    
    @Transactional
    @Override
    public boolean updateStudyProgress(StudyProgressDTO studyProgressDTO, Long userId) {
        try {
            Long courseId = studyProgressDTO.getCourseId();
            Long lessonId = studyProgressDTO.getLessonId();
            
            // 获取或创建课程学习进度记录
            UserCourseProgress courseProgress = progressMapper.selectByUserIdAndCourseId(userId, courseId);
            if (courseProgress == null) {
                courseProgress = createNewCourseProgress(userId, courseId);
            }
            
            // 更新课时学习记录
            LessonStudyRecord lessonRecord = recordMapper.selectByUserCourseLesson(userId, courseId, lessonId);
            if (lessonRecord == null) {
                lessonRecord = createNewLessonRecord(userId, courseId, lessonId, studyProgressDTO);
            } else {
                updateLessonRecord(lessonRecord, studyProgressDTO);
            }
            
            // 保存课时记录
            if (lessonRecord.getId() == null) {
                recordMapper.insert(lessonRecord);
            } else {
                recordMapper.updateById(lessonRecord);
            }
            
            // 更新课程总体进度
            updateCourseProgress(courseProgress, courseId);
            
            // 保存课程进度
            if (courseProgress.getId() == null) {
                progressMapper.insert(courseProgress);
            } else {
                progressMapper.updateById(courseProgress);
            }
            
            return true;
        } catch (Exception e) {
            log.error("更新学习进度失败: ", e);
            return false;
        }
    }
    
    @Override
    public UserCourseProgress getUserCourseProgress(Long userId, Long courseId) {
        return progressMapper.selectByUserIdAndCourseId(userId, courseId);
    }
    
    @Override
    public List<LessonStudyRecord> getUserLessonRecords(Long userId, Long courseId) {
        return recordMapper.selectByUserAndCourse(userId, courseId);
    }
    
    @Override
    public Map<String, Object> getUserStudyStats(Long userId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("studyingCourses", progressMapper.countStudyingCourses(userId));
        stats.put("completedCourses", progressMapper.countCompletedCourses(userId));
        return stats;
    }
    
    @Override
    public boolean startLearningCourse(Long userId, Long courseId) {
        UserCourseProgress progress = progressMapper.selectByUserIdAndCourseId(userId, courseId);
        if (progress == null) {
            progress = new UserCourseProgress();
            progress.setUserId(userId);
            progress.setCourseId(courseId);
            progress.setStatus(1); // 学习中
            progress.setEnrollTime(LocalDateTime.now());
            progress.setProgress(BigDecimal.ZERO);
            progress.setStudyTime(0);
            return save(progress);
        }
        return true;
    }
    
    @Override
    public boolean completeCourse(Long userId, Long courseId) {
        UserCourseProgress progress = progressMapper.selectByUserIdAndCourseId(userId, courseId);
        if (progress != null) {
            progress.setStatus(2); // 已完成
            progress.setCompleteTime(LocalDateTime.now());
            progress.setProgress(new BigDecimal("100.00"));
            return updateById(progress);
        }
        return false;
    }
    
    @Override
    public List<UserCourseProgress> getRecentStudyRecords(Long userId, int limit) {
        QueryWrapper<UserCourseProgress> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId)
               .orderByDesc("updated_time")
               .last("LIMIT " + limit);
        return list(wrapper);
    }
    
    private UserCourseProgress createNewCourseProgress(Long userId, Long courseId) {
        UserCourseProgress progress = new UserCourseProgress();
        progress.setUserId(userId);
        progress.setCourseId(courseId);
        progress.setStatus(1); // 学习中
        progress.setEnrollTime(LocalDateTime.now());
        progress.setProgress(BigDecimal.ZERO);
        progress.setStudyTime(0);
        return progress;
    }
    
    private LessonStudyRecord createNewLessonRecord(Long userId, Long courseId, Long lessonId, 
                                                   StudyProgressDTO studyProgressDTO) {
        LessonStudyRecord record = new LessonStudyRecord();
        record.setUserId(userId);
        record.setCourseId(courseId);
        record.setLessonId(lessonId);
        record.setWatchTime(studyProgressDTO.getWatchTime() != null ? studyProgressDTO.getWatchTime() : 0);
        record.setTotalTime(studyProgressDTO.getTotalTime() != null ? studyProgressDTO.getTotalTime() : 0);
        record.setStatus(studyProgressDTO.getIsComplete() ? 1 : 0);
        record.setStudyCount(1);
        record.setLastStudyTime(LocalDateTime.now());
        return record;
    }
    
    private void updateLessonRecord(LessonStudyRecord record, StudyProgressDTO studyProgressDTO) {
        if (studyProgressDTO.getWatchTime() != null) {
            record.setWatchTime(record.getWatchTime() + studyProgressDTO.getWatchTime());
        }
        if (studyProgressDTO.getTotalTime() != null) {
            record.setTotalTime(studyProgressDTO.getTotalTime());
        }
        if (studyProgressDTO.getIsComplete()) {
            record.setStatus(1);
        }
        record.setStudyCount(record.getStudyCount() + 1);
        record.setLastStudyTime(LocalDateTime.now());
    }
    
    private void updateCourseProgress(UserCourseProgress courseProgress, Long courseId) {
        // 计算课程总课时数
        Course course = courseService.getById(courseId);
        if (course != null && course.getLessonCount() != null && course.getLessonCount() > 0) {
            int completedLessons = recordMapper.countCompletedLessons(
                courseProgress.getUserId(), courseId);
            BigDecimal progress = new BigDecimal(completedLessons)
                .divide(new BigDecimal(course.getLessonCount()), 4, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100"))
                .setScale(2, RoundingMode.HALF_UP);
            courseProgress.setProgress(progress);
        }
        
        // 更新学习时长
        List<LessonStudyRecord> records = recordMapper.selectByUserAndCourse(
            courseProgress.getUserId(), courseId);
        int totalTime = records.stream()
            .mapToInt(LessonStudyRecord::getWatchTime)
            .sum();
        courseProgress.setStudyTime(totalTime / 60); // 转换为分钟
        
        // 检查是否完成课程
        if (courseProgress.getProgress() != null && 
            courseProgress.getProgress().compareTo(new BigDecimal("100")) >= 0) {
            courseProgress.setStatus(2); // 已完成
            courseProgress.setCompleteTime(LocalDateTime.now());
        }
    }
}
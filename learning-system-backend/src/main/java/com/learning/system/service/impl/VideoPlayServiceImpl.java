package com.learning.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learning.system.dto.VideoPlayRecordDTO;
import com.learning.system.entity.VideoPlayRecord;
import com.learning.system.mapper.VideoPlayRecordMapper;
import com.learning.system.service.VideoPlayService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 视频播放服务实现类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class VideoPlayServiceImpl extends ServiceImpl<VideoPlayRecordMapper, VideoPlayRecord> 
        implements VideoPlayService {
    
    private final VideoPlayRecordMapper videoPlayRecordMapper;
    
    @Override
    public boolean recordVideoPlay(VideoPlayRecordDTO playRecordDTO, Long userId) {
        try {
            // 查找是否已存在播放记录
            VideoPlayRecord record = videoPlayRecordMapper.selectByUserAndLesson(userId, 
                playRecordDTO.getLessonId());
            
            if (record == null) {
                // 创建新的播放记录
                record = new VideoPlayRecord();
                record.setUserId(userId);
                record.setCourseId(playRecordDTO.getCourseId());
                record.setLessonId(playRecordDTO.getLessonId());
                record.setVideoUrl(playRecordDTO.getVideoUrl());
                record.setCurrentTime(playRecordDTO.getCurrentTime() != null ? 
                    playRecordDTO.getCurrentTime() : 0);
                record.setDuration(playRecordDTO.getDuration());
                record.setDevice(playRecordDTO.getDevice());
                record.setIpAddress(playRecordDTO.getIpAddress());
                record.setPlayCount(1);
                record.setLastPlayTime(LocalDateTime.now());
                save(record);
            } else {
                // 更新现有记录
                if (playRecordDTO.getCurrentTime() != null) {
                    record.setCurrentTime(playRecordDTO.getCurrentTime());
                }
                if (playRecordDTO.getDuration() != null) {
                    record.setDuration(playRecordDTO.getDuration());
                }
                record.setDevice(playRecordDTO.getDevice());
                record.setIpAddress(playRecordDTO.getIpAddress());
                record.setPlayCount(record.getPlayCount() + 1);
                record.setLastPlayTime(LocalDateTime.now());
                updateById(record);
            }
            
            return true;
        } catch (Exception e) {
            log.error("记录视频播放失败: ", e);
            return false;
        }
    }
    
    @Override
    public List<VideoPlayRecord> getUserVideoRecords(Long userId, Long courseId) {
        QueryWrapper<VideoPlayRecord> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId)
               .eq("course_id", courseId)
               .orderByDesc("last_play_time");
        return list(wrapper);
    }
    
    @Override
    public VideoPlayRecord getLessonPlayRecord(Long userId, Long lessonId) {
        return videoPlayRecordMapper.selectByUserAndLesson(userId, lessonId);
    }
    
    @Override
    public boolean updatePlayProgress(Long userId, Long lessonId, Integer currentTime) {
        try {
            VideoPlayRecord record = videoPlayRecordMapper.selectByUserAndLesson(userId, lessonId);
            if (record != null && currentTime != null) {
                record.setCurrentTime(currentTime);
                record.setLastPlayTime(LocalDateTime.now());
                return updateById(record);
            }
            return false;
        } catch (Exception e) {
            log.error("更新播放进度失败: ", e);
            return false;
        }
    }
    
    @Override
    public List<VideoPlayRecord> getRecentPlays(Long userId, int limit) {
        QueryWrapper<VideoPlayRecord> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId)
               .orderByDesc("last_play_time")
               .last("LIMIT " + limit);
        return list(wrapper);
    }
    
    @Override
    public Object getVideoPlayStats(Long courseId) {
        Map<String, Object> stats = new HashMap<>();
        
        // 统计播放次数
        QueryWrapper<VideoPlayRecord> countWrapper = new QueryWrapper<>();
        countWrapper.eq("course_id", courseId);
        int totalPlays = count(countWrapper);
        stats.put("totalPlays", totalPlays);
        
        // 统计学习人数
        QueryWrapper<VideoPlayRecord> userWrapper = new QueryWrapper<>();
        userWrapper.select("DISTINCT user_id")
                  .eq("course_id", courseId);
        int studentCount = list(userWrapper).size();
        stats.put("studentCount", studentCount);
        
        // 平均完成度（这里需要结合课程总时长计算）
        stats.put("avgCompletion", "65%"); // 示例数据
        
        return stats;
    }
}
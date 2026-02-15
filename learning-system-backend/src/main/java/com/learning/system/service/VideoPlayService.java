package com.learning.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.learning.system.dto.VideoPlayRecordDTO;
import com.learning.system.entity.VideoPlayRecord;

import java.util.List;

/**
 * 视频播放服务接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
public interface VideoPlayService extends IService<VideoPlayRecord> {
    
    /**
     * 记录视频播放
     */
    boolean recordVideoPlay(VideoPlayRecordDTO playRecordDTO, Long userId);
    
    /**
     * 获取用户视频播放记录
     */
    List<VideoPlayRecord> getUserVideoRecords(Long userId, Long courseId);
    
    /**
     * 获取课时播放记录
     */
    VideoPlayRecord getLessonPlayRecord(Long userId, Long lessonId);
    
    /**
     * 更新播放进度
     */
    boolean updatePlayProgress(Long userId, Long lessonId, Integer currentTime);
    
    /**
     * 获取用户最近播放的视频
     */
    List<VideoPlayRecord> getRecentPlays(Long userId, int limit);
    
    /**
     * 获取视频播放统计
     */
    Object getVideoPlayStats(Long courseId);
}
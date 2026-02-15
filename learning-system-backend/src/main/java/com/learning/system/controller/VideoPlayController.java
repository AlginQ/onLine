package com.learning.system.controller;

import com.learning.system.common.Result;
import com.learning.system.dto.VideoPlayRecordDTO;
import com.learning.system.entity.VideoPlayRecord;
import com.learning.system.service.VideoPlayService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 视频播放控制器
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@RestController
@RequestMapping("/video")
@RequiredArgsConstructor
public class VideoPlayController {
    
    private final VideoPlayService videoPlayService;
    
    /**
     * 记录视频播放
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PostMapping("/play")
    public Result<String> recordPlay(@RequestBody VideoPlayRecordDTO playRecordDTO) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = videoPlayService.recordVideoPlay(playRecordDTO, userId);
            if (success) {
                return Result.success("播放记录成功");
            } else {
                return Result.error("播放记录失败");
            }
        } catch (Exception e) {
            log.error("记录视频播放失败: ", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 更新播放进度
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PutMapping("/progress/{lessonId}")
    public Result<String> updateProgress(@PathVariable Long lessonId, 
                                       @RequestParam Integer currentTime) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = videoPlayService.updatePlayProgress(userId, lessonId, currentTime);
            if (success) {
                return Result.success("进度更新成功");
            } else {
                return Result.error("进度更新失败");
            }
        } catch (Exception e) {
            log.error("更新播放进度失败: ", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 获取用户视频播放记录
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/records/{courseId}")
    public Result<List<VideoPlayRecord>> getUserRecords(@PathVariable Long courseId) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            List<VideoPlayRecord> records = videoPlayService.getUserVideoRecords(userId, courseId);
            return Result.success(records);
        } catch (Exception e) {
            log.error("获取播放记录失败: ", e);
            return Result.error("获取播放记录失败");
        }
    }
    
    /**
     * 获取课时播放记录
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/record/lesson/{lessonId}")
    public Result<VideoPlayRecord> getLessonRecord(@PathVariable Long lessonId) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            VideoPlayRecord record = videoPlayService.getLessonPlayRecord(userId, lessonId);
            return Result.success(record);
        } catch (Exception e) {
            log.error("获取课时播放记录失败: ", e);
            return Result.error("获取课时播放记录失败");
        }
    }
    
    /**
     * 获取用户最近播放的视频
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/recent")
    public Result<List<VideoPlayRecord>> getRecentPlays(
            @RequestParam(defaultValue = "10") int limit) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            List<VideoPlayRecord> records = videoPlayService.getRecentPlays(userId, limit);
            return Result.success(records);
        } catch (Exception e) {
            log.error("获取最近播放记录失败: ", e);
            return Result.error("获取最近播放记录失败");
        }
    }
    
    /**
     * 获取视频播放统计
     */
    @GetMapping("/stats/{courseId}")
    public Result<Object> getVideoStats(@PathVariable Long courseId) {
        try {
            Object stats = videoPlayService.getVideoPlayStats(courseId);
            return Result.success(stats);
        } catch (Exception e) {
            log.error("获取视频统计失败: ", e);
            return Result.error("获取视频统计失败");
        }
    }
}
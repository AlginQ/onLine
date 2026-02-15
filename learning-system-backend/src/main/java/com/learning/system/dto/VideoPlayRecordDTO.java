package com.learning.system.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;

/**
 * 视频播放记录DTO
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
public class VideoPlayRecordDTO {
    
    /**
     * 课程ID
     */
    @NotNull(message = "课程ID不能为空")
    private Long courseId;
    
    /**
     * 课时ID
     */
    @NotNull(message = "课时ID不能为空")
    private Long lessonId;
    
    /**
     * 视频URL
     */
    private String videoUrl;
    
    /**
     * 当前播放时间(秒)
     */
    private Integer currentTime;
    
    /**
     * 视频总时长(秒)
     */
    private Integer duration;
    
    /**
     * 播放设备
     */
    private String device;
    
    /**
     * IP地址
     */
    private String ipAddress;
}
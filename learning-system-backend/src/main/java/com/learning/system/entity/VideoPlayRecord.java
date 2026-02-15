package com.learning.system.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 视频播放记录实体类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
@TableName("video_play_record")
public class VideoPlayRecord {
    
    /**
     * 记录ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 用户ID
     */
    private Long userId;
    
    /**
     * 课程ID
     */
    private Long courseId;
    
    /**
     * 课时ID
     */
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
    
    /**
     * 播放次数
     */
    private Integer playCount;
    
    /**
     * 最后播放时间
     */
    private LocalDateTime lastPlayTime;
    
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdTime;
    
    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedTime;
}
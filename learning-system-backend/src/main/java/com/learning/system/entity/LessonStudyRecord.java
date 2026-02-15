package com.learning.system.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 课时学习记录实体类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
@TableName("lesson_study_record")
public class LessonStudyRecord {
    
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
     * 观看时长(秒)
     */
    private Integer watchTime;
    
    /**
     * 总时长(秒)
     */
    private Integer totalTime;
    
    /**
     * 完成状态 0-未完成 1-已完成
     */
    private Integer status;
    
    /**
     * 学习次数
     */
    private Integer studyCount;
    
    /**
     * 最后学习时间
     */
    private LocalDateTime lastStudyTime;
    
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
package com.learning.system.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 用户课程学习进度实体类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
@TableName("user_course_progress")
public class UserCourseProgress {
    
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
     * 最后学习的课时ID
     */
    private Long lastLessonId;
    
    /**
     * 学习进度(百分比)
     */
    private BigDecimal progress;
    
    /**
     * 学习时长(分钟)
     */
    private Integer studyTime;
    
    /**
     * 状态 0-未开始 1-学习中 2-已完成
     */
    private Integer status;
    
    /**
     * 加入学习时间
     */
    private LocalDateTime enrollTime;
    
    /**
     * 完成时间
     */
    private LocalDateTime completeTime;
    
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
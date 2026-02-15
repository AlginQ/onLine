package com.learning.system.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;

/**
 * 学习进度更新DTO
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
public class StudyProgressDTO {
    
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
     * 观看时长(秒)
     */
    private Integer watchTime;
    
    /**
     * 总时长(秒)
     */
    private Integer totalTime;
    
    /**
     * 是否完成
     */
    private Boolean isComplete = false;
}
package com.learning.system.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 课程问题DTO
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
public class CourseQuestionDTO {
    
    /**
     * 课程ID
     */
    @NotNull(message = "课程ID不能为空")
    private Long courseId;
    
    /**
     * 问题标题
     */
    @NotBlank(message = "问题标题不能为空")
    private String title;
    
    /**
     * 问题内容
     */
    @NotBlank(message = "问题内容不能为空")
    private String content;
}
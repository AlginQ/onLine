package com.learning.system.dto;

import lombok.Data;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 课程评价DTO
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
public class CourseReviewDTO {
    
    /**
     * 课程ID
     */
    @NotNull(message = "课程ID不能为空")
    private Long courseId;
    
    /**
     * 评分 1-5星
     */
    @Min(value = 1, message = "评分不能低于1星")
    @Max(value = 5, message = "评分不能高于5星")
    private Integer rating;
    
    /**
     * 评价内容
     */
    @NotBlank(message = "评价内容不能为空")
    private String content;
}
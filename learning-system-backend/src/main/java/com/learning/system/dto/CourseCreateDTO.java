package com.learning.system.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * 课程创建DTO
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
public class CourseCreateDTO {
    
    /**
     * 课程标题
     */
    @NotBlank(message = "课程标题不能为空")
    private String title;
    
    /**
     * 课程副标题
     */
    private String subtitle;
    
    /**
     * 课程描述
     */
    private String description;
    
    /**
     * 分类ID
     */
    @NotNull(message = "请选择课程分类")
    private Long categoryId;
    
    /**
     * 价格
     */
    private BigDecimal price = BigDecimal.ZERO;
    
    /**
     * 原价
     */
    private BigDecimal originalPrice;
    
    /**
     * 难度 1-入门 2-初级 3-中级 4-高级
     */
    private Integer difficulty = 1;
}
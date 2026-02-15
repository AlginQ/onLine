package com.learning.system.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 课程笔记DTO
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
public class CourseNoteDTO {
    
    /**
     * 课程ID
     */
    @NotNull(message = "课程ID不能为空")
    private Long courseId;
    
    /**
     * 课时ID
     */
    private Long lessonId;
    
    /**
     * 笔记标题
     */
    @NotBlank(message = "笔记标题不能为空")
    private String title;
    
    /**
     * 笔记内容
     */
    @NotBlank(message = "笔记内容不能为空")
    private String content;
    
    /**
     * 是否公开 0-私有 1-公开
     */
    private Integer isPublic = 0;
    
    /**
     * 标签
     */
    private String tags;
}
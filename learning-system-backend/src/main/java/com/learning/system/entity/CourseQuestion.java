package com.learning.system.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 课程问答实体类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
@TableName("course_question")
public class CourseQuestion {
    
    /**
     * 问题ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 课程ID
     */
    private Long courseId;
    
    /**
     * 提问用户ID
     */
    private Long userId;
    
    /**
     * 问题标题
     */
    private String title;
    
    /**
     * 问题内容
     */
    private String content;
    
    /**
     * 回答数量
     */
    private Integer answerCount;
    
    /**
     * 浏览次数
     */
    private Integer viewCount;
    
    /**
     * 状态 0-未解决 1-已解决
     */
    private Integer status;
    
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
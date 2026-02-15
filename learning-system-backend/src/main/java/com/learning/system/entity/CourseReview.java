package com.learning.system.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 课程评价实体类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
@TableName("course_review")
public class CourseReview {
    
    /**
     * 评价ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 课程ID
     */
    private Long courseId;
    
    /**
     * 用户ID
     */
    private Long userId;
    
    /**
     * 评分 1-5星
     */
    private Integer rating;
    
    /**
     * 评价内容
     */
    private String content;
    
    /**
     * 状态 0-待审核 1-已发布 2-已屏蔽
     */
    private Integer status;
    
    /**
     * 有用数
     */
    private Integer helpfulCount;
    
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
package com.learning.system.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 问答回答实体类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
@TableName("question_answer")
public class QuestionAnswer {
    
    /**
     * 回答ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 问题ID
     */
    private Long questionId;
    
    /**
     * 回答用户ID
     */
    private Long userId;
    
    /**
     * 回答内容
     */
    private String content;
    
    /**
     * 是否被采纳 0-否 1-是
     */
    private Integer isAccept;
    
    /**
     * 点赞数
     */
    private Integer likeCount;
    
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
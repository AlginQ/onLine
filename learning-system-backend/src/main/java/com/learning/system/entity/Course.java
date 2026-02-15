package com.learning.system.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 课程实体类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
@TableName("course")
public class Course {
    
    /**
     * 课程ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 课程标题
     */
    private String title;
    
    /**
     * 课程副标题
     */
    private String subtitle;
    
    /**
     * 封面图片URL
     */
    private String coverImage;
    
    /**
     * 课程描述
     */
    private String description;
    
    /**
     * 分类ID
     */
    private Long categoryId;
    
    /**
     * 讲师ID
     */
    private Long teacherId;
    
    /**
     * 价格
     */
    private BigDecimal price;
    
    /**
     * 原价
     */
    private BigDecimal originalPrice;
    
    /**
     * 难度 1-入门 2-初级 3-中级 4-高级
     */
    private Integer difficulty;
    
    /**
     * 总时长(分钟)
     */
    private Integer duration;
    
    /**
     * 课时数量
     */
    private Integer lessonCount;
    
    /**
     * 学习人数
     */
    private Integer studentCount;
    
    /**
     * 状态 0-草稿 1-已发布 2-下架
     */
    private Integer status;
    
    /**
     * 是否推荐 0-否 1-是
     */
    private Integer isRecommend;
    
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
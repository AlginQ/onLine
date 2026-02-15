package com.learning.system.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 问题回答DTO
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Data
public class QuestionAnswerDTO {
    
    /**
     * 问题ID
     */
    @NotNull(message = "问题ID不能为空")
    private Long questionId;
    
    /**
     * 回答内容
     */
    @NotBlank(message = "回答内容不能为空")
    private String content;
}
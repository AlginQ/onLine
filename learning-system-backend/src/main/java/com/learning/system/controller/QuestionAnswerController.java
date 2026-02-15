package com.learning.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.learning.system.common.Result;
import com.learning.system.dto.QuestionAnswerDTO;
import com.learning.system.entity.QuestionAnswer;
import com.learning.system.service.QuestionAnswerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 问答回答控制器
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@RestController
@RequestMapping("/answers")
@RequiredArgsConstructor
public class QuestionAnswerController {
    
    private final QuestionAnswerService questionAnswerService;
    
    /**
     * 回答问题
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PostMapping
    public Result<String> answerQuestion(@RequestBody QuestionAnswerDTO answerDTO) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = questionAnswerService.answerQuestion(answerDTO, userId);
            if (success) {
                return Result.success("回答成功");
            } else {
                return Result.error("回答失败");
            }
        } catch (Exception e) {
            log.error("回答问题失败: ", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 获取问题的所有回答
     */
    @GetMapping("/question/{questionId}")
    public Result<List<QuestionAnswer>> getQuestionAnswers(@PathVariable Long questionId) {
        try {
            List<QuestionAnswer> answers = questionAnswerService.getQuestionAnswers(questionId);
            return Result.success(answers);
        } catch (Exception e) {
            log.error("获取问题回答失败: ", e);
            return Result.error("获取问题回答失败");
        }
    }
    
    /**
     * 分页获取用户回答
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/user")
    public Result<IPage<QuestionAnswer>> getUserAnswers(
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            IPage<QuestionAnswer> answers = questionAnswerService.getUserAnswers(userId, current, size);
            return Result.success(answers);
        } catch (Exception e) {
            log.error("获取用户回答失败: ", e);
            return Result.error("获取用户回答失败");
        }
    }
    
    /**
     * 获取被采纳的回答
     */
    @GetMapping("/accepted/{questionId}")
    public Result<QuestionAnswer> getAcceptedAnswer(@PathVariable Long questionId) {
        try {
            QuestionAnswer answer = questionAnswerService.getAcceptedAnswer(questionId);
            return Result.success(answer);
        } catch (Exception e) {
            log.error("获取采纳回答失败: ", e);
            return Result.error("获取采纳回答失败");
        }
    }
    
    /**
     * 删除回答
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @DeleteMapping("/{answerId}")
    public Result<String> deleteAnswer(@PathVariable Long answerId) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = questionAnswerService.deleteAnswer(answerId, userId);
            if (success) {
                return Result.success("回答删除成功");
            } else {
                return Result.error("回答删除失败");
            }
        } catch (Exception e) {
            log.error("删除回答失败: ", e);
            return Result.error("删除回答失败");
        }
    }
    
    /**
     * 点赞回答
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PostMapping("/{answerId}/like")
    public Result<String> likeAnswer(@PathVariable Long answerId) {
        try {
            boolean success = questionAnswerService.likeAnswer(answerId);
            if (success) {
                return Result.success("点赞成功");
            } else {
                return Result.error("点赞失败");
            }
        } catch (Exception e) {
            log.error("点赞回答失败: ", e);
            return Result.error("点赞回答失败");
        }
    }
    
    /**
     * 取消点赞
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @DeleteMapping("/{answerId}/like")
    public Result<String> unlikeAnswer(@PathVariable Long answerId) {
        try {
            boolean success = questionAnswerService.unlikeAnswer(answerId);
            if (success) {
                return Result.success("取消点赞成功");
            } else {
                return Result.error("取消点赞失败");
            }
        } catch (Exception e) {
            log.error("取消点赞失败: ", e);
            return Result.error("取消点赞失败");
        }
    }
    
    /**
     * 采纳回答
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @PostMapping("/{answerId}/accept")
    public Result<String> acceptAnswer(@PathVariable Long answerId) {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            boolean success = questionAnswerService.acceptAnswer(answerId, userId);
            if (success) {
                return Result.success("采纳成功");
            } else {
                return Result.error("采纳失败");
            }
        } catch (Exception e) {
            log.error("采纳回答失败: ", e);
            return Result.error("采纳回答失败");
        }
    }
    
    /**
     * 获取回答统计
     */
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("/stats")
    public Result<Object> getAnswerStats() {
        try {
            // 这里应该从JWT中获取用户ID，暂时使用固定值
            Long userId = 1L;
            Object stats = questionAnswerService.getAnswerStats(userId);
            return Result.success(stats);
        } catch (Exception e) {
            log.error("获取回答统计失败: ", e);
            return Result.error("获取回答统计失败");
        }
    }
}
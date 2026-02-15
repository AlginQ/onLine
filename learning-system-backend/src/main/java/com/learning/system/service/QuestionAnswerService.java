package com.learning.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.learning.system.dto.QuestionAnswerDTO;
import com.learning.system.entity.QuestionAnswer;

import java.util.List;

/**
 * 问答回答服务接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
public interface QuestionAnswerService extends IService<QuestionAnswer> {
    
    /**
     * 回答问题
     */
    boolean answerQuestion(QuestionAnswerDTO answerDTO, Long userId);
    
    /**
     * 获取问题的所有回答
     */
    List<QuestionAnswer> getQuestionAnswers(Long questionId);
    
    /**
     * 分页获取用户回答
     */
    IPage<QuestionAnswer> getUserAnswers(Long userId, int current, int size);
    
    /**
     * 获取被采纳的回答
     */
    QuestionAnswer getAcceptedAnswer(Long questionId);
    
    /**
     * 删除回答
     */
    boolean deleteAnswer(Long answerId, Long userId);
    
    /**
     * 点赞回答
     */
    boolean likeAnswer(Long answerId);
    
    /**
     * 取消点赞
     */
    boolean unlikeAnswer(Long answerId);
    
    /**
     * 采纳回答
     */
    boolean acceptAnswer(Long answerId, Long questionUserId);
    
    /**
     * 获取回答统计
     */
    Object getAnswerStats(Long userId);
}
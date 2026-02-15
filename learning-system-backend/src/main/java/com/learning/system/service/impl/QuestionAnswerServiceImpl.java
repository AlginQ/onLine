package com.learning.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learning.system.dto.QuestionAnswerDTO;
import com.learning.system.entity.QuestionAnswer;
import com.learning.system.mapper.QuestionAnswerMapper;
import com.learning.system.service.QuestionAnswerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 问答回答服务实现类
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class QuestionAnswerServiceImpl extends ServiceImpl<QuestionAnswerMapper, QuestionAnswer> 
        implements QuestionAnswerService {
    
    private final QuestionAnswerMapper questionAnswerMapper;
    
    @Override
    public boolean answerQuestion(QuestionAnswerDTO answerDTO, Long userId) {
        try {
            QuestionAnswer answer = new QuestionAnswer();
            answer.setQuestionId(answerDTO.getQuestionId());
            answer.setUserId(userId);
            answer.setContent(answerDTO.getContent());
            answer.setIsAccept(0);
            answer.setLikeCount(0);
            
            return save(answer);
        } catch (Exception e) {
            log.error("回答问题失败: ", e);
            return false;
        }
    }
    
    @Override
    public List<QuestionAnswer> getQuestionAnswers(Long questionId) {
        return questionAnswerMapper.selectByQuestionId(questionId);
    }
    
    @Override
    public IPage<QuestionAnswer> getUserAnswers(Long userId, int current, int size) {
        Page<QuestionAnswer> page = new Page<>(current, size);
        return questionAnswerMapper.selectByUserId(page, userId);
    }
    
    @Override
    public QuestionAnswer getAcceptedAnswer(Long questionId) {
        return questionAnswerMapper.selectAcceptedAnswer(questionId);
    }
    
    @Override
    public boolean deleteAnswer(Long answerId, Long userId) {
        QuestionAnswer answer = getById(answerId);
        if (answer != null && answer.getUserId().equals(userId)) {
            return removeById(answerId);
        }
        return false;
    }
    
    @Override
    public boolean likeAnswer(Long answerId) {
        return questionAnswerMapper.incrementLikeCount(answerId) > 0;
    }
    
    @Override
    public boolean unlikeAnswer(Long answerId) {
        return questionAnswerMapper.decrementLikeCount(answerId) > 0;
    }
    
    @Override
    public boolean acceptAnswer(Long answerId, Long questionUserId) {
        // 先取消其他回答的采纳状态
        QuestionAnswer answer = getById(answerId);
        if (answer != null) {
            questionAnswerMapper.cancelAcceptance(answer.getQuestionId());
            // 采纳当前回答
            return questionAnswerMapper.acceptAnswer(answerId) > 0;
        }
        return false;
    }
    
    @Override
    public Object getAnswerStats(Long userId) {
        Map<String, Object> stats = new HashMap<>();
        // 这里可以添加更多统计逻辑
        stats.put("userId", userId);
        return stats;
    }
}
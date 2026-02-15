package com.learning.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.learning.system.entity.QuestionAnswer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 问答回答Mapper接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Mapper
public interface QuestionAnswerMapper extends BaseMapper<QuestionAnswer> {
    
    /**
     * 获取问题的所有回答
     */
    @Select("SELECT qa.*, u.nickname as userName " +
            "FROM question_answer qa " +
            "LEFT JOIN user u ON qa.user_id = u.id " +
            "WHERE qa.question_id = #{questionId} " +
            "ORDER BY qa.is_accept DESC, qa.like_count DESC, qa.created_time ASC")
    List<QuestionAnswer> selectByQuestionId(@Param("questionId") Long questionId);
    
    /**
     * 分页获取用户回答
     */
    @Select("SELECT qa.*, u.nickname as userName, q.title as questionTitle " +
            "FROM question_answer qa " +
            "LEFT JOIN user u ON qa.user_id = u.id " +
            "LEFT JOIN course_question q ON qa.question_id = q.id " +
            "WHERE qa.user_id = #{userId} " +
            "ORDER BY qa.created_time DESC")
    IPage<QuestionAnswer> selectByUserId(Page<QuestionAnswer> page, @Param("userId") Long userId);
    
    /**
     * 获取被采纳的回答
     */
    @Select("SELECT * FROM question_answer WHERE question_id = #{questionId} AND is_accept = 1")
    QuestionAnswer selectAcceptedAnswer(@Param("questionId") Long questionId);
    
    /**
     * 统计问题回答数
     */
    @Select("SELECT COUNT(*) FROM question_answer WHERE question_id = #{questionId}")
    int countByQuestionId(@Param("questionId") Long questionId);
    
    /**
     * 增加回答点赞数
     */
    @Update("UPDATE question_answer SET like_count = like_count + 1 WHERE id = #{id}")
    int incrementLikeCount(@Param("id") Long id);
    
    /**
     * 取消回答点赞
     */
    @Update("UPDATE question_answer SET like_count = like_count - 1 WHERE id = #{id} AND like_count > 0")
    int decrementLikeCount(@Param("id") Long id);
    
    /**
     * 采纳回答
     */
    @Update("UPDATE question_answer SET is_accept = 1 WHERE id = #{id}")
    int acceptAnswer(@Param("id") Long id);
    
    /**
     * 取消采纳
     */
    @Update("UPDATE question_answer SET is_accept = 0 WHERE question_id = #{questionId}")
    int cancelAcceptance(@Param("questionId") Long questionId);
}
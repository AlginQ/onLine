package com.learning.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.learning.system.entity.CourseQuestion;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 课程问答Mapper接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
@Mapper
public interface CourseQuestionMapper extends BaseMapper<CourseQuestion> {
    
    /**
     * 分页获取课程问题
     */
    @Select("SELECT cq.*, u.nickname as userName " +
            "FROM course_question cq " +
            "LEFT JOIN user u ON cq.user_id = u.id " +
            "WHERE cq.course_id = #{courseId} " +
            "ORDER BY cq.status ASC, cq.created_time DESC")
    IPage<CourseQuestion> selectByCourseId(Page<CourseQuestion> page, @Param("courseId") Long courseId);
    
    /**
     * 分页获取用户提问
     */
    @Select("SELECT cq.*, u.nickname as userName, c.title as courseTitle " +
            "FROM course_question cq " +
            "LEFT JOIN user u ON cq.user_id = u.id " +
            "LEFT JOIN course c ON cq.course_id = c.id " +
            "WHERE cq.user_id = #{userId} " +
            "ORDER BY cq.created_time DESC")
    IPage<CourseQuestion> selectByUserId(Page<CourseQuestion> page, @Param("userId") Long userId);
    
    /**
     * 获取热门问题（按回答数排序）
     */
    @Select("SELECT cq.*, u.nickname as userName " +
            "FROM course_question cq " +
            "LEFT JOIN user u ON cq.user_id = u.id " +
            "WHERE cq.course_id = #{courseId} " +
            "ORDER BY cq.answer_count DESC, cq.view_count DESC " +
            "LIMIT #{limit}")
    IPage<CourseQuestion> selectHotQuestions(Page<CourseQuestion> page, @Param("courseId") Long courseId, 
                                           @Param("limit") int limit);
    
    /**
     * 增加问题浏览次数
     */
    @Update("UPDATE course_question SET view_count = view_count + 1 WHERE id = #{id}")
    int incrementViewCount(@Param("id") Long id);
    
    /**
     * 统计课程问题总数
     */
    @Select("SELECT COUNT(*) FROM course_question WHERE course_id = #{courseId}")
    int countByCourseId(@Param("courseId") Long courseId);
    
    /**
     * 统计用户提问总数
     */
    @Select("SELECT COUNT(*) FROM course_question WHERE user_id = #{userId}")
    int countByUserId(@Param("userId") Long userId);
}
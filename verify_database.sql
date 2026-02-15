-- 验证数据库创建状态
USE learning_system;

-- 检查表数量
SELECT COUNT(*) as table_count FROM information_schema.tables WHERE table_schema = 'learning_system';

-- 检查用户数据
SELECT '用户表数据:' as info;
SELECT id, username, nickname, role FROM user;

-- 检查课程数据
SELECT '课程表数据:' as info;
SELECT id, title, teacher_id, price, student_count FROM course;

-- 检查分类数据
SELECT '分类表数据:' as info;
SELECT id, name, parent_id FROM course_category;

-- 检查学习记录
SELECT '学习记录数据:' as info;
SELECT user_id, course_id, lesson_id, watch_time, status FROM lesson_study_record;
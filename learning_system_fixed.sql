/*
在线学习系统完整数据库脚本
修复编码问题版本
*/

-- 创建数据库
CREATE DATABASE IF NOT EXISTS learning_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE learning_system;

-- 用户表
CREATE TABLE `user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(255) NOT NULL COMMENT '密码',
  `email` VARCHAR(100) COMMENT '邮箱',
  `phone` VARCHAR(20) COMMENT '手机号',
  `nickname` VARCHAR(50) COMMENT '昵称',
  `avatar` VARCHAR(255) COMMENT '头像URL',
  `gender` TINYINT DEFAULT 0 COMMENT '性别 0-未知 1-男 2-女',
  `birthday` DATE COMMENT '生日',
  `signature` VARCHAR(255) COMMENT '个性签名',
  `role` VARCHAR(20) DEFAULT 'STUDENT' COMMENT '角色 STUDENT/TEACHER/ADMIN',
  `status` TINYINT DEFAULT 1 COMMENT '状态 0-禁用 1-正常',
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  UNIQUE KEY `uk_email` (`email`),
  INDEX `idx_role` (`role`),
  INDEX `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 课程分类表
CREATE TABLE `course_category` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `name` VARCHAR(50) NOT NULL COMMENT '分类名称',
  `parent_id` BIGINT DEFAULT 0 COMMENT '父分类ID',
  `sort` INT DEFAULT 0 COMMENT '排序',
  `icon` VARCHAR(100) COMMENT '图标',
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程分类表';

-- 课程表
CREATE TABLE `course` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '课程ID',
  `title` VARCHAR(200) NOT NULL COMMENT '课程标题',
  `subtitle` VARCHAR(300) COMMENT '副标题',
  `description` TEXT COMMENT '课程描述',
  `cover_image` VARCHAR(255) COMMENT '封面图片',
  `category_id` BIGINT COMMENT '分类ID',
  `teacher_id` BIGINT COMMENT '讲师ID',
  `price` DECIMAL(10,2) DEFAULT 0.00 COMMENT '价格',
  `origin_price` DECIMAL(10,2) COMMENT '原价',
  `difficulty` TINYINT DEFAULT 1 COMMENT '难度等级 1-初级 2-中级 3-高级',
  `duration` INT COMMENT '总时长(分钟)',
  `lesson_count` INT DEFAULT 0 COMMENT '课时数量',
  `student_count` INT DEFAULT 0 COMMENT '学习人数',
  `status` TINYINT DEFAULT 0 COMMENT '状态 0-草稿 1-已发布 2-已下架',
  `is_featured` TINYINT DEFAULT 0 COMMENT '是否推荐 0-否 1-是',
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX `idx_category_id` (`category_id`),
  INDEX `idx_teacher_id` (`teacher_id`),
  INDEX `idx_status` (`status`),
  INDEX `idx_is_featured` (`is_featured`),
  FOREIGN KEY (`category_id`) REFERENCES `course_category`(`id`) ON DELETE SET NULL,
  FOREIGN KEY (`teacher_id`) REFERENCES `user`(`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程表';

-- 课程章节表
CREATE TABLE `course_chapter` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '章节ID',
  `course_id` BIGINT NOT NULL COMMENT '课程ID',
  `title` VARCHAR(200) NOT NULL COMMENT '章节标题',
  `sort` INT DEFAULT 0 COMMENT '排序',
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX `idx_course_id` (`course_id`),
  FOREIGN KEY (`course_id`) REFERENCES `course`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程章节表';

-- 课时表
CREATE TABLE `course_lesson` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '课时ID',
  `chapter_id` BIGINT NOT NULL COMMENT '章节ID',
  `title` VARCHAR(200) NOT NULL COMMENT '课时标题',
  `description` TEXT COMMENT '课时描述',
  `video_url` VARCHAR(255) COMMENT '视频URL',
  `video_cover` VARCHAR(255) COMMENT '视频封面',
  `video_size` BIGINT COMMENT '视频大小(字节)',
  `quality_options` JSON COMMENT '视频清晰度选项',
  `duration` INT COMMENT '时长(秒)',
  `sort` INT DEFAULT 0 COMMENT '排序',
  `free_preview` TINYINT DEFAULT 0 COMMENT '是否免费预览 0-否 1-是',
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX `idx_chapter_id` (`chapter_id`),
  FOREIGN KEY (`chapter_id`) REFERENCES `course_chapter`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课时表';

-- 用户课程进度表
CREATE TABLE `user_course_progress` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '进度ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `course_id` BIGINT NOT NULL COMMENT '课程ID',
  `last_lesson_id` BIGINT COMMENT '最后学习的课时ID',
  `progress_percent` DECIMAL(5,2) DEFAULT 0.00 COMMENT '完成进度百分比',
  `completed_lessons` INT DEFAULT 0 COMMENT '已完成课时数',
  `total_lessons` INT DEFAULT 0 COMMENT '总课时数',
  `status` TINYINT DEFAULT 0 COMMENT '学习状态 0-未开始 1-学习中 2-已完成',
  `enroll_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '加入时间',
  `last_study_time` DATETIME COMMENT '最后学习时间',
  `completed_time` DATETIME COMMENT '完成时间',
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_course` (`user_id`, `course_id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_course_id` (`course_id`),
  INDEX `idx_status` (`status`),
  FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`course_id`) REFERENCES `course`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`last_lesson_id`) REFERENCES `course_lesson`(`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户课程进度表';

-- 课时学习记录表
CREATE TABLE `lesson_study_record` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '记录ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `course_id` BIGINT NOT NULL COMMENT '课程ID',
  `lesson_id` BIGINT NOT NULL COMMENT '课时ID',
  `watch_time` INT DEFAULT 0 COMMENT '观看时长(秒)',
  `total_time` INT DEFAULT 0 COMMENT '总时长(秒)',
  `status` TINYINT DEFAULT 0 COMMENT '完成状态 0-未完成 1-已完成',
  `study_count` INT DEFAULT 1 COMMENT '学习次数',
  `last_study_time` DATETIME COMMENT '最后学习时间',
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_course_lesson` (`user_id`, `course_id`, `lesson_id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_course_id` (`course_id`),
  INDEX `idx_lesson_id` (`lesson_id`),
  INDEX `idx_last_study_time` (`last_study_time`),
  FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`course_id`) REFERENCES `course`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`lesson_id`) REFERENCES `course_lesson`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课时学习记录表';

-- 课程评价表
CREATE TABLE `course_review` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '评价ID',
  `course_id` BIGINT NOT NULL COMMENT '课程ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `rating` TINYINT NOT NULL COMMENT '评分 1-5星',
  `content` TEXT COMMENT '评价内容',
  `status` TINYINT DEFAULT 0 COMMENT '状态 0-待审核 1-已通过 2-已拒绝',
  `helpful_count` INT DEFAULT 0 COMMENT '有帮助数',
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX `idx_course_id` (`course_id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_rating` (`rating`),
  INDEX `idx_status` (`status`),
  FOREIGN KEY (`course_id`) REFERENCES `course`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程评价表';

-- 课程笔记表
CREATE TABLE `course_note` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '笔记ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `course_id` BIGINT NOT NULL COMMENT '课程ID',
  `lesson_id` BIGINT COMMENT '课时ID',
  `title` VARCHAR(200) NOT NULL COMMENT '笔记标题',
  `content` TEXT COMMENT '笔记内容',
  `is_public` TINYINT DEFAULT 0 COMMENT '是否公开 0-私有 1-公开',
  `tags` VARCHAR(255) COMMENT '标签',
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_course_id` (`course_id`),
  INDEX `idx_lesson_id` (`lesson_id`),
  INDEX `idx_is_public` (`is_public`),
  INDEX `idx_tags` (`tags`),
  FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`course_id`) REFERENCES `course`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`lesson_id`) REFERENCES `course_lesson`(`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程笔记表';

-- 课程问题表
CREATE TABLE `course_question` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '问题ID',
  `course_id` BIGINT NOT NULL COMMENT '课程ID',
  `user_id` BIGINT NOT NULL COMMENT '提问用户ID',
  `title` VARCHAR(200) NOT NULL COMMENT '问题标题',
  `content` TEXT COMMENT '问题内容',
  `answer_count` INT DEFAULT 0 COMMENT '回答数',
  `view_count` INT DEFAULT 0 COMMENT '浏览数',
  `status` TINYINT DEFAULT 0 COMMENT '状态 0-未解决 1-已解决',
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX `idx_course_id` (`course_id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_status` (`status`),
  INDEX `idx_view_count` (`view_count`),
  INDEX `idx_answer_count` (`answer_count`),
  FOREIGN KEY (`course_id`) REFERENCES `course`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程问题表';

-- 问答回答表
CREATE TABLE `question_answer` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '回答ID',
  `question_id` BIGINT NOT NULL COMMENT '问题ID',
  `user_id` BIGINT NOT NULL COMMENT '回答用户ID',
  `content` TEXT NOT NULL COMMENT '回答内容',
  `is_accept` TINYINT DEFAULT 0 COMMENT '是否被采纳 0-否 1-是',
  `like_count` INT DEFAULT 0 COMMENT '点赞数',
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX `idx_question_id` (`question_id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_is_accept` (`is_accept`),
  INDEX `idx_like_count` (`like_count`),
  FOREIGN KEY (`question_id`) REFERENCES `course_question`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='问答回答表';

-- 视频播放记录表
CREATE TABLE `video_play_record` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '记录ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `course_id` BIGINT NOT NULL COMMENT '课程ID',
  `lesson_id` BIGINT NOT NULL COMMENT '课时ID',
  `video_url` VARCHAR(255) COMMENT '视频URL',
  `current_time` INT DEFAULT 0 COMMENT '当前播放时间(秒)',
  `duration` INT COMMENT '视频总时长(秒)',
  `device` VARCHAR(50) COMMENT '播放设备',
  `ip_address` VARCHAR(45) COMMENT 'IP地址',
  `play_count` INT DEFAULT 1 COMMENT '播放次数',
  `last_play_time` DATETIME COMMENT '最后播放时间',
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_lesson` (`user_id`, `lesson_id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_course_id` (`course_id`),
  INDEX `idx_lesson_id` (`lesson_id`),
  INDEX `idx_last_play_time` (`last_play_time`),
  FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`course_id`) REFERENCES `course`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`lesson_id`) REFERENCES `course_lesson`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='视频播放记录表';

-- 视频上传记录表
CREATE TABLE `video_upload_record` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '记录ID',
  `lesson_id` BIGINT NOT NULL COMMENT '课时ID',
  `original_name` VARCHAR(255) NOT NULL COMMENT '原始文件名',
  `file_path` VARCHAR(255) NOT NULL COMMENT '文件路径',
  `file_size` BIGINT COMMENT '文件大小(字节)',
  `upload_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '上传时间',
  `uploader_id` BIGINT COMMENT '上传者ID',
  `status` TINYINT DEFAULT 0 COMMENT '状态 0-上传中 1-上传完成 2-上传失败',
  `error_message` TEXT COMMENT '错误信息',
  PRIMARY KEY (`id`),
  INDEX `idx_lesson_id` (`lesson_id`),
  INDEX `idx_uploader_id` (`uploader_id`),
  FOREIGN KEY (`lesson_id`) REFERENCES `course_lesson`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`uploader_id`) REFERENCES `user`(`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='视频上传记录表';

-- 插入初始数据
-- 插入默认分类
INSERT INTO `course_category` (`name`, `parent_id`, `sort`, `icon`) VALUES 
('前端开发', 0, 1, 'frontend'),
('后端开发', 0, 2, 'backend'),
('移动开发', 0, 3, 'mobile'),
('人工智能', 0, 4, 'ai'),
('数据库', 0, 5, 'database');

-- 插入测试用户 (密码都是 123456 的BCrypt加密)
INSERT INTO `user` (`username`, `password`, `email`, `nickname`, `role`, `status`) VALUES 
('admin', '$2a$10$8K1p/a0dhrxiowP.dnkgNORTWgdEDHn5L2/xjpEWuC.QQv4rKO9jO', 'admin@example.com', '管理员', 'ADMIN', 1),
('teacher1', '$2a$10$8K1p/a0dhrxiowP.dnkgNORTWgdEDHn5L2/xjpEWuC.QQv4rKO9jO', 'teacher1@example.com', '张老师', 'TEACHER', 1),
('student1', '$2a$10$8K1p/a0dhrxiowP.dnkgNORTWgdEDHn5L2/xjpEWuC.QQv4rKO9jO', 'student1@example.com', '小明', 'STUDENT', 1),
('student2', '$2a$10$8K1p/a0dhrxiowP.dnkgNORTWgdEDHn5L2/xjpEWuC.QQv4rKO9jO', 'student2@example.com', '小红', 'STUDENT', 1);

-- 插入测试课程
INSERT INTO `course` (`title`, `subtitle`, `description`, `cover_image`, `category_id`, `teacher_id`, `price`, `difficulty`, `duration`, `lesson_count`, `student_count`, `status`, `is_featured`) VALUES 
('Vue.js从入门到精通', '全面掌握Vue.js核心概念与实战技巧', '本课程带你从零开始学习Vue.js，涵盖基础语法、组件化开发、状态管理等核心内容', 'https://example.com/vue-cover.jpg', 1, 2, 299.00, 2, 1200, 30, 156, 1, 1),
('Spring Boot企业级开发', '构建现代化Java Web应用的最佳实践', '深入学习Spring Boot框架，掌握企业级应用开发的核心技术', 'https://example.com/spring-cover.jpg', 2, 2, 399.00, 3, 1500, 40, 89, 1, 1),
('React Native移动开发', '一次学习，多端部署的跨平台解决方案', '使用React Native开发iOS和Android应用，提高开发效率', 'https://example.com/react-native-cover.jpg', 3, 2, 349.00, 2, 1350, 35, 123, 1, 0);

-- 插入章节和课时数据
INSERT INTO `course_chapter` (`course_id`, `title`, `sort`) VALUES 
(1, '第一章：Vue.js基础', 1),
(1, '第二章：组件化开发', 2),
(1, '第三章：状态管理', 3);

INSERT INTO `course_lesson` (`chapter_id`, `title`, `description`, `video_url`, `duration`, `sort`, `free_preview`) VALUES 
(1, 'Vue.js简介与环境搭建', '了解Vue.js的发展历程和特性，配置开发环境', 'http://example.com/vue-intro.mp4', 600, 1, 1),
(1, '模板语法与指令', '学习Vue.js的模板语法和常用指令', 'http://example.com/vue-template.mp4', 800, 2, 1),
(2, '组件基础', '掌握Vue组件的基本概念和使用方法', 'http://example.com/vue-component.mp4', 1200, 1, 0),
(2, '组件通信', '学习父子组件间的数据传递和事件处理', 'http://example.com/vue-communication.mp4', 1000, 2, 0),
(3, 'Vuex状态管理', '使用Vuex进行全局状态管理', 'http://example.com/vuex.mp4', 1500, 1, 0);

-- 插入学习记录数据
INSERT INTO `lesson_study_record` (`user_id`, `course_id`, `lesson_id`, `watch_time`, `total_time`, `status`, `study_count`, `last_study_time`) VALUES
(3, 1, 1, 500, 600, 1, 3, '2026-02-15 10:30:00'),
(3, 1, 2, 800, 800, 1, 2, '2026-02-15 11:15:00'),
(3, 1, 3, 1200, 1200, 1, 1, '2026-02-15 14:20:00');

-- 插入课程评价数据
INSERT INTO `course_review` (`course_id`, `user_id`, `rating`, `content`, `status`, `helpful_count`) VALUES
(1, 3, 5, '课程内容非常丰富，讲解清晰易懂，强烈推荐！', 1, 15),
(1, 4, 4, '老师讲得很好，不过部分内容可以更深入一些。', 1, 8),
(2, 3, 5, '实用性强，学完就能上手实践，很棒的课程！', 1, 12);

-- 插入课程笔记数据
INSERT INTO `course_note` (`user_id`, `course_id`, `lesson_id`, `title`, `content`, `is_public`, `tags`) VALUES
(3, 1, 1, '第一章学习要点', '这节课主要介绍了基础知识，重点要掌握变量声明和基本语法...', 1, '基础,语法'),
(3, 1, 2, '环境配置注意事项', '安装过程中遇到的问题及解决方案：1. 环境变量配置 2. 版本兼容性...', 1, '环境配置,问题解决'),
(4, 1, 3, '数据类型总结', 'JS中的数据类型包括：基本类型（number,string,boolean,null,undefined,symbol,bigint）和引用类型（object,array,function）', 0, '数据类型,JS');

-- 插入问答数据
INSERT INTO `course_question` (`course_id`, `user_id`, `title`, `content`, `answer_count`, `view_count`, `status`) VALUES
(1, 3, '关于变量作用域的问题', '在JavaScript中，var、let、const声明的变量有什么区别？它们的作用域是如何工作的？', 3, 45, 1),
(1, 4, '异步编程疑问', 'Promise和async/await的区别是什么？在什么场景下使用哪种方式更好？', 2, 32, 0),
(2, 3, 'Spring Boot启动原理', 'Spring Boot是如何实现自动配置的？启动过程是怎样的？', 1, 28, 0);

INSERT INTO `question_answer` (`question_id`, `user_id`, `content`, `is_accept`, `like_count`) VALUES
(1, 4, 'var是函数作用域，会提升；let和const是块级作用域，不会提升。const声明的变量不能重新赋值。', 1, 15),
(1, 2, '补充一点：let允许重新赋值，const不允许。在循环中使用let可以避免闭包陷阱。', 0, 8),
(1, 1, '还有一个重要区别：var会污染全局对象，在严格模式下let和const不会。', 0, 5),
(2, 3, 'Promise是异步操作的对象表示，async/await是语法糖。Promise链式调用，async/await更像同步代码。', 0, 12);

-- 插入视频播放记录
INSERT INTO `video_play_record` (`user_id`, `course_id`, `lesson_id`, `video_url`, `current_time`, `duration`, `device`, `ip_address`, `play_count`, `last_play_time`) VALUES
(3, 1, 1, 'http://example.com/vue-intro.mp4', 300, 600, 'Chrome', '192.168.1.100', 3, '2026-02-15 10:30:00'),
(3, 1, 2, 'http://example.com/vue-template.mp4', 800, 1200, 'Chrome', '192.168.1.100', 2, '2026-02-15 11:15:00'),
(4, 1, 3, 'http://example.com/vue-component.mp4', 1200, 1800, 'Mobile Safari', '192.168.1.101', 1, '2026-02-15 14:20:00');

COMMIT;
/*
在线学习系统数据库初始化脚本
使用MySQL 8.0+语法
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

-- 插入测试数据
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

COMMIT;
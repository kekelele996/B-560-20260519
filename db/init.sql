SET NAMES utf8mb4;
SET CHARACTER SET utf8mb4;

-- ============================================
-- 学生信息采集系统数据库初始化脚本
-- Database: student_collect
-- ============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS student_collect 
    DEFAULT CHARACTER SET utf8mb4 
    COLLATE utf8mb4_unicode_ci;

USE student_collect;

-- ----------------------------
-- 用户表
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码',
    `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
    `role` VARCHAR(20) NOT NULL DEFAULT 'USER' COMMENT '角色: ADMIN-管理员, USER-普通用户',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像URL',
    `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0-未删除, 1-已删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- ----------------------------
-- 学生信息表
-- ----------------------------
DROP TABLE IF EXISTS `student`;
CREATE TABLE `student` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `student_no` VARCHAR(20) NOT NULL COMMENT '学号',
    `name` VARCHAR(50) NOT NULL COMMENT '姓名',
    `gender` VARCHAR(10) NOT NULL COMMENT '性别',
    `birth_date` DATE NOT NULL COMMENT '出生日期',
    `id_card` VARCHAR(18) NOT NULL COMMENT '身份证号',
    `phone` VARCHAR(20) NOT NULL COMMENT '手机号',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `ethnicity` VARCHAR(20) DEFAULT NULL COMMENT '民族',
    `political_status` VARCHAR(50) DEFAULT NULL COMMENT '政治面貌',
    `address` VARCHAR(200) DEFAULT NULL COMMENT '家庭住址',
    `emergency_contact` VARCHAR(50) DEFAULT NULL COMMENT '紧急联系人',
    `emergency_phone` VARCHAR(20) DEFAULT NULL COMMENT '紧急联系电话',
    `health_status` VARCHAR(100) DEFAULT NULL COMMENT '健康状况',
    `enrollment_year` INT DEFAULT NULL COMMENT '入学年份',
    `class_name` VARCHAR(50) DEFAULT NULL COMMENT '班级',
    `major` VARCHAR(100) DEFAULT NULL COMMENT '专业',
    `college` VARCHAR(100) DEFAULT NULL COMMENT '学院',
    `remarks` TEXT DEFAULT NULL COMMENT '备注',
    `status` TINYINT NOT NULL DEFAULT 0 COMMENT '状态: 0-未提交, 1-待审核, 2-已通过, 3-已退回',
    `created_by` BIGINT DEFAULT NULL COMMENT '创建人ID',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0-未删除, 1-已删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_student_no` (`student_no`),
    UNIQUE KEY `uk_id_card` (`id_card`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学生信息表';

-- ----------------------------
-- 信息采集模板表
-- ----------------------------
DROP TABLE IF EXISTS `info_template`;
CREATE TABLE `info_template` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` VARCHAR(100) NOT NULL COMMENT '模板名称',
    `description` VARCHAR(500) DEFAULT NULL COMMENT '模板描述',
    `fields_config` JSON DEFAULT NULL COMMENT '字段配置(JSON格式)',
    `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 0-停用, 1-启用',
    `start_time` DATETIME DEFAULT NULL COMMENT '开始时间',
    `end_time` DATETIME DEFAULT NULL COMMENT '结束时间',
    `created_by` BIGINT DEFAULT NULL COMMENT '创建人ID',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0-未删除, 1-已删除',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='信息采集模板表';

-- ----------------------------
-- 信息提交记录表
-- ----------------------------
DROP TABLE IF EXISTS `info_submission`;
CREATE TABLE `info_submission` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `template_id` BIGINT NOT NULL COMMENT '模板ID',
    `student_id` BIGINT NOT NULL COMMENT '学生ID',
    `submitted_data` JSON DEFAULT NULL COMMENT '提交的数据(JSON格式)',
    `status` TINYINT NOT NULL DEFAULT 0 COMMENT '状态: 0-待审核, 1-已通过, 2-已退回',
    `submitted_at` DATETIME DEFAULT NULL COMMENT '提交时间',
    `reviewed_by` BIGINT DEFAULT NULL COMMENT '审核人ID',
    `reviewed_at` DATETIME DEFAULT NULL COMMENT '审核时间',
    `review_comment` TEXT DEFAULT NULL COMMENT '审核意见',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0-未删除, 1-已删除',
    PRIMARY KEY (`id`),
    KEY `idx_template_id` (`template_id`),
    KEY `idx_student_id` (`student_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='信息提交记录表';

-- ============================================
-- 初始化数据
-- ============================================

-- 管理员账号 (密码: admin123, MD5加密)
INSERT INTO `sys_user` (`username`, `password`, `nickname`, `role`, `email`, `status`) VALUES
('admin', '886c8374865933a718075d8315750bf6', 'Admin', 'ADMIN', 'admin@example.com', 1),
('user', 'c01070a5dec937b407b37e6059b3ad26', 'User', 'USER', 'user@example.com', 1);

-- 信息采集模板
INSERT INTO `info_template` (`name`, `description`, `fields_config`, `status`, `start_time`, `end_time`, `created_by`) VALUES
('2024 Student Info Collection', 'Collect basic student information', 
'[{"field":"studentNo","label":"Student ID","type":"input","required":true},{"field":"name","label":"Name","type":"input","required":true},{"field":"gender","label":"Gender","type":"select","options":["Male","Female"],"required":true}]',
1, '2024-01-01 00:00:00', '2026-12-31 23:59:59', 1),
('New Student Registration', 'New student registration form', 
'[{"field":"name","label":"Name","type":"input","required":true},{"field":"idCard","label":"ID Card","type":"input","required":true}]',
1, '2024-01-01 00:00:00', '2026-12-31 23:59:59', 1);

-- 示例学生数据
INSERT INTO `student` (`student_no`, `name`, `gender`, `birth_date`, `id_card`, `phone`, `email`, `ethnicity`, `political_status`, `address`, `emergency_contact`, `emergency_phone`, `health_status`, `enrollment_year`, `class_name`, `major`, `college`, `status`, `created_by`) VALUES
('2024001001', 'Zhang San', 'Male', '2005-03-15', '110101200503151234', '13800138001', 'zhangsan@example.com', 'Han', 'Member', 'Beijing Haidian District', 'Father', '13900139001', 'Healthy', 2024, 'CS2401', 'Computer Science', 'School of CS', 2, 1),
('2024001002', 'Li Si', 'Female', '2005-06-20', '110101200506201235', '13800138002', 'lisi@example.com', 'Han', 'Member', 'Beijing Chaoyang District', 'Mother', '13900139002', 'Healthy', 2024, 'CS2401', 'Computer Science', 'School of CS', 2, 1),
('2024001003', 'Wang Wu', 'Male', '2005-09-10', '110101200509101236', '13800138003', 'wangwu@example.com', 'Hui', 'Citizen', 'Beijing Xicheng District', 'Father', '13900139003', 'Healthy', 2024, 'CS2402', 'Software Engineering', 'School of CS', 1, 1),
('2024002001', 'Zhao Liu', 'Female', '2005-12-25', '110101200512251237', '13800138004', 'zhaoliu@example.com', 'Han', 'Member', 'Shanghai Pudong', 'Mother', '13900139004', 'Healthy', 2024, 'EE2401', 'Electronic Engineering', 'School of EE', 0, 1),
('2024002002', 'Qian Qi', 'Male', '2005-01-30', '110101200501301238', '13800138005', 'qianqi@example.com', 'Han', 'Party Member', 'Guangzhou Tianhe', 'Father', '13900139005', 'Healthy', 2024, 'EE2401', 'Electronic Engineering', 'School of EE', 3, 1);

-- 提交记录数据 (与学生状态对应)
-- Student 1 (Zhang San) status=2(approved) -> submission status=1(approved)
-- Student 2 (Li Si) status=2(approved) -> submission status=1(approved)  
-- Student 3 (Wang Wu) status=1(pending) -> submission status=0(pending)
-- Student 4 (Zhao Liu) status=0(not submitted) -> no submission
-- Student 5 (Qian Qi) status=3(rejected) -> submission status=2(rejected)
INSERT INTO `info_submission` (`template_id`, `student_id`, `submitted_data`, `status`, `submitted_at`, `reviewed_by`, `reviewed_at`, `deleted`) VALUES
(1, 1, '{"studentNo":"2024001001","name":"Zhang San","gender":"Male"}', 1, '2026-01-15 10:00:00', 1, '2026-01-16 14:30:00', 0),
(1, 2, '{"studentNo":"2024001002","name":"Li Si","gender":"Female"}', 1, '2026-01-15 11:00:00', 1, '2026-01-16 15:00:00', 0),
(1, 3, '{"studentNo":"2024001003","name":"Wang Wu","gender":"Male"}', 0, '2026-01-20 09:30:00', NULL, NULL, 0),
(1, 5, '{"studentNo":"2024002002","name":"Qian Qi","gender":"Male"}', 2, '2026-01-18 14:00:00', 1, '2026-01-19 10:00:00', 0);

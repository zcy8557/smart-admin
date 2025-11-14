-- ----------------------------
-- Add new columns to t_employee table for extended employee fields
-- ----------------------------
ALTER TABLE `t_employee` 
ADD COLUMN `education` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '学历' AFTER `remark`,
ADD COLUMN `title_degree` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '职称' AFTER `education`,
ADD COLUMN `duty` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '职务' AFTER `title_degree`,
ADD COLUMN `major` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '专业' AFTER `duty`,
ADD COLUMN `mobile` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '手机号' AFTER `major`,
ADD COLUMN `post` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '岗位' AFTER `mobile`,
ADD COLUMN `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '地址' AFTER `post`,
ADD COLUMN `myorg_id` bigint(0) DEFAULT NULL COMMENT '我的组织ID' AFTER `address`;
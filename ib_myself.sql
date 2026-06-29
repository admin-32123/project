/*
 Navicat Premium Data Transfer

 Source Server         : MySQL
 Source Server Type    : MySQL
 Source Server Version : 80032
 Source Host           : localhost:3306
 Source Schema         : ib_myself

 Target Server Type    : MySQL
 Target Server Version : 80032
 File Encoding         : 65001

 Date: 06/18/2025 12:08:27
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for bus
-- ----------------------------
DROP TABLE IF EXISTS `bus`;
CREATE TABLE `bus`  (
  `busCode` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `busLicense` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `busStatus` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `busType` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `startTime` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  PRIMARY KEY (`busCode`) USING BTREE,
  INDEX `busLicense`(`busLicense`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bus (时间统一为2025-06-18)
-- ----------------------------
INSERT INTO `bus` VALUES ('1', '鄂C-11111', '关闭', '公交', '2025-06-18');
INSERT INTO `bus` VALUES ('2', '鄂C-12345', '开启', '公交', '2025-06-18');
INSERT INTO `bus` VALUES ('3', '鄂C-23456', '开启', '公交', '2025-06-18');
INSERT INTO `bus` VALUES ('4', '鄂C-34567', '关闭', '公交', '2025-06-18');

-- ----------------------------
-- Table structure for line
-- ----------------------------
DROP TABLE IF EXISTS `line`;
CREATE TABLE `line`  (
  `lineCode` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `lineName` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `status` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `startLineTime` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `direction` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `startStation` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `endStation` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  PRIMARY KEY (`lineCode`) USING BTREE,
  INDEX `startStation`(`startStation`) USING BTREE,
  INDEX `endStation`(`endStation`) USING BTREE,
  CONSTRAINT `line_ibfk_1` FOREIGN KEY (`startStation`) REFERENCES `station` (`stationName`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `line_ibfk_2` FOREIGN KEY (`endStation`) REFERENCES `station` (`stationName`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of line (时间统一为2025-06-18)
-- ----------------------------
INSERT INTO `line` VALUES ('1', '北京路', '关闭', '2025-06-18', '上行', NULL, NULL);
INSERT INTO `line` VALUES ('2', '张湾路', '开启', '2025-06-18', '上行', '大业路', '南岳路');
INSERT INTO `line` VALUES ('3', '上海路', '开启', '2025-06-18', '下行', '桂花路', NULL);
INSERT INTO `line` VALUES ('5', '黄石路', '关闭', '2025-06-18', '下行', '桂花路', '十堰北站');

-- ----------------------------
-- Table structure for line_station_ref
-- ----------------------------
DROP TABLE IF EXISTS `line_station_ref`;
CREATE TABLE `line_station_ref`  (
  `id` varchar(225) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `lineCode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `stationCode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `stationOrder` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `lineCode`(`lineCode`) USING BTREE,
  INDEX `stationCode`(`stationCode`) USING BTREE,
  CONSTRAINT `line_station_ref_ibfk_1` FOREIGN KEY (`lineCode`) REFERENCES `line` (`lineCode`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `line_station_ref_ibfk_2` FOREIGN KEY (`stationCode`) REFERENCES `station` (`stationCode`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for scheduling
-- ----------------------------
DROP TABLE IF EXISTS `scheduling`;
CREATE TABLE `scheduling`  (
  `code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `lineCode` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `busLinense` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `tcNumber` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `tcTime` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `userCode` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `startTime` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  PRIMARY KEY (`code`) USING BTREE,
  INDEX `lineCode`(`lineCode`) USING BTREE,
  INDEX `userCode`(`userCode`) USING BTREE,
  INDEX `scheduling_ibfk_1`(`busLinense`) USING BTREE,
  CONSTRAINT `scheduling_ibfk_1` FOREIGN KEY (`busLinense`) REFERENCES `bus` (`busLicense`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `scheduling_ibfk_2` FOREIGN KEY (`userCode`) REFERENCES `user` (`idcode`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of scheduling (时间统一为2025-06-18)
-- ----------------------------
INSERT INTO `scheduling` VALUES ('1', '1', '鄂C-11111', '2', '30', '1', '2025-06-18 08:00:00');
INSERT INTO `scheduling` VALUES ('2', '1', '鄂C-11111', '2', '30', '2', '2025-06-18 09:00:00');
INSERT INTO `scheduling` VALUES ('4', '3', '鄂C-23456', '2', '60', '3', '2025-06-18 15:00:00');
INSERT INTO `scheduling` VALUES ('5', '2', '鄂C-12345', '3', '35', '2', '2025-06-18 10:00:00');

-- ----------------------------
-- Table structure for station
-- ----------------------------
DROP TABLE IF EXISTS `station`;
CREATE TABLE `station`  (
  `stationCode` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `stationName` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `longitude` decimal(9,6) NOT NULL,
  `latitude` decimal(9,6) NOT NULL,
  `region` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `street` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `createTime` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  PRIMARY KEY (`stationCode`) USING BTREE,
  INDEX `stationName`(`stationName`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of station (新增创建时间字段)
-- ----------------------------
INSERT INTO `station` VALUES ('1', '桂花路', 110.798500, 32.640000, '十堰市', '茅箭区', '2025-06-18');
INSERT INTO `station` VALUES ('2', '十堰北站', 110.805000, 32.625000, '十堰市', '张湾区', '2025-06-18');
INSERT INTO `station` VALUES ('3', '大业路', 110.810000, 32.655000, '十堰市', '茅箭区', '2025-06-18');
INSERT INTO `station` VALUES ('5', '南岳路', 110.775000, 32.645000, '十堰市', '张湾区', '2025-06-18');

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `idcode` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `pass` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '123456',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `idCard` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `driving` int(0) DEFAULT NULL,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `createTime` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  PRIMARY KEY (`idcode`) USING BTREE,
  INDEX `name`(`name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user (新增创建时间字段)
-- ----------------------------
INSERT INTO `user` VALUES ('1', '张三', '030527', '13800138001', '420302199001011234', 5, '管理员', '2025-06-18');
INSERT INTO `user` VALUES ('2', '李四', '123456', '13900139002', '420303199502022345', 3, '调度员', '2025-06-18');
INSERT INTO `user` VALUES ('3', '王五', '123456', '13700137003', '420304200003033456', 2, '驾驶员', '2025-06-18');

SET FOREIGN_KEY_CHECKS = 1;

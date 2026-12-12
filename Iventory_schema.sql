CREATE DATABASE  IF NOT EXISTS `inventory` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `inventory`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: inventory
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `cleaning_supplies`
--

DROP TABLE IF EXISTS `cleaning_supplies`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cleaning_supplies` (
  `barcode` varchar(20) NOT NULL,
  `name` varchar(50) NOT NULL,
  `price` decimal(5,2) DEFAULT NULL,
  `stock` int DEFAULT NULL,
  UNIQUE KEY `barcode` (`barcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cleaning_supplies`
--

LOCK TABLES `cleaning_supplies` WRITE;
/*!40000 ALTER TABLE `cleaning_supplies` DISABLE KEYS */;
INSERT INTO `cleaning_supplies` VALUES ('04001','Dish Soap',3.49,20),('04002','Laundry Detergent',8.99,20),('04003','Disinfecting Wipes',4.99,20),('04004','Glass Cleaner',3.99,20),('04005','Paper Towels (2 Rolls)',5.49,20),('04006','Trash Bags (20 Count)',6.99,20),('04007','All-Purpose Cleaner',4.49,20),('04008','Toilet Bowl Cleaner',3.99,20),('04009','Bathroom Cleaner',4.99,20),('04010','Floor Cleaner',5.99,20),('04011','Bleach',4.49,20),('04012','Sponges (Pack)',2.99,20),('04013','Scrub Brush',3.49,20),('04014','Microfiber Cloths',5.99,20),('04015','Rubber Gloves',3.99,20),('04016','Broom',9.99,20),('04017','Dustpan',4.99,20),('04018','Mop',12.99,20),('04019','Mop Bucket',8.99,20),('04020','Air Freshener',3.49,20),('04021','Furniture Polish',4.99,20),('04022','Carpet Cleaner',7.99,20),('04023','Drain Cleaner',6.99,20),('04024','Toilet Brush',5.49,20),('04025','Cleaning Duster',4.99,20);
/*!40000 ALTER TABLE `cleaning_supplies` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employee`
--

DROP TABLE IF EXISTS `employee`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employee` (
  `id` varchar(20) NOT NULL,
  `password` varchar(50) NOT NULL,
  `role` enum('Employee','Manager') NOT NULL DEFAULT 'Employee',
  UNIQUE KEY `id` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employee`
--

LOCK TABLES `employee` WRITE;
/*!40000 ALTER TABLE `employee` DISABLE KEYS */;
INSERT INTO `employee` VALUES ('12345','password','Employee'),('2','2','Employee'),('AAA','111','Manager');
/*!40000 ALTER TABLE `employee` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `food`
--

DROP TABLE IF EXISTS `food`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `food` (
  `barcode` varchar(20) NOT NULL,
  `name` varchar(50) NOT NULL,
  `price` decimal(5,2) DEFAULT NULL,
  `stock` int DEFAULT NULL,
  UNIQUE KEY `barcode` (`barcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `food`
--

LOCK TABLES `food` WRITE;
/*!40000 ALTER TABLE `food` DISABLE KEYS */;
INSERT INTO `food` VALUES ('01001','Potato Chips',2.49,117),('01002','Chocolate Bar',1.99,61),('01003','Bottled Water',1.25,19),('01004','Canned Soda',1.50,19),('01005','Instant Noodles',0.99,20),('01006','Chocolate Chip Cookies',3.49,20),('01007','Breakfast Cereal',4.99,20),('01008','Granola Bars',3.99,20),('01009','Peanut Butter',3.49,20),('01010','Strawberry Jam',2.99,20),('01011','White Bread',2.49,20),('01012','Macaroni and Cheese',1.79,20),('01013','Canned Soup',2.29,20),('01014','Microwave Popcorn',3.49,20),('01015','Crackers',2.99,20),('01016','Gummy Candy',1.99,20),('01017','Chewing Gum',1.49,20),('01018','Trail Mix',4.99,20),('01019','Applesauce Cups',3.49,20),('01020','Canned Tuna',1.99,20),('01021','Spaghetti Pasta',1.79,20),('01022','Pasta Sauce',2.99,20),('01023','Pancake Mix',3.99,20),('01024','Maple Syrup',4.49,20),('01025','Fruit Snacks',2.99,20);
/*!40000 ALTER TABLE `food` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `office_supplies`
--

DROP TABLE IF EXISTS `office_supplies`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `office_supplies` (
  `barcode` varchar(20) NOT NULL,
  `name` varchar(50) NOT NULL,
  `price` decimal(5,2) DEFAULT NULL,
  `stock` int DEFAULT NULL,
  UNIQUE KEY `barcode` (`barcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `office_supplies`
--

LOCK TABLES `office_supplies` WRITE;
/*!40000 ALTER TABLE `office_supplies` DISABLE KEYS */;
INSERT INTO `office_supplies` VALUES ('03001','Ballpoint Pens (Pack)',2.99,20),('03002','Pencils (Pack)',1.99,20),('03003','Spiral Notebook',3.49,20),('03004','Sticky Notes',2.49,20),('03005','Printer Paper (500 Sheets)',6.99,20),('03006','Highlighters (Pack)',4.49,20),('03007','Permanent Markers',3.99,20),('03008','Paper Clips',1.49,20),('03009','Binder Clips',2.99,20),('03010','Stapler',5.99,20),('03011','Staples (Box)',1.99,20),('03012','Scissors',3.49,20),('03013','Tape Dispenser',4.99,20),('03014','Clear Tape',1.99,20),('03015','Glue Sticks',2.49,20),('03016','File Folders',4.99,20),('03017','Three-Ring Binder',5.49,20),('03018','Index Cards',2.29,20),('03019','Erasers (Pack)',1.49,20),('03020','Pencil Sharpener',2.99,20),('03021','Ruler',1.99,20),('03022','Desk Organizer',8.99,20),('03023','Correction Tape',2.49,20),('03024','Envelopes (Pack)',3.99,20),('03025','Clipboard',4.99,20);
/*!40000 ALTER TABLE `office_supplies` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `toys`
--

DROP TABLE IF EXISTS `toys`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `toys` (
  `barcode` varchar(20) NOT NULL,
  `name` varchar(50) NOT NULL,
  `price` decimal(5,2) DEFAULT NULL,
  `stock` int DEFAULT NULL,
  UNIQUE KEY `barcode` (`barcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `toys`
--

LOCK TABLES `toys` WRITE;
/*!40000 ALTER TABLE `toys` DISABLE KEYS */;
INSERT INTO `toys` VALUES ('02001','Toy Car',4.99,20),('02002','Action Figure',9.99,20),('02003','Stuffed Animal',7.99,20),('02004','Building Blocks Set',12.99,20),('02005','Jigsaw Puzzle',5.99,20),('02006','Bouncy Ball',1.99,20),('02007','Yo-Yo',2.99,20),('02008','Jump Rope',4.49,20),('02009','Toy Dinosaur',6.99,20),('02010','Toy Robot',14.99,20),('02011','Coloring Book',2.99,20),('02012','Modeling Clay',4.99,20),('02013','Toy Train',8.99,20),('02014','Toy Airplane',5.99,20),('02015','Doll',11.99,20),('02016','Toy Kitchen Set',19.99,20),('02017','Water Gun',6.99,20),('02018','Bubble Wand',2.49,20),('02019','Toy Drum',9.99,20),('02020','Mini Basketball',5.99,20),('02021','Frisbee',3.99,20),('02022','Toy Helicopter',7.99,20),('02023','Play-Dough Set',6.49,20),('02024','Board Game',14.99,19),('02025','Remote Control Car',24.99,20);
/*!40000 ALTER TABLE `toys` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-11 18:57:59

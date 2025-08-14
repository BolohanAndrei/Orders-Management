-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: localhost    Database: ordersdb
-- ------------------------------------------------------
-- Server version	8.0.41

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
-- Table structure for table `log`
--

DROP TABLE IF EXISTS `log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `log` (
  `id` int NOT NULL AUTO_INCREMENT,
  `content` varchar(100) NOT NULL,
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `log`
--

LOCK TABLES `log` WRITE;
/*!40000 ALTER TABLE `log` DISABLE KEYS */;
INSERT INTO `log` VALUES (1,'Order ID: 0\nClient ID: 3\nProduct ID: 1\nQuantity: 10\nOrder Date: 2025-05-13T20:44:33.830835600','2025-05-13 20:44:33'),(2,'Order ID: 0\nClient ID: 3\nProduct ID: 1\nQuantity: 10\nOrder Date: 2025-05-13T20:47:57.025901700','2025-05-13 20:47:57'),(3,'Order ID: 0\nClient ID: 3\nProduct ID: 1\nQuantity: 10\nOrder Date: 2025-05-13T20:54:14.602965200','2025-05-13 20:54:14'),(4,'Order ID: 0\nClient ID: 3\nProduct ID: 1\nQuantity: 12\nOrder Date: 2025-05-13T21:24:08.007813300','2025-05-13 21:24:08'),(5,'Order ID: 0\nClient ID: 4\nProduct ID: 2\nQuantity: 200\nOrder Date: 2025-05-14T08:20:47.908614700','2025-05-14 08:20:48'),(6,'Order ID: 0\nClient ID: 3\nProduct ID: 1\nQuantity: 10\nOrder Date: 2025-05-14T09:01:05.177727300','2025-05-14 09:01:05'),(7,'Order ID: 0\nClient ID: 3\nProduct ID: 3\nQuantity: 10\nOrder Date: 2025-05-14T09:09:30.826765','2025-05-14 09:09:31'),(8,'Order ID: 0\nClient ID: 3\nProduct ID: 3\nQuantity: 2\nOrder Date: 2025-05-14T09:22:12.319612200','2025-05-14 09:22:12'),(9,'Order details being logged...','2025-05-14 09:30:15'),(10,'Client ID: 3\nProduct ID: 2\nQuantity: 1\nOrder Date: 2025-05-14T09:41:41.571025100','2025-05-14 09:41:42'),(11,'Client ID: 3\nProduct ID: 2\nQuantity: 1\nOrder Date: 2025-05-14T09:44:02.065740200','2025-05-14 09:44:02');
/*!40000 ALTER TABLE `log` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-05-21  8:28:58

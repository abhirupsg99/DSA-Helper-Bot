-- MySQL dump 10.13  Distrib 8.0.38, for Win64 (x86_64)
--
-- Host: localhost    Database: dsaforgebot2_1
-- ------------------------------------------------------
-- Server version	8.0.38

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
-- Table structure for table `questions`
--

DROP TABLE IF EXISTS `questions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `questions` (
  `id` int NOT NULL AUTO_INCREMENT,
  `title` varchar(255) NOT NULL,
  `link` varchar(500) NOT NULL,
  `difficulty` varchar(50) NOT NULL,
  `data_structure` varchar(100) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=37 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `questions`
--

LOCK TABLES `questions` WRITE;
/*!40000 ALTER TABLE `questions` DISABLE KEYS */;
INSERT INTO `questions` VALUES (1,'Two Sum','https://leetcode.com/problems/two-sum/','Easy','Array'),(2,'Merge Sorted Array','https://leetcode.com/problems/merge-sorted-array/','Easy','Array'),(3,'3Sum','https://leetcode.com/problems/3sum/','Medium','Array'),(4,'Container With Most Water','https://leetcode.com/problems/container-with-most-water/','Medium','Array'),(5,'First Missing Positive','https://leetcode.com/problems/first-missing-positive/','Hard','Array'),(6,'Median of Two Sorted Arrays','https://leetcode.com/problems/median-of-two-sorted-arrays/','Hard','Array'),(7,'Reverse Linked List','https://leetcode.com/problems/reverse-linked-list/','Easy','LinkedList'),(8,'Merge Two Sorted Lists','https://leetcode.com/problems/merge-two-sorted-lists/','Easy','LinkedList'),(9,'Add Two Numbers','https://leetcode.com/problems/add-two-numbers/','Medium','LinkedList'),(10,'Odd Even Linked List','https://leetcode.com/problems/odd-even-linked-list/','Medium','LinkedList'),(11,'Merge k Sorted Lists','https://leetcode.com/problems/merge-k-sorted-lists/','Hard','LinkedList'),(12,'Reverse Nodes in k-Group','https://leetcode.com/problems/reverse-nodes-in-k-group/','Hard','LinkedList'),(13,'Valid Parentheses','https://leetcode.com/problems/valid-parentheses/','Easy','Stack'),(14,'Min Stack','https://leetcode.com/problems/min-stack/','Easy','Stack'),(15,'Daily Temperatures','https://leetcode.com/problems/daily-temperatures/','Medium','Stack'),(16,'Next Greater Element II','https://leetcode.com/problems/next-greater-element-ii/','Medium','Stack'),(17,'Largest Rectangle in Histogram','https://leetcode.com/problems/largest-rectangle-in-histogram/','Hard','Stack'),(18,'Maximal Rectangle','https://leetcode.com/problems/maximal-rectangle/','Hard','Stack'),(19,'Implement Queue using Stacks','https://leetcode.com/problems/implement-queue-using-stacks/','Easy','Queue'),(20,'Moving Average from Data Stream','https://leetcode.com/problems/moving-average-from-data-stream/','Easy','Queue'),(21,'Design Circular Queue','https://leetcode.com/problems/design-circular-queue/','Medium','Queue'),(22,'Number of Recent Calls','https://leetcode.com/problems/number-of-recent-calls/','Medium','Queue'),(23,'Sliding Window Maximum','https://leetcode.com/problems/sliding-window-maximum/','Hard','Queue'),(24,'Shortest Subarray with Sum at Least K','https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/','Hard','Queue'),(25,'Symmetric Tree','https://leetcode.com/problems/symmetric-tree/','Easy','Tree'),(26,'Maximum Depth of Binary Tree','https://leetcode.com/problems/maximum-depth-of-binary-tree/','Easy','Tree'),(27,'Binary Tree Inorder Traversal','https://leetcode.com/problems/binary-tree-inorder-traversal/','Medium','Tree'),(28,'Construct Binary Tree from Preorder and Inorder Traversal','https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/','Medium','Tree'),(29,'Binary Tree Maximum Path Sum','https://leetcode.com/problems/binary-tree-maximum-path-sum/','Hard','Tree'),(30,'Serialize and Deserialize Binary Tree','https://leetcode.com/problems/serialize-and-deserialize-binary-tree/','Hard','Tree'),(31,'Find the Town Judge','https://leetcode.com/problems/find-the-town-judge/','Easy','Graph'),(32,'Route Between Nodes LCCI','https://leetcode.com/problems/route-between-nodes-lcci/','Easy','Graph'),(33,'Course Schedule','https://leetcode.com/problems/course-schedule/','Medium','Graph'),(34,'Number of Islands','https://leetcode.com/problems/number-of-islands/','Medium','Graph'),(35,'Word Ladder II','https://leetcode.com/problems/word-ladder-ii/','Hard','Graph'),(36,'Shortest Path in a Grid with Obstacles Elimination','https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination/','Hard','Graph');
/*!40000 ALTER TABLE `questions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_stats`
--

DROP TABLE IF EXISTS `user_stats`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_stats` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `data_structure` varchar(50) NOT NULL,
  `difficulty` varchar(10) NOT NULL,
  `solved_count` int NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`,`data_structure`,`difficulty`)
) ENGINE=InnoDB AUTO_INCREMENT=50 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_stats`
--

LOCK TABLES `user_stats` WRITE;
/*!40000 ALTER TABLE `user_stats` DISABLE KEYS */;
INSERT INTO `user_stats` VALUES (5,'user1','Stack','Easy',2),(6,'user1','Stack','Medium',4),(7,'user1','Stack','Hard',2),(8,'user1','Tree','Medium',2),(9,'user1','Tree','Hard',1),(18,'hello','Stack','Medium',2),(19,'hello','Tree','Hard',4),(20,'hello','Queue','Medium',2),(21,'hello','Tree','Medium',2),(22,'Abhirup','Array','Easy',2),(23,'Abhirup','Stack','Easy',2),(24,'Abhirup','Queue','Easy',2),(25,'Abhirup','Queue','Medium',2),(34,'username','Stack','Easy',2),(35,'username','Stack','Medium',2),(45,'deven','Array','Easy',2),(46,'deven','Graph','Easy',2),(47,'deven','Graph','Medium',2),(48,'deven','Graph','Hard',2),(49,'deven','Stack','Easy',2);
/*!40000 ALTER TABLE `user_stats` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'deven','bagul'),(2,'user1','pass'),(3,'Abhrupsg99','12345'),(4,'hello','world'),(5,'1pass','pass'),(6,'Abhirup','12345'),(8,'leet','code'),(9,'username','password');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'dsaforgebot2_1'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-05-10 11:37:57

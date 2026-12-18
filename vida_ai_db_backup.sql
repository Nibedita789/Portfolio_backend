-- MySQL dump 10.13  Distrib 8.0.46, for Linux (x86_64)
--
-- Host: localhost    Database: vida_ai_db
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `access_requests`
--

DROP TABLE IF EXISTS `access_requests`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `access_requests` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `expires_at` datetime(6) DEFAULT NULL,
  `reason` varchar(1000) DEFAULT NULL,
  `requested_at` datetime(6) DEFAULT NULL,
  `reviewed_at` datetime(6) DEFAULT NULL,
  `status` varchar(255) NOT NULL,
  `visitor_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKr22og3rgoj2rfxm5iuv25nnwq` (`visitor_id`),
  CONSTRAINT `FKr22og3rgoj2rfxm5iuv25nnwq` FOREIGN KEY (`visitor_id`) REFERENCES `visitors` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `access_requests`
--

LOCK TABLES `access_requests` WRITE;
/*!40000 ALTER TABLE `access_requests` DISABLE KEYS */;
INSERT INTO `access_requests` VALUES (1,NULL,'Testing portfolio access','2026-12-11 06:08:17.022788',NULL,'PENDING',2),(2,NULL,'Portfolio check','2026-12-11 17:55:27.551073',NULL,'PENDING',5);
/*!40000 ALTER TABLE `access_requests` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `admin_users`
--

DROP TABLE IF EXISTS `admin_users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `admin_users` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `enabled` bit(1) NOT NULL,
  `password_hash` varchar(255) NOT NULL,
  `role` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKcp8822350s9vtyww7xdbgeuvu` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin_users`
--

LOCK TABLES `admin_users` WRITE;
/*!40000 ALTER TABLE `admin_users` DISABLE KEYS */;
INSERT INTO `admin_users` VALUES (1,'2026-12-04 10:01:03.222266','nibeditamahanta538@gmail.com',_binary '','$2a$10$sfewYLRGy/pbIEUuxyc5mes1HCxI/Lmbi2Ze6oqblJi7YSFkB1tRi','ADMIN');
/*!40000 ALTER TABLE `admin_users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chat_messages`
--

DROP TABLE IF EXISTS `chat_messages`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `chat_messages` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `content` varchar(5000) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `role` varchar(30) NOT NULL,
  `session_id` bigint DEFAULT NULL,
  `visitor_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK3cpkdtwdxndrjhrx3gt9q5ux9` (`session_id`),
  KEY `FKs1qhd4wjrwaifsunbfyn5a2on` (`visitor_id`),
  CONSTRAINT `FK3cpkdtwdxndrjhrx3gt9q5ux9` FOREIGN KEY (`session_id`) REFERENCES `chat_sessions` (`id`),
  CONSTRAINT `FKs1qhd4wjrwaifsunbfyn5a2on` FOREIGN KEY (`visitor_id`) REFERENCES `visitors` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=74 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chat_messages`
--

LOCK TABLES `chat_messages` WRITE;
/*!40000 ALTER TABLE `chat_messages` DISABLE KEYS */;
INSERT INTO `chat_messages` VALUES (1,'Hello Vida','2026-12-04 11:50:56.279156','USER',2,NULL),(2,'Sorry, Vida is temporarily unavailable. Please try again later.','2026-12-04 11:51:04.937598','ASSISTANT',2,NULL),(3,'Tell me about Nibedita','2026-12-04 11:51:47.083356','USER',3,NULL),(4,'Sorry, Vida is temporarily unavailable. Please try again later.','2026-12-04 11:51:52.160241','ASSISTANT',3,NULL),(5,'Hello Vida','2026-12-04 18:16:49.769132','USER',4,NULL),(6,'Sorry, Vida is temporarily unavailable. Please try again later.','2026-12-04 18:16:58.751020','ASSISTANT',4,NULL),(7,'Hello Vida','2026-12-05 05:26:54.723203','USER',5,NULL),(8,'Sorry, Vida is temporarily unavailable. Please try again later.','2026-12-05 05:27:03.779380','ASSISTANT',5,NULL),(9,'Hello Vida','2026-12-05 07:03:27.482062','USER',6,NULL),(10,'Sorry, Vida is temporarily unavailable. Please try again later.','2026-12-05 07:03:34.588108','ASSISTANT',6,NULL),(11,'Hello Vida','2026-12-05 07:20:42.580912','USER',7,NULL),(12,'Sorry, Vida is temporarily unavailable. Please try again later.','2026-12-05 07:20:50.282635','ASSISTANT',7,NULL),(13,'Hello Vida','2026-12-05 07:45:33.918692','USER',8,NULL),(14,'Sorry, Vida is temporarily unavailable. Please try again later.','2026-12-05 07:45:41.186768','ASSISTANT',8,NULL),(15,'Hello Vida, introduce yourself.','2026-12-05 14:17:15.137878','USER',9,NULL),(16,'Hello! I\'m Vida, Nibedita Mahanta\'s AI buddy. I\'m here to help you explore her portfolio, learn more about her background, technical skills, and the projects she has worked on. How can I help you today?','2026-12-05 14:17:18.558945','ASSISTANT',9,NULL),(17,'What is your name and who created you?','2026-12-05 14:36:14.617072','USER',10,NULL),(18,'Hi there! My name is Vida, and I am Nibedita Mahanta\'s AI buddy. I\'m here to help you explore her portfolio and answer any questions you might have about her background, education, skills, and projects! How can I help you today?','2026-12-05 14:36:15.792495','ASSISTANT',10,NULL),(19,'Explain the difference between Java and SQL in simple words.','2026-12-05 14:41:22.377160','USER',11,NULL),(20,'Hello! I\'d be happy to explain that for you. \n\nThink of it this way:\n\n* **Java** is a programming language used to build the logic and functionality of an application. It tells the computer *how* to do things, like calculating numbers, running a game, or making buttons work.\n* **SQL** (Structured Query Language), on the other hand, is a language used specifically to talk to databases. It tells the system *what* data to store, retrieve, or update (like a digital filing cabinet for user accounts, products, or messages).\n\nSo, while Nibedita uses Java to build the brain and actions of an application, she uses SQL to manage and organize all the data behind the scenes! \n\nLet me know if you have any other questions about her tech skills or projects!','2026-12-05 14:41:24.091093','ASSISTANT',11,NULL),(21,'What is your name and who created you?','2026-12-08 12:56:54.174171','USER',13,NULL),(22,'Hello! My name is Vida, and I am Nibedita Mahanta\'s AI buddy. I\'m here to help you explore her portfolio and answer any questions you might have about her background, skills, and projects!','2026-12-08 12:56:56.353526','ASSISTANT',13,NULL),(23,'Hello Vida','2026-12-08 14:01:57.297001','USER',14,NULL),(24,'Sorry, Vida is temporarily unavailable. Please try again later.','2026-12-08 14:01:58.730993','ASSISTANT',14,NULL),(25,'Hello Vida','2026-12-08 14:07:48.157499','USER',15,NULL),(26,'Hello! I\'m Vida, Nibedita\'s AI buddy. Welcome to her portfolio! \n\nHow can I help you today? Would you like to know about her education, technical skills, or projects?','2026-12-08 14:07:49.326601','ASSISTANT',15,NULL),(27,'Hello Vida','2026-12-08 14:19:43.012547','USER',15,NULL),(28,'Hello! I\'m Vida, Nibedita Mahanta\'s AI buddy. Welcome to her portfolio! \n\nHow can I help you explore her work, education, or skills today?','2026-12-08 14:19:44.258412','ASSISTANT',15,NULL),(29,'Hello Vida!','2026-12-08 17:56:21.861627','USER',17,1),(30,'Hello! I\'m Vida, Nibedita Mahanta\'s AI buddy. Welcome to her portfolio! \n\nHow can I help you explore her background, skills, or projects today?','2026-12-08 17:56:32.108429','ASSISTANT',17,1),(31,'Hello Vida!','2026-12-08 17:57:31.967000','USER',17,1),(32,'Hello! I\'m Vida, Nibedita Mahanta\'s AI buddy. Welcome to her portfolio! \n\nHow can I help you today? Whether you\'d like to know about her education, technical skills, or projects, I\'m here to guide you.','2026-12-08 17:57:34.524208','ASSISTANT',17,1),(33,'Privacy test message','2026-12-08 18:22:39.053475','USER',17,1),(34,'Valid message after validation','2026-12-08 18:38:56.712622','USER',17,1),(35,'Final regression test','2026-12-08 18:49:04.061294','USER',17,1),(36,'Hello Vida!','2026-12-10 13:37:14.899172','USER',18,1),(37,'Hello! I\'m Vida, Nibedita Mahanta\'s AI buddy. Welcome to her portfolio! \n\nHow can I help you explore her background, skills, or projects today?','2026-12-10 13:37:17.159026','ASSISTANT',18,1),(38,'Hello','2026-12-11 15:53:09.478006','USER',26,NULL),(39,'Hello! I\'m Vida, Nibedita Mahanta\'s AI buddy. Welcome to her portfolio! \n\nHow can I help you explore her background, skills, or projects today?','2026-12-11 15:53:10.425713','ASSISTANT',26,NULL),(40,'Skill','2026-12-11 15:53:31.412732','USER',26,NULL),(41,'Nibedita has a solid foundation in both software development and networking. Her key technical skills include:\n\n* **Programming Languages:** Java, Python\n* **Databases & Querying:** SQL\n* **Other Skills:** Networking and analytical tools\n\nAre you interested in learning more about her projects where she applied these skills?','2026-12-11 15:53:32.487452','ASSISTANT',26,NULL),(42,'Ys','2026-12-11 15:54:13.537209','USER',26,NULL),(43,'Hello! How can I help you explore Nibedita Mahanta\'s portfolio today? Are you looking for details about her education, technical skills, or her projects?','2026-12-11 15:54:14.553297','ASSISTANT',26,NULL),(44,'Project','2026-12-11 15:54:24.978674','USER',26,NULL),(45,'Nibedita has worked on some really interesting projects! Here are two key ones from her portfolio:\n\n1. **AI-Powered Product Management Project** – This project leverages artificial intelligence to assist with product management tasks.\n2. **Automated Vulnerability Assessment Simulation** – A simulation-focused project centered around cybersecurity and identifying system vulnerabilities.\n\nWould you like to know more about her technical skills or educational background as well?','2026-12-11 15:54:26.010525','ASSISTANT',26,NULL),(46,'Technical skill','2026-12-11 15:54:45.826909','USER',26,NULL),(47,'Hello! I\'m Vida, Nibedita\'s AI buddy. \n\nNibedita has a strong technical foundation with skills in **Java**, **Python**, **SQL**, **networking**, and various **analytical tools**. \n\nWould you like to know more about her academic background or the projects she has built using these skills?','2026-12-11 15:54:46.963686','ASSISTANT',26,NULL),(48,'Education','2026-12-11 15:54:55.621167','USER',26,NULL),(49,'Hello! I\'d be happy to share Nib','2026-12-11 15:55:07.900513','ASSISTANT',26,NULL),(50,'Hello','2026-12-11 15:56:25.416541','USER',27,NULL),(51,'Hello! I\'m Vida, Nibedita Mahanta\'s AI buddy. Welcome to her portfolio! \n\nHow can I help you explore her background, skills, or projects today?','2026-12-11 15:56:26.516112','ASSISTANT',27,NULL),(52,'background','2026-12-11 15:56:42.918972','USER',27,NULL),(53,'Nibedita has a strong educational background in computer applications! \n\nHere are the key details of her academic journey:\n- **Master of Computer Applications (MCA)** from Sikkim Manipal University.\n- **Bachelor of Computer Applications (BCA)** from Utkal University, which she completed in 2022.\n\nIs there a specific part of her background or skills you would like to know more about?','2026-12-11 15:56:43.897304','ASSISTANT',27,NULL),(54,'skills','2026-12-11 15:57:35.865930','USER',27,NULL),(55,'Nibedita has a solid technical skill set! Her core skills include:\n\n* **Programming Languages:** Java, Python\n* **Databases & Querying:** SQL\n* **Core Concepts:** Networking\n* **Tools:** Analytical tools\n\nAre you interested in how she has applied these skills in her projects, or would you like to know more about her educational background?','2026-12-11 15:57:37.301828','ASSISTANT',27,NULL),(56,'Project','2026-12-11 15:58:02.508368','USER',27,NULL),(57,'Nibedita has worked on some really interesting projects! Here are two','2026-12-11 15:58:07.951424','ASSISTANT',27,NULL),(58,'projects name','2026-12-11 15:58:37.749737','USER',27,NULL),(59,'Hi! I\'d','2026-12-11 15:58:39.861085','ASSISTANT',27,NULL),(60,'projects','2026-12-11 15:59:02.657753','USER',27,NULL),(61,'Nibedita has worked on some really interesting projects! Here are the main ones from her portfolio:\n\n1. **AI-Powered Product Management Project** – This project leverages artificial intelligence to assist with product management tasks.\n2. **Automated Vulnerability Assessment Simulation** – A security-focused project that simulates automated vulnerability assessments.\n\nWould you like to know more about her technical skills or educational background as well?','2026-12-11 15:59:06.143272','ASSISTANT',27,NULL),(62,'More','2026-12-11 15:59:26.387239','USER',27,NULL),(63,'Hi there! I\'m Vida, Nibedita\'s AI buddy. \n\nSince you asked for \"More,\" what would you like to dive into next? We can talk more about:\n\n* Her educational background (like her BCA from Utkal University or MCA from Sikkim Manipal University)\n* Her technical skills (Java, Python, SQL, networking, and analytical tools)\n* Her projects (like the AI-powered product management project or the automated vulnerability assessment simulation)\n\nJust let me know what catches your interest!','2026-12-11 15:59:27.456239','ASSISTANT',27,NULL),(64,'Hello','2026-12-11 17:53:35.266108','USER',28,NULL),(65,'Hello! I\'m Vida, Nibedita Mahanta\'s AI buddy. How can I help you explore her portfolio today?','2026-12-11 17:53:36.390881','ASSISTANT',28,NULL),(66,'Hello','2026-12-11 17:59:26.177002','USER',29,NULL),(67,'Hello! I\'m Vida, Nibedita Mahanta\'s AI buddy. Welcome to her portfolio! \n\nHow can I help you explore her background, skills, or projects today?','2026-12-11 17:59:27.049712','ASSISTANT',29,NULL),(68,'Hii','2026-12-12 07:59:28.159048','USER',30,5),(69,'Hello! I\'m Vida, Nibedita Mahanta\'s AI buddy. Welcome to her portfolio! \n\nHow can I help you explore her work, education, or skills today?','2026-12-12 07:59:29.372248','ASSISTANT',30,5),(70,'Hello','2026-12-12 08:45:11.417144','USER',31,NULL),(71,'Hello! I\'m Vida, Nibedita Mahanta\'s AI buddy. Welcome to her portfolio! \n\nHow can I help you explore her background, skills, or projects today?','2026-12-12 08:45:12.378471','ASSISTANT',31,NULL),(72,'Hello','2026-12-12 10:03:08.301026','USER',32,NULL),(73,'Hello! I\'m Vida, Nibedita Mahanta\'s AI buddy. Welcome to her portfolio! \n\nHow can I help you explore her background, skills, or projects today?','2026-12-12 10:03:09.183703','ASSISTANT',32,NULL);
/*!40000 ALTER TABLE `chat_messages` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chat_sessions`
--

DROP TABLE IF EXISTS `chat_sessions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `chat_sessions` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `last_active_at` datetime(6) DEFAULT NULL,
  `session_id` varchar(255) NOT NULL,
  `visitor_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKnbds8mvm10f5rs8rj2nlx98y9` (`session_id`),
  KEY `FK91wfbwdsmf4garn3o2e9xqvvm` (`visitor_id`),
  CONSTRAINT `FK91wfbwdsmf4garn3o2e9xqvvm` FOREIGN KEY (`visitor_id`) REFERENCES `visitors` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=33 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chat_sessions`
--

LOCK TABLES `chat_sessions` WRITE;
/*!40000 ALTER TABLE `chat_sessions` DISABLE KEYS */;
INSERT INTO `chat_sessions` VALUES (1,'2026-12-04 11:31:14.091365','2026-12-04 11:31:14.091395','184f2396-45b2-4db6-8d13-c96191d36c7a',NULL),(2,'2026-12-04 11:50:56.141421','2026-12-04 11:51:04.889607','3d98ab5c-9687-403b-9f14-b96fb658cceb',NULL),(3,'2026-12-04 11:51:47.062082','2026-12-04 11:51:52.149891','80c87561-85ee-4030-9278-80971d575e0f',NULL),(4,'2026-12-04 18:16:49.668266','2026-12-04 18:16:58.741980','5860b1a2-d4ae-4e00-befa-d02953fdd3ca',NULL),(5,'2026-12-05 05:26:54.645789','2026-12-05 05:27:03.763251','17fcdb75-9331-4d29-854a-1ef0c94ded6f',NULL),(6,'2026-12-05 07:03:27.392260','2026-12-05 07:03:34.577839','b24dfa1f-d2f3-410d-98dc-87f966cb7b4f',NULL),(7,'2026-12-05 07:20:42.502305','2026-12-05 07:20:50.262407','7eb9e4b5-560f-4087-a5ea-e612e6605b61',NULL),(8,'2026-12-05 07:45:33.832041','2026-12-05 07:45:41.160119','a38ac6c6-f6b5-4063-880b-74a97ffb1637',NULL),(9,'2026-12-05 14:17:15.066343','2026-12-05 14:17:18.544730','0809f8b0-3ea0-48c9-8b74-181412530b30',NULL),(10,'2026-12-05 14:36:14.547086','2026-12-05 14:36:15.783185','16b39604-85e3-49d8-9542-e17f1083a370',NULL),(11,'2026-12-05 14:41:22.358655','2026-12-05 14:41:24.077345','e32e42ce-b987-4f42-83ae-693dc699a065',NULL),(12,'2026-12-08 07:31:17.204953','2026-12-08 07:31:17.204999','801101e0-37f2-45f9-a8a1-9aa6451d52ae',NULL),(13,'2026-12-08 12:56:54.105749','2026-12-08 12:56:56.324402','73a8409f-944e-4efb-9b3c-f4e0977ccb97',NULL),(14,'2026-12-08 14:01:57.240963','2026-12-08 14:01:58.722130','46892029-c645-4ec8-b121-e7013a2b4ab5',NULL),(15,'2026-12-08 14:07:48.066161','2026-12-08 14:19:44.247140','88d5e673-198c-46ec-9a2f-22c043595f1c',NULL),(16,'2026-12-08 17:19:56.697619','2026-12-08 17:19:56.697635','1eebf32e-5185-4ba1-9703-886ded974ea0',1),(17,'2026-12-08 17:53:51.507159','2026-12-08 18:49:03.976293','5e07c059-1247-433b-b77d-e3abbc2ed8da',1),(18,'2026-12-10 13:32:15.207032','2026-12-10 13:37:17.137829','d6c3e862-0908-43d4-94dc-ee79930cd074',1),(19,'2026-12-10 13:34:42.455783','2026-12-10 13:34:42.455794','40601390-1a22-4c6e-b989-836e35602f16',1),(20,'2026-12-11 07:42:08.892986','2026-12-11 07:42:08.893010','b0693d0d-116f-4dfa-b74e-0244004abd5c',NULL),(21,'2026-12-11 07:43:09.102670','2026-12-11 07:43:09.102696','6d3af6b0-d14c-47fa-97e1-232b43ca0389',NULL),(22,'2026-12-11 07:44:00.842465','2026-12-11 07:44:00.842483','7c0ca652-151c-4682-85e4-e8923fa28fee',NULL),(23,'2026-12-11 13:11:25.078129','2026-12-11 13:11:25.078170','ae0ebbd0-ced4-40f0-8ed7-e5035ce75ae4',NULL),(24,'2026-12-11 13:13:17.360992','2026-12-11 13:13:17.361008','a5406603-0c70-4607-ba7f-c0c3a6fc76b0',NULL),(25,'2026-12-11 14:47:47.758959','2026-12-11 14:47:47.758979','344ccf1c-d013-4327-ac77-6ac120a62255',NULL),(26,'2026-12-11 15:53:08.841090','2026-12-11 15:55:07.889171','4d5849dc-9b7b-4c59-b415-8800317460c7',NULL),(27,'2026-12-11 15:56:25.262069','2026-12-11 15:59:27.445331','e0e15730-88ea-4138-a68d-b4660da6424a',NULL),(28,'2026-12-11 17:53:34.558847','2026-12-11 17:53:36.375223','5e776343-7e07-431b-a4c4-08c154f5342e',NULL),(29,'2026-12-11 17:59:25.857079','2026-12-11 17:59:27.039920','ec88ecae-ad5b-4a5d-a650-3e1d44084daf',NULL),(30,'2026-12-12 07:59:27.600384','2026-12-12 07:59:29.357821','c1133e9d-b40b-4222-9ce1-02e5dc7a314e',5),(31,'2026-12-12 08:45:11.011107','2026-12-12 08:45:12.352407','40fda02b-85a7-467b-871c-31026de84d3c',NULL),(32,'2026-12-12 10:03:07.888178','2026-12-12 10:03:09.169499','a13c54d6-d929-4f3c-952e-9f857f37bdb9',NULL);
/*!40000 ALTER TABLE `chat_sessions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `contact_requests`
--

DROP TABLE IF EXISTS `contact_requests`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `contact_requests` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `message` varchar(2000) NOT NULL,
  `name` varchar(255) NOT NULL,
  `status` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `contact_requests`
--

LOCK TABLES `contact_requests` WRITE;
/*!40000 ALTER TABLE `contact_requests` DISABLE KEYS */;
/*!40000 ALTER TABLE `contact_requests` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `notifications`
--

DROP TABLE IF EXISTS `notifications`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notifications` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `is_read` bit(1) NOT NULL,
  `message` varchar(2000) DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notifications`
--

LOCK TABLES `notifications` WRITE;
/*!40000 ALTER TABLE `notifications` DISABLE KEYS */;
INSERT INTO `notifications` VALUES (1,'2026-12-08 17:18:34.837282',_binary '\0','Name: Test Visitor\nEmail: testvisitor@example.com','New Portfolio Visitor','NEW_VISITOR'),(2,'2026-12-11 06:06:41.845393',_binary '\0','Name: API Test Visitor\nEmail: api-test-20261211@example.com','New Portfolio Visitor','NEW_VISITOR'),(3,'2026-12-11 06:08:17.026931',_binary '\0','Visitor: API Test Visitor\nEmail: api-test-20261211@example.com\nReason: Testing portfolio access','New Private Access Request','ACCESS_REQUEST'),(4,'2026-12-11 06:43:17.512342',_binary '\0','Name: Public API Test\nEmail: public-test-20261211@example.com','New Portfolio Visitor','NEW_VISITOR'),(5,'2026-12-11 06:45:19.641082',_binary '\0','Name: Public API Test 2\nEmail: public-test-2@example.com','New Portfolio Visitor','NEW_VISITOR'),(6,'2026-12-11 17:55:27.214159',_binary '\0','Name: Nibedita Mahanta\nEmail: nibeditamahanta538@gmail.com','New Portfolio Visitor','NEW_VISITOR'),(7,'2026-12-11 17:55:27.559535',_binary '\0','Visitor: Nibedita Mahanta\nEmail: nibeditamahanta538@gmail.com\nReason: Portfolio check','New Private Access Request','ACCESS_REQUEST');
/*!40000 ALTER TABLE `notifications` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `visitor_analytics`
--

DROP TABLE IF EXISTS `visitor_analytics`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `visitor_analytics` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `event_type` varchar(255) NOT NULL,
  `page_path` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `visitor_analytics`
--

LOCK TABLES `visitor_analytics` WRITE;
/*!40000 ALTER TABLE `visitor_analytics` DISABLE KEYS */;
/*!40000 ALTER TABLE `visitor_analytics` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `visitors`
--

DROP TABLE IF EXISTS `visitors`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `visitors` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `linkedin_url` varchar(255) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `visitors`
--

LOCK TABLES `visitors` WRITE;
/*!40000 ALTER TABLE `visitors` DISABLE KEYS */;
INSERT INTO `visitors` VALUES (1,'2026-12-08 17:18:34.784167','testvisitor@example.com','','Test Visitor'),(2,'2026-12-11 06:06:41.809792','api-test-20261211@example.com','','API Test Visitor'),(3,'2026-12-11 06:43:17.351606','public-test-20261211@example.com','','Public API Test'),(4,'2026-12-11 06:45:19.629021','public-test-2@example.com','','Public API Test 2'),(5,'2026-12-11 17:55:27.205361','nibeditamahanta538@gmail.com','Https://www.linkedin.com/in/nibedita-mahanta','Nibedita Mahanta');
/*!40000 ALTER TABLE `visitors` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-13  7:32:01

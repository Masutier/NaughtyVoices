/*M!999999\- enable the sandbox mode */ 
-- MariaDB dump 10.19-11.8.6-MariaDB, for debian-linux-gnu (x86_64)
--
-- Host: localhost    Database: naughty
-- ------------------------------------------------------
-- Server version	11.8.6-MariaDB-5ubuntu0.1 from Ubuntu

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*M!100616 SET @OLD_NOTE_VERBOSITY=@@NOTE_VERBOSITY, NOTE_VERBOSITY=0 */;

--
-- Table structure for table `aichat`
--

DROP TABLE IF EXISTS `aichat`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `aichat` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL,
  `aiusername` varchar(100) NOT NULL,
  `ainame` varchar(100) NOT NULL,
  `aivoice` varchar(100) NOT NULL,
  `created_at` datetime DEFAULT current_timestamp() ON UPDATE current_timestamp(),
  PRIMARY KEY (`id`),
  KEY `fk_aichat_user` (`user_id`),
  CONSTRAINT `fk_aichat_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `aichat`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `aichat` WRITE;
/*!40000 ALTER TABLE `aichat` DISABLE KEYS */;
INSERT INTO `aichat` VALUES
(2,2,'Rob','Kiki','female','2026-11-12 23:31:06'),
(3,11,'Adi','Josef','male','2026-11-12 23:31:20'),
(4,8,'Peter','Gigi','female','2026-11-12 23:31:06'),
(5,14,'Soffy','Beto','male','2026-11-12 23:31:20'),
(6,4,'Lilith','Astaroth','male','2026-11-12 23:31:20'),
(10,16,'Dead','Jane','female','2026-11-12 23:31:06'),
(11,22,'Gigi','John','male','2026-11-12 23:31:20'),
(16,1,'Gabo','Sofia','female','2026-11-12 23:39:47'),
(17,1,'Yolanda','Oscar','male','2026-11-12 23:40:05'),
(18,1,'Stefan','Alejandra','female','2026-11-12 23:54:18'),
(19,1,'alah','it','male','2026-11-15 14:01:55');
/*!40000 ALTER TABLE `aichat` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `preguntas`
--

DROP TABLE IF EXISTS `preguntas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `preguntas` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `enunciado` varchar(255) NOT NULL,
  `opcion_a` varchar(100) NOT NULL,
  `opcion_b` varchar(100) NOT NULL,
  `opcion_c` varchar(100) NOT NULL,
  `opcion_d` varchar(100) NOT NULL,
  `respuesta_correcta` int(11) NOT NULL,
  `nivel` varchar(10) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `preguntas`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `preguntas` WRITE;
/*!40000 ALTER TABLE `preguntas` DISABLE KEYS */;
INSERT INTO `preguntas` VALUES
(1,'She ______ to school every morning.','walk','walks','walking','walked',1,'A1'),
(2,'Where ______ you live?','do','does','are','is',0,'A1'),
(3,'They ______ playing tennis right now.','is','are','am','be',1,'A1'),
(4,'I ______ born in Bogotá in 2004.','is','are','was','were',2,'A2'),
(5,'How ______ milk do we have in the fridge?','many','much','any','some',1,'A2'),
(6,'She speaks English ______ than her brother.','good','well','better','best',2,'A2'),
(7,'If I ______ enough money, I would buy a new laptop.','have','had','will have','have had',1,'B1'),
(8,'Have you ______ been to the United States?','ever','never','always','just',0,'B1'),
(9,'By the time we arrived, the movie ______ already started.','has','had','was','would',1,'B2'),
(10,'If she had studied harder, she ______ the exam.','will pass','would pass','would have passed','passed',2,'B2');
/*!40000 ALTER TABLE `preguntas` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `resultados`
--

DROP TABLE IF EXISTS `resultados`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `resultados` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `usuario` varchar(100) NOT NULL,
  `puntaje` int(11) NOT NULL,
  `nivel` varchar(50) NOT NULL,
  `status` varchar(50) NOT NULL,
  `fecha` datetime NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `resultados`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `resultados` WRITE;
/*!40000 ALTER TABLE `resultados` DISABLE KEYS */;
/*!40000 ALTER TABLE `resultados` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `user_profile_history`
--

DROP TABLE IF EXISTS `user_profile_history`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_profile_history` (
  `id` smallint(6) NOT NULL AUTO_INCREMENT,
  `user_id` smallint(6) DEFAULT NULL,
  `name` varchar(250) NOT NULL,
  `lastname` varchar(250) NOT NULL,
  `phone` varchar(250) NOT NULL,
  `address` varchar(250) NOT NULL,
  `lenguage` varchar(250) NOT NULL,
  `level` varchar(250) NOT NULL,
  `photo` varchar(250) DEFAULT NULL,
  `progress` int(11) DEFAULT NULL,
  `streak` int(11) DEFAULT NULL,
  `edited_at` timestamp NULL DEFAULT current_timestamp(),
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_profile_history`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `user_profile_history` WRITE;
/*!40000 ALTER TABLE `user_profile_history` DISABLE KEYS */;
INSERT INTO `user_profile_history` VALUES
(1,19,'Steven','Maxwell','3333333333','6874 Jog Rd.','English','advance',NULL,0,0,'2026-09-19 19:13:11'),
(2,20,'Pedro','Sanchez','3101112233','5522 Congress Av.','English','advance',NULL,0,0,'2026-09-19 19:54:56'),
(3,21,'pedro','sanchez','3000122121','calle por donde siempre','english','basic',NULL,0,0,'2026-09-20 18:22:21'),
(4,22,'Georgia','Lass','3971205762','1235 heaven Dr','English','B1',NULL,0,0,'2026-09-22 19:58:42'),
(5,23,'Baltasar','Ketola','3643473037','23654 Jog Rd','English','B2',NULL,0,0,'2026-09-23 19:45:00'),
(6,24,'Carlos','Saenz','3000000000','Avenida de las Palmas No. 24-52','English','B1',NULL,0,0,'2026-09-27 13:17:02'),
(7,25,'Alejandro','Munevar','3005556644','Calle 65 No. 12-23','English','B2',NULL,0,0,'2026-09-27 18:34:34'),
(8,26,'Abelardo','Ricoche','3001112233','Calle 72 No. 15 -25','English','B1',NULL,0,0,'2026-09-27 19:17:41');
/*!40000 ALTER TABLE `user_profile_history` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `lastname` varchar(100) NOT NULL,
  `tipoDoc` varchar(20) NOT NULL,
  `document` varchar(30) NOT NULL,
  `phone` varchar(30) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `email` varchar(150) NOT NULL,
  `language` varchar(30) DEFAULT NULL,
  `level` varchar(30) DEFAULT NULL,
  `profile` varchar(50) DEFAULT NULL,
  `status` varchar(30) DEFAULT 'PENDING',
  `active` tinyint(1) DEFAULT 1,
  `password` varchar(255) NOT NULL,
  `created_at` datetime DEFAULT current_timestamp(),
  `updated_at` datetime DEFAULT current_timestamp() ON UPDATE current_timestamp(),
  PRIMARY KEY (`id`),
  UNIQUE KEY `document` (`document`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES
(1,'Gabriel','Masutier','C.C.','79396720','3194036153','5522 Congress Av.','masutier@gmail.com','English','advance','Admin','A',1,'$2y$12$jxNXLN6Rr3xj2q/DRWeZUululd50FD.NtrGX478nbif8j6ZFjYUhC','2026-09-06 18:18:05','2026-11-15 12:42:17'),
(2,'Roberto','Guerrero','C.C.','85333555','3102225566','Avenida de los de aca','gauerr@test.com','English','advance','Student','A',1,'$2y$12$rTytwIVECF9gnwEndhciVezeS7jwo1Fh3zCX3iU9yC7qp9ttxn4dm','2026-09-06 19:18:58','2026-11-15 12:42:17'),
(3,'Viviana','Monroy','C.C.','1111222311','3503337799','6874 Jog Rd.','vivi@test.com','English','advance','Teacher','A',1,'$2y$12$ITlEQfZOm.7yWli9bAOtY.GW6osEqKrA6BuUvIYrqiJItS.XbdpKO','2026-09-06 19:30:31','2026-11-15 12:42:17'),
(4,'Liliana','Rivera','C.C.','57333665','3152223335','9856 Foresthill Rd','lilit@test.com','English','advance','Teacher','A',1,'$2y$12$urHnO2FEnIv7g/SkpGY2eOwQkZmEctzFhvjpkpVMnIWFpzQ5HCbF.','2026-09-06 19:33:25','2026-11-15 12:42:17'),
(8,'pedro','Galindo','C.C.','1122446545','2353235235','Avenida de las Palmas 24-68','gal@test.com','English','advance','Student','A',0,'$2y$12$zytLAwvdbdlYCnZoWGc9uuTNOnNQ7R6/SCBwaZEMy3D4eBGTHFTbi','2026-09-06 20:59:26','2026-11-15 13:47:48'),
(9,'Rhonda','Ferranti','C.C.','1000111552','3502229955','4598 Lake Worth Av','rhonda@test.com','English','advance','Student','A',1,'$2y$12$g4J85K4riXc6AuKocCroE.P5Gy7o5qEsXFSLFn7A5EP8R2num.M36','2026-09-06 21:26:36','2026-11-15 12:42:17'),
(10,'Alejandro','Carrion','C.C.','1111222333','3102225566','Carrera 50 # 63 - 50','carrion@test.com','English','advance','Student','A',1,'$2y$12$5.UKWibdSU3hyjrA.HeVwuafnJDOiB8dpVcV2.SadGp90VTld.5Vi','2026-09-15 20:55:29','2026-11-15 12:42:17'),
(11,'Adriana','Nogueira','C.C.','1000333222','3002225588','4598 Lake Worth Av','adri@test.com','English','advance','Teacher','A',1,'$2y$12$.dcSpmM/46sG7ymMnS.8s.JkWiGShjdVlPEYl.PLZnU0hdvmnYYY6','2026-09-16 01:38:03','2026-11-15 12:42:17'),
(12,'Orlando','Acero','C.C.','1100555666','3002224587','Calle 57 No.12-50','orlan@test.com','English','advance','Student','A',1,'$2y$12$O1N0iNOzUif9ZtAGkrVoauV.8bcq2skbblwz7kiQuZNvaxth79s.u','2026-09-16 01:58:15','2026-11-15 12:42:17'),
(13,'Elizabeth','Regina','C.C.','1000555777','3007775533','5522 Congress Av.','queen@test.com','English','advance','Teacher','A',1,'$2y$12$3nMDpWVywK.VjN8WxytQd.R.90kSCTdObmlN1IkVN9w9SZ1l0tGQe','2026-09-16 03:01:06','2026-11-15 12:42:17'),
(14,'Sofia','Guerrero','C.C.','57333666','3102225566','Avenida de las Americas No. 42-56','sofi@test.com','English','advance','Student','A',1,'$2y$12$tLHe5GbeWeXMzEUg4lXByOmcAJVdeuukOl3ZwHoijBxcsku64wVyK','2026-09-16 04:19:48','2026-11-15 12:42:17'),
(15,'Alberto','Becerra','C.C.','75412632','3105556644','Calle 135 No 45-65','albert@test.com','English','advance','Teacher','A',1,'$2y$12$/j3NURIQbN7gYkpLTDn1HOCOYsljVFJ1vvcarHz0uOHZHA59DNJwm','2026-09-16 04:21:59','2026-11-15 12:42:17'),
(16,'John','Doe','C.C.','1000000000','3000000011','4587 Ocean Dr.','doe@test.com','English','advance','Teacher','A',1,'$2y$12$tSg0sfQt84F9uXOKmf4jk.31WC1KznANT1bvdKo0p9DECVMz67Q5O','2026-09-19 13:30:17','2026-11-15 12:42:17'),
(17,'Albert','Einstein','C.C.','21555666','3194445656','77 Massachusetts Ave, Cambridge','al@test.com','English','advance','Teacher','A',1,'$2y$12$7ejhF4NqgYxgIZJMnJAleuBp39xBHAPwzhT0lyoVWvBJs.J5M5sIm','2026-09-19 13:45:07','2026-11-15 12:42:17'),
(19,'Steven','Maxwell','C.C.','1000111222','3333333333','6874 Jog Rd.','max@test.com','English','advance','Student','A',1,'$2y$12$ZdhLUNN.sBDYC5UM3oqv9.mN17FdC9zPYXnmXaLgPUaXe9Rij0jMO','2026-09-19 14:13:11','2026-11-15 12:42:17'),
(20,'Pedro','Sanchez','C.C.','12223666555','3101112233','5522 Congress Av.','Peter@test.com','English','advance','Student','A',1,'$2y$12$B1PHGPGjeZMjzKYIsAgwxOkBwQs4LhNKogL81aDVw4I6DMEMkKL.2','2026-09-19 14:54:56','2026-11-15 12:42:17'),
(21,'pedro','Sanchez','C.C.','101010101','3000122222','calle por donde siempre','pedro123@gmail.com','english','basic','Student','A',0,'$2y$12$iPfbh3u1CbNwy6c1MM3MWOCYp35i71eBOX6zGHcmBv2S8J00WSKGm','2026-09-20 13:22:21','2026-11-15 13:32:51'),
(22,'Georgia','Lass','C.C.','1063966190','3971205762','1235 heaven Dr','grimreaper@test.com','English','B1','Student','A',1,'$2y$12$FVbYBu7pXIQfzTWOkS5t6uVjvpgoIglTYHPfJJq0IkIkUFZERQSPW','2026-09-22 14:58:42','2026-11-15 12:42:17'),
(23,'Baltasar','Ketola','C.C.','78115107','3643473037','23654 Jog Rd','belial@test.com','English','B2','Student','A',1,'$2y$12$P/cW8Fwd/RnyLKPENMFKJeN6646v/cGFvZQyOZ4CQKJkPcfooRZCC','2026-09-23 14:45:00','2026-11-15 12:42:17'),
(24,'Carlos','Saenz','C.C.','10002223','3000000000','Avenida de las Palmas No. 24-52','Saenz@test.com','English','B1','Student','A',1,'$2y$12$NLP0QUjGVRR3j/6W4FrRr.XCx3X3JffiMDCc0yn42TRd/sAMnLXEi','2026-09-27 08:17:02','2026-11-15 12:42:17'),
(25,'Alejandro','Munevar','C.C.','1000222663','3005556644','Calle 65 No. 12-23','munevar@test.com','English','B2','Student','A',1,'$2y$12$EqWXU9HFSefg2I1KO/03pem2ihHY8ahYX9KIIrJvlVso3TNBuo0Cu','2026-09-27 13:34:34','2026-11-15 12:42:17'),
(26,'Abelardo','Ricoche','C.C.','100022253','3001112233','Calle 72 No. 15 -25','rico@test.com','English','B1','Student','A',1,'$2y$12$NhR8yox1vIbnhWAu3wU7keQjYj48mToAkAAPAertMhq6DuFAMRiTu','2026-09-27 14:17:41','2026-11-15 12:42:17'),
(28,'Claudia','Santamaria','C.C.','552123456','3001234567','Carrera 37 No 57 - 34','clau@test.com','English','C1','Student','A',1,'$2a$10$QWnMN93CAEvnSFaEoO2b5O.aVpE4GYzc3TOKWCCjMqpUdukpe2J9y','2026-11-10 19:17:29','2026-11-10 19:17:29'),
(29,'Fernando','Villegas','C.C.','89123456','3001234569','calle 57 8-62','fernando@test.com','English','C2','Teacher','A',1,'$2a$10$8/gxGSbl5QTY0RhEa9kzHeYvrjY5VBBN3UNksgZXtFVMYqCad1a5u','2026-11-15 16:40:39','2026-11-15 16:40:39');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Dumping routines for database 'naughty'
--
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'IGNORE_SPACE,STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
/*!50003 DROP PROCEDURE IF EXISTS `deactivate_user` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_uca1400_ai_ci */ ;
DELIMITER ;;
CREATE DEFINER=`gabriel`@`localhost` PROCEDURE `deactivate_user`(
    IN p_document VARCHAR(50)
)
BEGIN
    UPDATE users
    SET active = 0
    WHERE document = p_document;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'IGNORE_SPACE,STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
/*!50003 DROP PROCEDURE IF EXISTS `get_all_users` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_uca1400_ai_ci */ ;
DELIMITER ;;
CREATE DEFINER=`gabriel`@`localhost` PROCEDURE `get_all_users`()
BEGIN
    SELECT name, lastname, tipoDoc, document, phone, address, email, language, level, profile, status, active
    FROM users
    WHERE active = 1;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'IGNORE_SPACE,STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
/*!50003 DROP PROCEDURE IF EXISTS `get_user_by_document` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_uca1400_ai_ci */ ;
DELIMITER ;;
CREATE DEFINER=`gabriel`@`localhost` PROCEDURE `get_user_by_document`(
    IN p_document VARCHAR(50)
)
BEGIN
    SELECT 
        name,
        lastname,
        tipoDoc,
        document,
        phone,
        address,
        email,
        language,
        level,
        profile,
        status,
        active
    FROM users
    WHERE document = p_document;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'IGNORE_SPACE,STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
/*!50003 DROP PROCEDURE IF EXISTS `login` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_uca1400_ai_ci */ ;
DELIMITER ;;
CREATE DEFINER=`gabriel`@`localhost` PROCEDURE `login`(
    IN p_email VARCHAR(255)
)
BEGIN
    SELECT
        id,
        email,
        password,
        profile,
        status,
        active
    FROM users
    WHERE email = p_email
    LIMIT 1;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'IGNORE_SPACE,STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
/*!50003 DROP PROCEDURE IF EXISTS `register_aichat` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_uca1400_ai_ci */ ;
DELIMITER ;;
CREATE DEFINER=`gabriel`@`localhost` PROCEDURE `register_aichat`(
    IN p_user_id VARCHAR(10),
    IN p_aiusername VARCHAR(100),
    IN p_ainame VARCHAR(100),
    IN p_aivoice VARCHAR(100)
)
BEGIN
    INSERT INTO aichat (
        user_id,
        aiusername,
        ainame,
        aivoice
    )
    VALUES (
        p_user_id,
        p_aiusername,
        p_ainame,
        p_aivoice
    );
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'IGNORE_SPACE,STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
/*!50003 DROP PROCEDURE IF EXISTS `register_user` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_uca1400_ai_ci */ ;
DELIMITER ;;
CREATE DEFINER=`gabriel`@`localhost` PROCEDURE `register_user`(
    IN p_name VARCHAR(100),
    IN p_lastname VARCHAR(100),
    IN p_tipoDoc VARCHAR(20),
    IN p_document VARCHAR(30),
    IN p_phone VARCHAR(30),
    IN p_address VARCHAR(255),
    IN p_email VARCHAR(150),
    IN p_language VARCHAR(30),
    IN p_level VARCHAR(30),
    IN p_profile VARCHAR(50),
    IN p_status VARCHAR(30),
    IN p_active BOOLEAN,
    IN p_password VARCHAR(255),
    OUT p_user_id INT
)
BEGIN
    INSERT INTO users (
        name,
        lastname,
        tipoDoc,
        document,
        phone,
        address,
        email,
        language,
        level,
        profile,
        status,
        active,
        password
    )
    VALUES (
        p_name,
        p_lastname,
        p_tipoDoc,
        p_document,
        p_phone,
        p_address,
        p_email,
        p_language,
        p_level,
        p_profile,
        p_status,
        p_active,
        p_password
    );
    SET p_user_id = LAST_INSERT_ID();
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'IGNORE_SPACE,STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_guardar_resultado` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_uca1400_ai_ci */ ;
DELIMITER ;;
CREATE DEFINER=`gabriel`@`localhost` PROCEDURE `sp_guardar_resultado`(
    IN p_usuario VARCHAR(100),
    IN p_puntaje INT,
    IN p_nivel VARCHAR(50),
    IN p_status VARCHAR(50),
    IN p_fecha DATETIME
)
BEGIN
    INSERT INTO resultados (usuario, puntaje, nivel, status, fecha) 
    VALUES (p_usuario, p_puntaje, p_nivel, p_status, p_fecha);
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'IGNORE_SPACE,STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_obtener_preguntas` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_uca1400_ai_ci */ ;
DELIMITER ;;
CREATE DEFINER=`gabriel`@`localhost` PROCEDURE `sp_obtener_preguntas`()
BEGIN
    SELECT id, enunciado, opcion_a, opcion_b, opcion_c, opcion_d, respuesta_correcta, nivel 
    FROM preguntas;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'IGNORE_SPACE,STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
/*!50003 DROP PROCEDURE IF EXISTS `update_user` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_uca1400_ai_ci */ ;
DELIMITER ;;
CREATE DEFINER=`gabriel`@`localhost` PROCEDURE `update_user`(
    IN p_name VARCHAR(100),
    IN p_lastname VARCHAR(100),
    IN p_tipoDoc VARCHAR(50),
    IN p_document VARCHAR(50),
    IN p_phone VARCHAR(50),
    IN p_address VARCHAR(150),
    IN p_email VARCHAR(150),
    IN p_language VARCHAR(50),
    IN p_level VARCHAR(50),
    IN p_profile VARCHAR(50),
    IN p_status VARCHAR(50),
    IN p_active INT,
    IN p_password VARCHAR(255)
)
BEGIN
    UPDATE users
    SET 
        name = p_name,
        lastname = p_lastname,
        tipoDoc = p_tipoDoc,
        phone = p_phone,
        address = p_address,
        email = p_email,
        language = p_language,
        level = p_level,
        profile = p_profile,
        status = p_status,
        active = p_active,
        password = COALESCE(p_password, password)
    WHERE document = p_document;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*M!100616 SET NOTE_VERBOSITY=@OLD_NOTE_VERBOSITY */;

-- Dump completed on 2026-11-15 23:28:45

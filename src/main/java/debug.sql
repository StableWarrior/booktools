/* 20250317*/
CREATE TABLE `skgturn`.`inputdoc` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `merchand` VARCHAR(45) NULL,
  `merchfull` VARCHAR(254) NULL,
  `quantity` DOUBLE NULL,
  `revsum` DOUBLE NULL,
  `returnquant` DOUBLE NULL,
  `returnsumm` DOUBLE NULL,
  `revenue` DOUBLE NULL,
  `cash` DOUBLE NULL,
  `bank` DOUBLE NULL,
  `lastdate` DOUBLE NULL,
  `strdate` DOUBLE NULL,
  `rownum` INT NULL,
  PRIMARY KEY (`id`));
  
  
ALTER TABLE `skgturn`.`kls` 
CHANGE COLUMN `id` `id` INT NOT NULL AUTO_INCREMENT ,
ADD PRIMARY KEY (`id`);
;

/* 20250416*/ 

/* update kls */
UPDATE `skgturn`.`kls` SET `intvalue` = '1' WHERE (`id` = '17');
UPDATE `skgturn`.`kls` SET `intvalue` = '1' WHERE (`id` = '18');
UPDATE `skgturn`.`kls` SET `intvalue` = '2' WHERE (`id` = '19');
UPDATE `skgturn`.`kls` SET `intvalue` = '2' WHERE (`id` = '20');
UPDATE `skgturn`.`kls` SET `intvalue` = '2' WHERE (`id` = '21');

/* alter ofdturn */
ALTER TABLE `skgturn`.`ofdturn` 
ADD COLUMN `platform` INT NULL AFTER `total`;

/*debug ofdturn*/
update skgturn.ofdturn, skgturn.kls set ofdturn.platform=kls.intvalue where ofdturn.descr=kls.descr;

/*debug fields*/
ALTER TABLE `skgturn`.`ofdturn` 
CHANGE COLUMN `ofd` `ofd` DOUBLE(16,2) NULL DEFAULT '0' ,
CHANGE COLUMN `astral` `astral` DOUBLE(16,2) NULL DEFAULT '0' ;


/*20250417*/

/*sber table*/
DROP TABLE IF EXISTS `sberturn`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sberturn` (
  `id` int NOT NULL AUTO_INCREMENT,
  `compid` int DEFAULT NULL,
  `name` varchar(245) DEFAULT NULL,
  `first` date DEFAULT NULL,
  `last` date DEFAULT NULL,
  `morder` double(16,2) DEFAULT '0.00',
  `transfer` double(16,2) DEFAULT NULL,
  `cprent` double(16,2) DEFAULT NULL,
  `sberrent` double(16,2) DEFAULT NULL,
  `rcrent` double(16,2) DEFAULT NULL,
  `acquirent` double(16,2) DEFAULT NULL,
  `total` double(16,2) DEFAULT NULL,
  `compens` double(16,2) DEFAULT NULL,
  `loga` tinyint(1) DEFAULT NULL,
  `logb` tinyint(1) DEFAULT NULL,
  `logc` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*20250418*/

/*update companies*/
ALTER TABLE `skgturn`.`companies` 
CHANGE COLUMN `person` `person` VARCHAR(255) NULL DEFAULT NULL AFTER `inn`,
CHANGE COLUMN `phone` `phone` VARCHAR(255) NULL DEFAULT NULL AFTER `person`,
CHANGE COLUMN `pindex` `pindex` VARCHAR(255) NULL DEFAULT NULL AFTER `phone`,
CHANGE COLUMN `shortname` `shortname` VARCHAR(255) NULL DEFAULT NULL AFTER `pindex`,
CHANGE COLUMN `address` `address` TEXT NULL DEFAULT NULL ,
CHANGE COLUMN `bank` `bank` TEXT NULL DEFAULT NULL ,
CHANGE COLUMN `fullname` `fullname` TEXT NULL DEFAULT NULL ,
CHANGE COLUMN `loga` `loga` TINYINT(1) NULL DEFAULT NULL ,
CHANGE COLUMN `logb` `logb` TINYINT(1) NULL DEFAULT NULL ,
CHANGE COLUMN `logc` `logc` TINYINT(1) NULL DEFAULT NULL ;

/*20250522*/

/*add column companies*/
ALTER TABLE `skgturn`.`companies` 
--ADD COLUMN `datecreat` DATE NULL AFTER `korr`;
ADD COLUMN `changid` INT NULL AFTER `datecreat`;
CHANGE COLUMN `changid` `changid` INT NULL DEFAULT NULL AFTER `korr`;

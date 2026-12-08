SELECT fullname, shortname,loga,logb FROM companies;

DELETE FROM realizations; DELETE FROM doc; DELETE FROM companies;

/* 20250915*/

SELECT carrier, `month`,  sum(bank_cprent+cash_cprent) as rent FROM realizations GROUP BY `month`, carrier order by `month`,rent;

/*20250919*/
ALTER TABLE `skgturn`.`realizations` 
ADD COLUMN `cprent` DOUBLE(10,2) NULL DEFAULT 0.00 AFTER `cash_sum`;
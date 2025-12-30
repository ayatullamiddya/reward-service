CREATE TABLE `paypal`.`reward` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `user_id` INT NOT NULL,
  `points` INT NOT NULL,
  `sent_at` DATETIME NOT NULL,
  `tranx_id` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `tranx_id_UNIQUE` (`tranx_id` ASC) VISIBLE);
SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

CREATE SCHEMA IF NOT EXISTS `dss_restaurante`;
USE `dss_restaurante`;

-- =============================================================
-- TABELAS BASE
-- =============================================================

-- =============================================================
-- Restaurantes
-- =============================================================

CREATE TABLE IF NOT EXISTS `restaurante` (
                                             `id` INT NOT NULL AUTO_INCREMENT,
                                             `nome` VARCHAR(255) NOT NULL,
                                            `administrador` VARCHAR(255) NOT NULL,

    PRIMARY KEY (`id`)
    ) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `restaurante_posto` (
                                                   `restaurante_id` INT NOT NULL,
                                                   `posto_id` INT NOT NULL,
                                                   PRIMARY KEY (`restaurante_id`, `posto_id`),
    CONSTRAINT `fk_rp_restaurante` FOREIGN KEY (`restaurante_id`) REFERENCES `restaurante` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_rp_posto` FOREIGN KEY (`posto_id`) REFERENCES `posto` (`id`) ON DELETE CASCADE
    ) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `restaurante_funcionario` (
                                                         `restaurante_id` INT NOT NULL,
                                                         `funcionario_id` INT NOT NULL,
                                                         PRIMARY KEY (`restaurante_id`, `funcionario_id`),
    CONSTRAINT `fk_rf_restaurante` FOREIGN KEY (`restaurante_id`) REFERENCES `restaurante` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_rf_funcionario` FOREIGN KEY (`funcionario_id`) REFERENCES `funcionario` (`id`) ON DELETE CASCADE
    ) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `restaurante_ingrediente` (
                                                         `restaurante_id` INT NOT NULL,
                                                         `ingrediente_nome` VARCHAR(255) NOT NULL,
    PRIMARY KEY (`restaurante_id`, `ingrediente_nome`),
    CONSTRAINT `fk_ri_restaurante` FOREIGN KEY (`restaurante_id`) REFERENCES `restaurante` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_ri_ingrediente` FOREIGN KEY (`ingrediente_nome`) REFERENCES `ingrediente` (`nome`) ON DELETE CASCADE
    ) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `restaurante_pedido` (
                                                    `restaurante_id` INT NOT NULL,
                                                    `pedido_id` INT NOT NULL,
                                                    PRIMARY KEY (`restaurante_id`, `pedido_id`),
    CONSTRAINT `fk_rpd_restaurante` FOREIGN KEY (`restaurante_id`) REFERENCES `restaurante` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_rpd_pedido` FOREIGN KEY (`pedido_id`) REFERENCES `pedido` (`id`) ON DELETE CASCADE
    ) ENGINE = InnoDB;

-- =============================================================
-- Funcionários
-- =============================================================
CREATE TABLE IF NOT EXISTS `funcionario` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `posto` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `descricao` VARCHAR(255) NOT NULL,
  `funcionario_id` INT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_posto_funcionario`
    FOREIGN KEY (`funcionario_id`) REFERENCES `funcionario` (`id`)
    ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `administrador` (
  `username` VARCHAR(100) NOT NULL,
  `password` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`username`)
) ENGINE = InnoDB;

-- =============================================================
-- INGREDIENTES E ALERGÉNICOS
-- =============================================================

CREATE TABLE IF NOT EXISTS `ingrediente` (
  `nome` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`nome`)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `alergenico` (
  `nome` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`nome`)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `ingrediente_alergenico` (
  `ingrediente_nome` VARCHAR(255) NOT NULL,
  `alergenico_nome` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`ingrediente_nome`, `alergenico_nome`),
  CONSTRAINT `fk_ia_ingrediente` FOREIGN KEY (`ingrediente_nome`) REFERENCES `ingrediente` (`nome`) ON DELETE CASCADE,
  CONSTRAINT `fk_ia_alergenico` FOREIGN KEY (`alergenico_nome`) REFERENCES `alergenico` (`nome`) ON DELETE CASCADE
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `ingrediente_opcao_confecao` (
  `ingrediente_nome` VARCHAR(255) NOT NULL,
  `opcao` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`ingrediente_nome`, `opcao`),
  CONSTRAINT `fk_ioc_ingrediente`
    FOREIGN KEY (`ingrediente_nome`) REFERENCES `ingrediente` (`nome`)
    ON DELETE CASCADE
) ENGINE = InnoDB;

-- =============================================================
-- PRODUTOS
-- =============================================================

CREATE TABLE IF NOT EXISTS `produto` (
  `nome` VARCHAR(255) NOT NULL,
  `preco` FLOAT NOT NULL DEFAULT 0,
  PRIMARY KEY (`nome`)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `produto_ingrediente` (
  `produto_nome` VARCHAR(255) NOT NULL,
  `ingrediente_nome` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`produto_nome`, `ingrediente_nome`),
  CONSTRAINT `fk_pi_produto` FOREIGN KEY (`produto_nome`) REFERENCES `produto` (`nome`) ON DELETE CASCADE,
  CONSTRAINT `fk_pi_ingrediente` FOREIGN KEY (`ingrediente_nome`) REFERENCES `ingrediente` (`nome`) ON DELETE CASCADE
) ENGINE = InnoDB;

-- =============================================================
-- OPÇÕES DE PRODUTO
-- =============================================================

CREATE TABLE IF NOT EXISTS `opcoes_produto` (
  `nome` VARCHAR(255) NOT NULL,
  `preco` FLOAT NOT NULL,
  PRIMARY KEY (`nome`)
) ENGINE = InnoDB;

-- Liga OpcoesProduto a Ingredientes disponíveis
CREATE TABLE IF NOT EXISTS `opcoes_produto_ingrediente` (
  `opcoes_produto_nome` VARCHAR(255) NOT NULL,
  `ingrediente_nome` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`opcoes_produto_nome`, `ingrediente_nome`),
  CONSTRAINT `fk_opi_opcoes` FOREIGN KEY (`opcoes_produto_nome`) REFERENCES `opcoes_produto` (`nome`) ON DELETE CASCADE,
  CONSTRAINT `fk_opi_ingrediente` FOREIGN KEY (`ingrediente_nome`) REFERENCES `ingrediente` (`nome`) ON DELETE CASCADE
) ENGINE = InnoDB;

-- =============================================================
-- OPÇÕES DE MENU
-- =============================================================

CREATE TABLE IF NOT EXISTS `opcoes_menu` (
  `prato_principal_nome` VARCHAR(255) NOT NULL,
  `preco` FLOAT NOT NULL,
  PRIMARY KEY (`prato_principal_nome`),
  CONSTRAINT `fk_om_prato` FOREIGN KEY (`prato_principal_nome`) REFERENCES `opcoes_produto` (`nome`) ON DELETE CASCADE
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `opcoes_menu_acompanhamento` (
  `opcoes_menu_nome` VARCHAR(255) NOT NULL,
  `opcoes_produto_nome` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`opcoes_menu_nome`, `opcoes_produto_nome`),
  CONSTRAINT `fk_oma_menu` FOREIGN KEY (`opcoes_menu_nome`) REFERENCES `opcoes_menu` (`prato_principal_nome`) ON DELETE CASCADE,
  CONSTRAINT `fk_oma_produto` FOREIGN KEY (`opcoes_produto_nome`) REFERENCES `opcoes_produto` (`nome`) ON DELETE CASCADE
) ENGINE = InnoDB;

-- Bebidas disponíveis para este menu
CREATE TABLE IF NOT EXISTS `opcoes_menu_bebida` (
  `opcoes_menu_nome` VARCHAR(255) NOT NULL,
  `opcoes_produto_nome` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`opcoes_menu_nome`, `opcoes_produto_nome`),
  CONSTRAINT `fk_omb_menu` FOREIGN KEY (`opcoes_menu_nome`) REFERENCES `opcoes_menu` (`prato_principal_nome`) ON DELETE CASCADE,
  CONSTRAINT `fk_omb_produto` FOREIGN KEY (`opcoes_produto_nome`) REFERENCES `opcoes_produto` (`nome`) ON DELETE CASCADE
) ENGINE = InnoDB;

-- =============================================================
-- PEDIDOS
-- =============================================================

CREATE TABLE IF NOT EXISTS `pedido` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `nota` TEXT NULL,
  PRIMARY KEY (`id`)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `pedido_produto` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `pedido_id` INT NOT NULL,
  `produto_nome` VARCHAR(255) NOT NULL,
  `quantidade` INT NOT NULL DEFAULT 1,
  `preco_unitario` INT NOT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_pp_pedido` FOREIGN KEY (`pedido_id`) REFERENCES `pedido` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_pp_produto` FOREIGN KEY (`produto_nome`) REFERENCES `produto` (`nome`) ON DELETE CASCADE
) ENGINE = InnoDB;

-- =============================================================
-- TAREFAS
-- =============================================================

CREATE TABLE IF NOT EXISTS `tarefa` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `tempo_exec_medio` INT NOT NULL DEFAULT 0,
  `descricao` TEXT NULL,
  `hora_inicio` DATETIME NULL,
  `hora_fim` DATETIME NULL,
  `tarefa_pai_id` INT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_tarefa_pai` FOREIGN KEY (`tarefa_pai_id`) REFERENCES `tarefa` (`id`) ON DELETE CASCADE
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `tarefa_ingrediente` (
  `tarefa_id` INT NOT NULL,
  `ingrediente_nome` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`tarefa_id`, `ingrediente_nome`),
  CONSTRAINT `fk_ti_tarefa` FOREIGN KEY (`tarefa_id`) REFERENCES `tarefa` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_ti_ingrediente` FOREIGN KEY (`ingrediente_nome`) REFERENCES `ingrediente` (`nome`) ON DELETE CASCADE
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `tarefa_produto` (
  `tarefa_id` INT NOT NULL,
  `produto_nome` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`tarefa_id`, `produto_nome`),
  CONSTRAINT `fk_tp_tarefa` FOREIGN KEY (`tarefa_id`) REFERENCES `tarefa` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_tp_produto` FOREIGN KEY (`produto_nome`) REFERENCES `produto` (`nome`) ON DELETE CASCADE
) ENGINE = InnoDB;

SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;

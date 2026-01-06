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

CREATE TABLE restaurante (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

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

CREATE TABLE funcionario(
    nrUtilizador VARCHAR(5) PRIMARY KEY,  -- e.g., F03
    nome VARCHAR(255) NOT NULL,
    password VARCHAR(255),
    idPosto INT
) ENGINE=InnoDB;


CREATE TABLE gerentes (
    nrUtilizador VARCHAR(5) PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    idRestaurante INT NOT NULL,

    CONSTRAINT fk_gerente_restaurante
        FOREIGN KEY (idRestaurante)
        REFERENCES restaurante(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE admin(
    nrUtilizador VARCHAR(5) PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    password VARCHAR(255)
) ENGINE=InnoDB;

CREATE TABLE gerente_restaurante (
    gerente_id VARCHAR(5) NOT NULL,
    restaurante_id INT NOT NULL,
    PRIMARY KEY (gerente_id, restaurante_id),
    FOREIGN KEY (gerente_id) REFERENCES gerentes(nrUtilizador) ON DELETE CASCADE,
    FOREIGN KEY (restaurante_id) REFERENCES restaurante(id) ON DELETE CASCADE
);



CREATE TABLE posto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE posto_tarefa (
    posto_id INT NOT NULL,
    tarefa_id INT NOT NULL,
    estado ENUM('EM_ESPERA','A_FAZER','A_REALIZAR','CONCLUIDA') NOT NULL DEFAULT 'A_FAZER',
    PRIMARY KEY (posto_id, tarefa_id),
    CONSTRAINT fk_pt_posto FOREIGN KEY (posto_id) REFERENCES posto(id) ON DELETE CASCADE,
    CONSTRAINT fk_pt_tarefa FOREIGN KEY (tarefa_id) REFERENCES tarefa(id) ON DELETE CASCADE
) ENGINE=InnoDB;


-- =============================================================
-- INGREDIENTES E ALERGÉNICOS
-- =============================================================

CREATE TABLE ingrediente (
    nome VARCHAR(255) PRIMARY KEY
) ENGINE=InnoDB;

CREATE TABLE ingrediente_opcao_confecao (
    ingrediente_nome VARCHAR(255) NOT NULL,
    opcao VARCHAR(255) NOT NULL,

    PRIMARY KEY (ingrediente_nome, opcao),
    CONSTRAINT fk_ioc_ingrediente
        FOREIGN KEY (ingrediente_nome)
        REFERENCES ingrediente(nome)
        ON DELETE CASCADE
) ENGINE=InnoDB;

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

CREATE TABLE posto_stock (
    posto_id INT NOT NULL,
    ingrediente_nome VARCHAR(255) NOT NULL,
    quantidade INT NOT NULL DEFAULT 0,
    PRIMARY KEY (posto_id, ingrediente_nome),
    FOREIGN KEY (posto_id) REFERENCES posto(id) ON DELETE CASCADE,
    FOREIGN KEY (ingrediente_nome) REFERENCES ingrediente(nome) ON DELETE CASCADE
) ENGINE=InnoDB;

-- =============================================================
-- PRODUTOS
-- =============================================================

CREATE TABLE produto (
    nome VARCHAR(255) PRIMARY KEY,
    preco FLOAT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE produto_ingrediente (
    produto_nome VARCHAR(255) NOT NULL,
    ingrediente_nome VARCHAR(255) NOT NULL,

    PRIMARY KEY (produto_nome, ingrediente_nome),

    CONSTRAINT fk_pi_produto
        FOREIGN KEY (produto_nome)
        REFERENCES produto(nome)
        ON DELETE CASCADE,

    CONSTRAINT fk_pi_ingrediente
        FOREIGN KEY (ingrediente_nome)
        REFERENCES ingrediente(nome)
        ON DELETE CASCADE
) ENGINE=InnoDB;

-- =============================================================
-- OPÇÕES DE PRODUTO
-- =============================================================

CREATE TABLE opcoes_produto (
    nome VARCHAR(255) PRIMARY KEY,
    preco FLOAT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE opcoes_produto_ingrediente (
    opcoes_produto_nome VARCHAR(255) NOT NULL,
    ingrediente_nome VARCHAR(255) NOT NULL,

    PRIMARY KEY (opcoes_produto_nome, ingrediente_nome),

    CONSTRAINT fk_opi_opcoes
        FOREIGN KEY (opcoes_produto_nome)
        REFERENCES opcoes_produto(nome)
        ON DELETE CASCADE,

    CONSTRAINT fk_opi_ingrediente
        FOREIGN KEY (ingrediente_nome)
        REFERENCES ingrediente(nome)
        ON DELETE CASCADE
) ENGINE=InnoDB;


CREATE TABLE opcoes_produto_tarefa (
  opcoes_produto_nome VARCHAR(255) NOT NULL,
  tarefa_id INT NOT NULL,
  PRIMARY KEY (opcoes_produto_nome, tarefa_id),
  FOREIGN KEY (opcoes_produto_nome)
      REFERENCES opcoes_produto(nome) ON DELETE CASCADE,
  FOREIGN KEY (tarefa_id)
      REFERENCES tarefa(id) ON DELETE CASCADE
);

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

CREATE TABLE pedido (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nota TEXT,
    entrega VARCHAR(50),
    hora_inicio DATETIME,
    hora_fim DATETIME
) ENGINE=InnoDB;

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

CREATE TABLE IF NOT EXISTS opcoes_tarefa (
    ingrediente_nome VARCHAR(255) NOT NULL,
    descricao TEXT NOT NULL,
    duracao INT NOT NULL,              -- segundos
    tipo_posto VARCHAR(255) NOT NULL,

    PRIMARY KEY (ingrediente_nome),
    CONSTRAINT fk_ot_ingrediente
        FOREIGN KEY (ingrediente_nome)
        REFERENCES ingrediente(nome)
        ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE tarefa (
    id INT AUTO_INCREMENT PRIMARY KEY,
    descricao TEXT NOT NULL,
    duracao INT NOT NULL,
    tipo_posto VARCHAR(255) NOT NULL,
    estado ENUM('EM_ESPERA','A_FAZER','EM_PROCESSAMENTO','CONCLUIDA') NOT NULL,
    is_ultima BOOLEAN NOT NULL DEFAULT FALSE,
    pedido_id INT NOT NULL,
    ingrediente_nome VARCHAR(255) NULL,
    CONSTRAINT fk_tarefa_pedido FOREIGN KEY (pedido_id) REFERENCES pedido(id) ON DELETE CASCADE,
    CONSTRAINT fk_tarefa_ingrediente FOREIGN KEY (ingrediente_nome) REFERENCES ingrediente(nome) ON DELETE RESTRICT
) ENGINE=InnoDB;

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

USE `dss_restaurante`;

-- =============================================================
-- FUNCIONÁRIOS
-- =============================================================
INSERT INTO `funcionario` (`nome`) VALUES 
('João Silva'),
('Maria Santos'),
('Pedro Costa'),
('Ana Ferreira'),
('Carlos Oliveira'),
('Sofia Rodrigues'),
('Miguel Pereira'),
('Beatriz Almeida');

-- =============================================================
-- POSTOS DE TRABALHO
-- =============================================================
INSERT INTO `posto` (`descricao`, `funcionario_id`) VALUES 
('Cozinha Principal', 1),
('Cozinha Secundária', 2),
('Grelhados', 3),
('Frituras', 4),
('Preparação Saladas', 5),
('Sobremesas', 6),
('Montagem Pedidos', 7),
('Bebidas', 8);

-- =============================================================
-- INGREDIENTES
-- =============================================================
INSERT INTO `ingrediente` (`nome`) VALUES 
('Bife de Vaca'),
('Frango'),
('Salmão'),
('Batata'),
('Arroz'),
('Alface'),
('Tomate'),
('Cebola'),
('Queijo'),
('Pão'),
('Ovo'),
('Bacon'),
('Cogumelos'),
('Pimento'),
('Maionese'),
('Ketchup'),
('Mostarda'),
('Gelo'),
('Limão');

-- =============================================================
-- ALERGÉNICOS
-- =============================================================
INSERT INTO `alergenico` (`nome`) VALUES 
('Lactose'),
('Glúten'),
('Ovo');

-- =============================================================
-- INGREDIENTES -> ALERGÉNICOS
-- =============================================================
INSERT INTO `ingrediente_alergenico` (`ingrediente_nome`, `alergenico_nome`) VALUES 
('Queijo', 'Lactose'),
('Pão', 'Glúten'),
('Ovo', 'Ovo'),
('Maionese', 'Ovo'),
('Arroz', 'Glúten');

-- =============================================================
-- OPÇÕES DE CONFEÇÃO POR INGREDIENTE
-- =============================================================
INSERT INTO `ingrediente_opcao_confecao` (`ingrediente_nome`, `opcao`) VALUES 
('Bife de Vaca', 'Mal passado'),
('Bife de Vaca', 'Médio'),
('Bife de Vaca', 'Bem passado'),
('Frango', 'Grelhado'),
('Frango', 'Frito'),
('Frango', 'Assado'),
('Salmão', 'Grelhado'),
('Salmão', 'Fumado'),
('Salmão', 'Cru'),
('Batata', 'Frita'),
('Batata', 'Assada'),
('Batata', 'Cozida'),
('Arroz', 'Cozido'),
('Arroz', 'Salteado'),
('Ovo', 'Estrelado'),
('Ovo', 'Cozido'),
('Ovo', 'Mexido'),
('Ovo', 'Escalfado'),
('Bacon', 'Frito'),
('Bacon', 'Crocante'),
('Gelo', 'Muito'),
('Gelo', 'Pouco'),
('Limão', 'Muito'),
('Limão', 'Pouco');

-- =============================================================
-- PRODUTOS
-- =============================================================
INSERT INTO `produto` (`nome`, `preco`) VALUES 
('Hambúrguer Clássico', 850),
('Hambúrguer Cheese', 950),
('Hambúrguer Bacon', 1050),
('Hambúrguer Vegetariano', 800),
('Prego no Prato', 1200),
('Frango Grelhado', 1100),
('Salmão Grelhado', 1400),
('Salada Caesar', 750),
('Salada Mista', 600),
('Batatas Fritas', 300),
('Batatas Assadas', 350),
('Arroz Branco', 250),
('Arroz de Tomate', 300),
('Copo de Coca-Cola', 200),
('Copo de Fanta Laranja', 200),
('Copo de Sprite', 200),
('Copo de Água', 150),
('Copo de Sumo Natural', 300),
('Copo de Cerveja', 250),
('Copo de Vinho Tinto', 350);

-- =============================================================
-- PRODUTO -> INGREDIENTES
-- =============================================================
INSERT INTO `produto_ingrediente` (`produto_nome`, `ingrediente_nome`) VALUES 
('Hambúrguer Clássico', 'Bife de Vaca'),
('Hambúrguer Clássico', 'Alface'),
('Hambúrguer Clássico', 'Tomate'),
('Hambúrguer Clássico', 'Pão'),
('Hambúrguer Cheese', 'Bife de Vaca'),
('Hambúrguer Cheese', 'Queijo'),
('Hambúrguer Cheese', 'Alface'),
('Hambúrguer Cheese', 'Pão'),
('Hambúrguer Bacon', 'Bife de Vaca'),
('Hambúrguer Bacon', 'Bacon'),
('Hambúrguer Bacon', 'Queijo'),
('Hambúrguer Bacon', 'Pão'),
('Prego no Prato', 'Bife de Vaca'),
('Prego no Prato', 'Batata'),
('Prego no Prato', 'Ovo'),
('Frango Grelhado', 'Frango'),
('Frango Grelhado', 'Arroz'),
('Frango Grelhado', 'Alface'),
('Salmão Grelhado', 'Salmão'),
('Salmão Grelhado', 'Batata'),
('Salmão Grelhado', 'Alface'),
('Salada Caesar', 'Alface'),
('Salada Caesar', 'Frango'),
('Salada Caesar', 'Queijo'),
('Salada Mista', 'Alface'),
('Salada Mista', 'Tomate'),
('Salada Mista', 'Cebola'),
('Batatas Fritas', 'Batata'),
('Batatas Assadas', 'Batata'),
('Arroz Branco', 'Arroz'),
('Arroz de Tomate', 'Arroz'),
('Arroz de Tomate', 'Tomate');

-- =============================================================
-- OPÇÕES DE PRODUTO
-- =============================================================
INSERT INTO `opcoes_produto` (`nome`, `preco`) VALUES
('Hambúrguer Clássico', 850),
('Hambúrguer Cheese', 950),
('Hambúrguer Bacon', 1050),
('Batatas Fritas', 300),
('Batatas Assadas', 350),
('Arroz Branco', 250),
('Arroz de Tomate', 300),
('Copo de Coca-Cola', 200),
('Copo de Água', 150),
('Copo de Cerveja', 250);

-- =============================================================
-- OPÇÕES PRODUTO -> INGREDIENTES
-- =============================================================
INSERT INTO `opcoes_produto_ingrediente` (`opcoes_produto_nome`, `ingrediente_nome`) VALUES 
('Hambúrguer Clássico', 'Bife de Vaca'),
('Hambúrguer Clássico', 'Alface'),
('Hambúrguer Clássico', 'Tomate'),
('Hambúrguer Cheese', 'Bife de Vaca'),
('Hambúrguer Cheese', 'Queijo'),
('Hambúrguer Bacon', 'Bife de Vaca'),
('Hambúrguer Bacon', 'Bacon'),
('Batatas Fritas', 'Batata'),
('Batatas Assadas', 'Batata'),
('Arroz Branco', 'Arroz'),
('Arroz de Tomate', 'Arroz'),
('Copo de Coca-Cola', 'Gelo'),
('Copo de Coca-Cola', 'Limão'),
('Copo de Água', 'Gelo'),
('Copo de Água', 'Limão'),
('Copo de Cerveja', 'Gelo');

-- =============================================================
-- OPÇÕES DE MENU
-- =============================================================
INSERT INTO `opcoes_menu` (`prato_principal_nome`, `preco`) VALUES
('Hambúrguer Clássico', 1500),
('Hambúrguer Cheese', 1600),
('Hambúrguer Bacon', 1700);

-- =============================================================
-- ACOMPANHAMENTOS DISPONÍVEIS PARA CADA MENU
-- =============================================================
INSERT INTO `opcoes_menu_acompanhamento` (`opcoes_menu_nome`, `opcoes_produto_nome`) VALUES 
('Hambúrguer Clássico', 'Batatas Fritas'),
('Hambúrguer Clássico', 'Batatas Assadas'),
('Hambúrguer Clássico', 'Arroz Branco'),
('Hambúrguer Clássico', 'Arroz de Tomate'),
('Hambúrguer Cheese', 'Batatas Fritas'),
('Hambúrguer Cheese', 'Batatas Assadas'),
('Hambúrguer Bacon', 'Batatas Fritas'),
('Hambúrguer Bacon', 'Batatas Assadas');

-- =============================================================
-- BEBIDAS DISPONÍVEIS PARA CADA MENU
-- =============================================================
INSERT INTO `opcoes_menu_bebida` (`opcoes_menu_nome`, `opcoes_produto_nome`) VALUES 
('Hambúrguer Clássico', 'Copo de Coca-Cola'),
('Hambúrguer Clássico', 'Copo de Água'),
('Hambúrguer Clássico', 'Copo de Cerveja'),
('Hambúrguer Cheese', 'Copo de Coca-Cola'),
('Hambúrguer Cheese', 'Copo de Água'),
('Hambúrguer Cheese', 'Copo de Cerveja'),
('Hambúrguer Bacon', 'Copo de Coca-Cola'),
('Hambúrguer Bacon', 'Copo de Água'),
('Hambúrguer Bacon', 'Copo de Cerveja');

-- =============================================================
-- TAREFAS
-- =============================================================
INSERT INTO `tarefa` (`tempo_exec_medio`, `descricao`, `hora_inicio`, `hora_fim`) VALUES 
(15, 'Preparar hambúrguer clássico', '2024-12-25 12:00:00', '2024-12-25 12:15:00'),
(10, 'Fritar batatas', '2024-12-25 12:05:00', '2024-12-25 12:15:00'),
(5, 'Montar pedido', '2024-12-25 12:15:00', '2024-12-25 12:20:00'),
(20, 'Preparar salmão grelhado', '2024-12-25 12:30:00', NULL),
(8, 'Preparar salada caesar', '2024-12-25 12:35:00', NULL);

-- =============================================================
-- PEDIDOS
-- =============================================================
INSERT INTO `pedido` (`nota`) VALUES 
('Sem cebola no hambúrguer'),
('Cliente VIP - prioridade alta'),
(NULL),
('Alergia a lactose - atenção ao queijo'),
('Para levar');

INSERT INTO `pedido_produto` (`pedido_id`, `produto_nome`, `quantidade`, `preco_unitario`) VALUES 
(1, 'Hambúrguer Clássico', 1, 850),
(1, 'Batatas Fritas', 1, 300),
(1, 'Copo de Coca-Cola', 2, 200),
(2, 'Salmão Grelhado', 1, 1400),
(2, 'Batatas Assadas', 1, 350),
(2, 'Copo de Vinho Tinto', 1, 350),
(3, 'Frango Grelhado', 1, 1100),
(3, 'Arroz Branco', 1, 250),
(3, 'Copo de Água', 1, 150),
(4, 'Hambúrguer Clássico', 1, 850),
(4, 'Salada Mista', 1, 600),
(5, 'Hambúrguer Cheese', 1, 950),
(5, 'Hambúrguer Bacon', 1, 1050),
(5, 'Batatas Fritas', 2, 300);

-- =============================================================
-- ADMINISTRADORES
-- =============================================================
INSERT INTO `administrador` (`username`, `password`) VALUES 
('admin', 'admin123'),
('gerente', 'gerente456');

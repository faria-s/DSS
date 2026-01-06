USE `dss_restaurante`;

-- =============================================================
-- UTILIZADORES
-- =============================================================

INSERT INTO restaurante (nome) VALUES
('Restaurante Central'),
('Cantina Universitária'),
('Bistrô do Norte'),
('Sabores do Sul'),
('Fast & Fresh');

-- FUNCIONÁRIOS
INSERT INTO `funcionario` (`nrUtilizador`, `nome`, `password`, `idPosto`) VALUES
('F01', 'João Silva', 'senha1', 1),
('F02', 'Maria Santos', 'senha2', 2),
('F03', 'Pedro Costa', 'senha3', 3),
('F04', 'Ana Ferreira', 'senha4', 4),
('F05', 'Carlos Oliveira', 'senha5', 5),
('F06', 'Sofia Rodrigues', 'senha6', 6),
('F07', 'Miguel Pereira', 'senha7', 7),
('F08', 'Beatriz Almeida', 'senha8', 8),
('F09', 'Dinis Carvalho', 'senha9', 9);

-- GERENTE
INSERT INTO `gerentes` (`nrUtilizador`, `nome`, `password`, `idRestaurante`) VALUES
('G01', 'Jessica Sousa', 'senha2', 1),
('G02', 'Roberto Paulo', 'senha3', 2);

-- ADMIN
INSERT INTO `admin` (`nrUtilizador`, `nome`, `password`) VALUES
('admin', 'Rui Alberto', 'senha1');

-- =============================================================
-- POSTOS DE TRABALHO
-- =============================================================
-- Corrected POSTOS DE TRABALHO
INSERT INTO `posto` (`descricao`) VALUES
('Cozinha Principal'),
('Cozinha Secundária'),
('Grelhados'),
('Frituras'),
('Preparação Saladas'),
('Sobremesas'),
('Montagem Pedidos'),
('Bebidas'),
('Entrega');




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
('Limão'),
('Nenhum');

INSERT INTO posto_stock (posto_id, ingrediente_nome, quantidade) VALUES
(1, 'Bife de Vaca', 20),
(1, 'Frango', 20),
(1, 'Salmão', 15),
(1, 'Bacon', 15),
(1, 'Arroz', 15),
(1, 'Ovo', 30),
(2, 'Arroz', 0);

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
-- TAREFAS
-- =============================================================
INSERT INTO `tarefa`
(descricao, duracao, tipo_posto, estado, is_ultima, pedido_id, ingrediente_nome)
VALUES
('Preparar hambúrguer clássico', 15, 'Cozinha Principal', 'EM_ESPERA', FALSE, 1, 'Bife de Vaca'),
('Fritar batatas', 10, 'Frituras', 'EM_ESPERA', FALSE, 1, 'Batata'),
('Montar pedido', 5, 'Montagem Pedidos', 'EM_ESPERA', FALSE, 1, 'Pão'),
('Preparar salmão grelhado', 20, 'Cozinha Principal', 'EM_ESPERA', FALSE, 2, 'Salmão'),
('Preparar salada caesar', 8, 'Preparação Saladas', 'EM_ESPERA', FALSE, 2, 'Alface'),
('Entrega', 2, 'Entrega', 'EM_ESPERA', TRUE, 1, 'Nenhum');

-- =============================================================
-- OPÇÕES DE TAREFA
-- =============================================================
-- Corrected OPÇÕES DE TAREFA
INSERT INTO `opcoes_tarefa` (descricao, tipo_posto, ingrediente_nome, duracao) VALUES
('Preparar bife', 'Cozinha Principal', 'Bife de Vaca', 15),
('Preparar frango', 'Cozinha Principal', 'Frango', 12),
('Preparar salmão', 'Cozinha Principal', 'Salmão', 20),
('Fritar batatas', 'Frituras', 'Batata', 10),
('Cozinhar arroz', 'Cozinha Secundária', 'Arroz', 10),
('Preparar alface', 'Preparação Saladas', 'Alface', 5),
('Preparar tomate', 'Preparação Saladas', 'Tomate', 5),
('Preparar cebola', 'Preparação Saladas', 'Cebola', 5),
('Derreter queijo', 'Cozinha Principal', 'Queijo', 5),
('Preparar pão', 'Montagem Pedidos', 'Pão', 2),
('Preparar ovo', 'Cozinha Secundária', 'Ovo', 8),
('Preparar bacon', 'Cozinha Secundária', 'Bacon', 5),
('Preparar cogumelos', 'Cozinha Secundária', 'Cogumelos', 5),
('Preparar pimento', 'Preparação Saladas', 'Pimento', 5),
('Preparar maionese', 'Cozinha Secundária', 'Maionese', 3),
('Preparar ketchup', 'Montagem Pedidos', 'Ketchup', 2),
('Preparar mostarda', 'Montagem Pedidos', 'Mostarda', 2),
('Adicionar gelo', 'Bebidas', 'Gelo', 1),
('Adicionar limão', 'Bebidas', 'Limão', 1),
('Entrega', 'Entrega', 'Nenhum', 2);


-- =============================================================
-- NOVOS PEDIDOS
-- =============================================================
INSERT INTO `pedido` (`nota`, `hora_inicio`, `hora_fim`, `entrega`) VALUES
('Sem cebola no hambúrguer', '2026-01-06 12:00:00', '2026-01-06 12:20:00', 'Entrega normal'),
('Cliente VIP - prioridade alta', '2026-01-06 12:10:00', '2026-01-06 12:40:00', 'Entrega rápida'),
('Para viagem', '2026-01-06 12:15:00', '2026-01-06 12:35:00', 'Para levar'),
('Atenção: alergia a glúten', '2026-01-06 12:20:00', '2026-01-06 12:50:00', 'Mesa 1'),
('Mesa 5, entrega rápida', '2026-01-06 12:25:00', '2026-01-06 12:45:00', 'Entrega rápida'),
('Sem bacon, por favor', '2026-01-06 12:30:00', '2026-01-06 12:55:00', 'Entrega normal'),
('Adicionar extra queijo', '2026-01-06 12:35:00', '2026-01-06 12:55:00', 'Mesa 3'),
('Pedido para grupo, múltiplos pratos', '2026-01-06 12:40:00', '2026-01-06 13:10:00', 'Mesa 4'),
('Refresco extra gelo', '2026-01-06 12:45:00', '2026-01-06 13:00:00', 'Entrega normal'),
('Para levar, sem salada', '2026-01-06 12:50:00', '2026-01-06 13:10:00', 'Para levar'),
('Almoço executivo', '2026-01-06 13:00:00', '2026-01-06 13:30:00', 'Mesa 2'),
('Jantar romântico, mesa 2', '2026-01-06 19:00:00', '2026-01-06 19:45:00', 'Mesa 2'),
('Pedido rápido, sobremesa incluída', '2026-01-06 13:05:00', '2026-01-06 13:25:00', 'Entrega rápida'),
('Entrega urgente, mesa 8', '2026-01-06 13:10:00', '2026-01-06 13:40:00', 'Entrega urgente'),
('Sem ovo no prato', '2026-01-06 13:15:00', '2026-01-06 13:35:00', 'Mesa 6'),
('Bebida separada do prato principal', '2026-01-06 13:20:00', '2026-01-06 13:40:00', 'Mesa 7');

-- =============================================================
-- ASSOCIAR PEDIDOS A RESTAURANTES
-- =============================================================
INSERT INTO restaurante_pedido (restaurante_id, pedido_id) VALUES
-- Restaurante Central
(1, 1),
(1, 2),
(1, 6),
(1, 7),
(1, 8),
-- Cantina Universitária
(2, 3),
(2, 9),
(2, 10),
-- Bistrô do Norte
(3, 4),
(3, 11),
(3, 12),
-- Sabores do Sul
(4, 5),
(4, 13),
(4, 14),
-- Fast & Fresh
(5, 15),
(5, 16),
(5, 17),
(5, 18),
(5, 19),
(5, 20),
(5, 21);

-- =============================================================
-- PEDIDO -> PRODUTOS (associações)
-- =============================================================
INSERT INTO `pedido_produto` (`pedido_id`, `produto_nome`, `quantidade`, `preco_unitario`) VALUES
-- Pedido 6 (Restaurante Central)
(6, 'Hambúrguer Clássico', 2, 850),
(6, 'Batatas Fritas', 1, 300),
(6, 'Copo de Coca-Cola', 2, 200),

-- Pedido 7 (Restaurante Central)
(7, 'Salmão Grelhado', 1, 1400),
(7, 'Salada Caesar', 1, 750),
(7, 'Copo de Vinho Tinto', 1, 350),

-- Pedido 8 (Restaurante Central)
(8, 'Frango Grelhado', 1, 1100),
(8, 'Arroz Branco', 1, 250),
(8, 'Copo de Água', 1, 150),

-- Pedido 9 (Cantina Universitária)
(9, 'Hambúrguer Cheese', 1, 950),
(9, 'Batatas Assadas', 1, 350),
(9, 'Copo de Coca-Cola', 1, 200),

-- Pedido 10 (Cantina Universitária)
(10, 'Hambúrguer Clássico', 1, 850),
(10, 'Salada Mista', 1, 600),
(10, 'Copo de Fanta Laranja', 1, 200),

-- Pedido 11 (Bistrô do Norte)
(11, 'Prego no Prato', 1, 1200),
(11, 'Arroz de Tomate', 1, 300),
(11, 'Copo de Água', 1, 150),

-- Pedido 12 (Bistrô do Norte)
(12, 'Hambúrguer Bacon', 1, 1050),
(12, 'Batatas Fritas', 1, 300),
(12, 'Copo de Cerveja', 1, 250),

-- Pedido 13 (Sabores do Sul)
(13, 'Salada Caesar', 1, 750),
(13, 'Copo de Sumo Natural', 1, 300),

-- Pedido 14 (Sabores do Sul)
(14, 'Frango Grelhado', 1, 1100),
(14, 'Batatas Assadas', 1, 350),

-- Pedido 15 (Fast & Fresh)
(15, 'Hambúrguer Clássico', 1, 850),
(15, 'Copo de Coca-Cola', 1, 200),

-- Pedido 16 (Fast & Fresh)
(16, 'Hambúrguer Cheese', 1, 950),
(16, 'Batatas Fritas', 1, 300),
(16, 'Copo de Água', 1, 150),

-- Pedido 17 (Fast & Fresh)
(17, 'Hambúrguer Bacon', 2, 1050),
(17, 'Batatas Assadas', 1, 350),
(17, 'Copo de Cerveja', 1, 250),

-- Pedido 18 (Fast & Fresh)
(18, 'Prego no Prato', 1, 1200),
(18, 'Salada Mista', 1, 600),
(18, 'Copo de Coca-Cola', 1, 200),

-- Pedido 19 (Fast & Fresh)
(19, 'Salmão Grelhado', 1, 1400),
(19, 'Arroz Branco', 1, 250),

-- Pedido 20 (Fast & Fresh)
(20, 'Hambúrguer Clássico', 1, 850),
(20, 'Salada Caesar', 1, 750),

-- Pedido 21 (Fast & Fresh)
(21, 'Frango Grelhado', 1, 1100),
(21, 'Batatas Fritas', 1, 300),
(21, 'Copo de Água', 1, 150);

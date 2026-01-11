USE `dss_restaurante`;

-- =============================================================
-- UTILIZADORES
-- =============================================================

INSERT INTO restaurante (nome) VALUES
('Restaurante Central'),
('Cantina Universitária'),
('Bistrô do Norte');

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
('F09', 'Dinis Carvalho', 'senha9', 9),
('F10', 'Laura Mendes', 'senha10', 10),
('F11', 'Tiago Nunes', 'senha11', 11),
('F12', 'Inês Gomes', 'senha12', 12);

-- GERENTE
INSERT INTO `gerentes` (`nrUtilizador`, `nome`, `password`, `idRestaurante`) VALUES
('G01', 'Jessica Sousa', 'senha2', 1),
('G02', 'Roberto Paulo', 'senha3', 2),
('G03', 'Ana Martins', 'senha4', 3);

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
('Entrega'),
('Padaria'),
('Churrasqueira'),
('Forno'),
('Bar'),
('Cafeteira'),
('Gelataria');

INSERT INTO `restaurante_posto` (`restaurante_id`, `posto_id`) VALUES
-- Restaurante Central (id 1)
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6), (1, 7), (1, 8), (1, 9), (1, 10),
-- Cantina Universitária (id 2)
(2, 1), (2, 2), (2, 3), (2, 4), (2, 5), (2, 6), (2, 7), (2, 8), (2, 9), (2, 11),
-- Bistrô do Norte (id 3)
(3, 1), (3, 2), (3, 3), (3, 4), (3, 5), (3, 6), (3, 7), (3, 8), (3, 9), (3, 12), (3, 13), (3, 14), (3, 15);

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
('Nenhum'),
('Entrega'),
('Azeitona'),
('Pepino'),
('Cenoura'),
('Abacate'),
('Manteiga'),
('Leite'),
('Farinha'),
('Açúcar'),
('Chocolate'),
('Morango'),
('Banana'),
('Maçã'),
('Pêra'),
('Uva'),
('Salsicha'),
('Atum'),
('Camarão'),
('Polvo'),
('Lula'),
('Azeite'),
('Vinagre'),
('Sal'),
('Pimenta'),
('Alho'),
('Cebolinho'),
('Manjericão'),
('Orégãos'),
('Molho de Soja'),
('Molho Barbecue'),
('Café'),
('Chá'),
('Vinho'),
('Gin'),
('Tónico');

-- =============================================================
-- ALERGÉNICOS
-- =============================================================
INSERT INTO `alergenico` (`nome`) VALUES 
('Lactose'),
('Glúten'),
('Ovo'),
('Amendoim'),
('Marisco'),
('Nozes'),
('Soja'),
('Sesamo'),
('Peixe'),
('Mostarda'),
('Sulfito'),
('Celeria');

-- =============================================================
-- INGREDIENTES -> ALERGÉNICOS
-- =============================================================
INSERT INTO `ingrediente_alergenico` (`ingrediente_nome`, `alergenico_nome`) VALUES 
('Queijo', 'Lactose'),
('Pão', 'Glúten'),
('Ovo', 'Ovo'),
('Maionese', 'Ovo'),
('Arroz', 'Glúten'),
('Manteiga', 'Lactose'),
('Leite', 'Lactose'),
('Farinha', 'Glúten'),
('Salsicha', 'Soja'),
('Atum', 'Peixe'),
('Camarão', 'Marisco'),
('Polvo', 'Marisco'),
('Lula', 'Marisco'),
('Molho de Soja', 'Soja'),
('Molho Barbecue', 'Mostarda'),
('Chocolate', 'Nozes'),
('Açúcar', 'Sulfito');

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
('Limão', 'Pouco'),
('Azeitona', 'Inteira'),
('Azeitona', 'Picada'),
('Pepino', 'Fatiado'),
('Pepino', 'Em cubos'),
('Cenoura', 'Ralada'),
('Cenoura', 'Cozida'),
('Abacate', 'Amassado'),
('Abacate', 'Fatiado'),
('Manteiga', 'Derretida'),
('Manteiga', 'Em barra'),
('Leite', 'Fervido'),
('Leite', 'Frio'),
('Farinha', 'Peneirada'),
('Farinha', 'Misturada'),
('Açúcar', 'Refinado'),
('Açúcar', 'Mascavado'),
('Chocolate', 'Derretido'),
('Chocolate', 'Raspado'),
('Morango', 'Inteiro'),
('Morango', 'Picado'),
('Banana', 'Fatiada'),
('Banana', 'Amassada'),
('Maçã', 'Descascada'),
('Maçã', 'Com casca'),
('Pêra', 'Inteira'),
('Pêra', 'Fatiada'),
('Uva', 'Sem caroço'),
('Uva', 'Com caroço'),
('Salsicha', 'Grelhada'),
('Salsicha', 'Frita'),
('Atum', 'Em lata'),
('Atum', 'Fresco grelhado'),
('Camarão', 'Cozido'),
('Camarão', 'Grelhado'),
('Polvo', 'Cozido'),
('Polvo', 'Grelhado'),
('Lula', 'Frita'),
('Lula', 'Recheada'),
('Azeite', 'Virgem'),
('Azeite', 'Refinado'),
('Vinagre', 'Balsâmico'),
('Vinagre', 'De vinho'),
('Sal', 'Fino'),
('Sal', 'Grosso'),
('Pimenta', 'Preta'),
('Pimenta', 'Branca'),
('Alho', 'Picado'),
('Alho', 'Inteiro'),
('Cebolinho', 'Picado'),
('Cebolinho', 'Inteiro'),
('Manjericão', 'Fresco'),
('Manjericão', 'Seco'),
('Orégãos', 'Fresco'),
('Orégãos', 'Seco'),
('Molho de Soja', 'Claro'),
('Molho de Soja', 'Escuro'),
('Molho Barbecue', 'Doce'),
('Molho Barbecue', 'Picante');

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
('Copo de Vinho Tinto', 350),
('Wrap de Frango', 700),
('Pizza Margherita', 900),
('Tacos de Carne', 800),
('Sushi Misto', 1500),
('Pasta Carbonara', 950),
('Bolo de Chocolate', 400),
('Gelado de Baunilha', 300),
('Fruta da Época', 250),
('Café Expresso', 100),
('Chá Verde', 150),
('Hot Dog', 500),
('Sanduíche de Atum', 600),
('Ceviche de Camarão', 1200),
('Polvo à Lagareiro', 1600),
('Arroz de Marisco', 1400),
('Salada Grega', 700),
('Batatas Doce Fritas', 350),
('Arroz Integral', 300),
('Copo de Limonada', 250),
('Copo de Vinho Branco', 350),
('Copo de Gin Tónico', 400);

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
('Arroz de Tomate', 'Tomate'),
('Wrap de Frango', 'Frango'),
('Wrap de Frango', 'Alface'),
('Wrap de Frango', 'Tomate'),
('Wrap de Frango', 'Pão'),
('Pizza Margherita', 'Tomate'),
('Pizza Margherita', 'Queijo'),
('Pizza Margherita', 'Manjericão'),
('Pizza Margherita', 'Farinha'),
('Tacos de Carne', 'Bife de Vaca'),
('Tacos de Carne', 'Pimento'),
('Tacos de Carne', 'Cebola'),
('Tacos de Carne', 'Pão'),
('Sushi Misto', 'Salmão'),
('Sushi Misto', 'Atum'),
('Sushi Misto', 'Arroz'),
('Sushi Misto', 'Molho de Soja'),
('Pasta Carbonara', 'Ovo'),
('Pasta Carbonara', 'Bacon'),
('Pasta Carbonara', 'Queijo'),
('Pasta Carbonara', 'Farinha'),
('Bolo de Chocolate', 'Chocolate'),
('Bolo de Chocolate', 'Farinha'),
('Bolo de Chocolate', 'Açúcar'),
('Bolo de Chocolate', 'Ovo'),
('Gelado de Baunilha', 'Leite'),
('Gelado de Baunilha', 'Açúcar'),
('Gelado de Baunilha', 'Ovo'),
('Fruta da Época', 'Morango'),
('Fruta da Época', 'Banana'),
('Fruta da Época', 'Maçã'),
('Café Expresso', 'Café'),
('Chá Verde', 'Chá'),
('Hot Dog', 'Salsicha'),
('Hot Dog', 'Pão'),
('Hot Dog', 'Mostarda'),
('Sanduíche de Atum', 'Atum'),
('Sanduíche de Atum', 'Pão'),
('Sanduíche de Atum', 'Alface'),
('Sanduíche de Atum', 'Tomate'),
('Ceviche de Camarão', 'Camarão'),
('Ceviche de Camarão', 'Limão'),
('Ceviche de Camarão', 'Cebola'),
('Ceviche de Camarão', 'Pimento'),
('Polvo à Lagareiro', 'Polvo'),
('Polvo à Lagareiro', 'Batata'),
('Polvo à Lagareiro', 'Azeite'),
('Polvo à Lagareiro', 'Alho'),
('Arroz de Marisco', 'Arroz'),
('Arroz de Marisco', 'Camarão'),
('Arroz de Marisco', 'Lula'),
('Arroz de Marisco', 'Polvo'),
('Salada Grega', 'Pepino'),
('Salada Grega', 'Tomate'),
('Salada Grega', 'Cebola'),
('Salada Grega', 'Azeitona'),
('Batatas Doce Fritas', 'Batata'),
('Arroz Integral', 'Arroz'),
('Copo de Limonada', 'Limão'),
('Copo de Limonada', 'Açúcar'),
('Copo de Limonada', 'Gelo'),
('Copo de Vinho Branco', 'Vinho'),
('Copo de Gin Tónico', 'Gin'),
('Copo de Gin Tónico', 'Tónico'),
('Copo de Gin Tónico', 'Limão');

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
('Copo de Cerveja', 250),
('Wrap de Frango', 700),
('Pizza Margherita', 900),
('Tacos de Carne', 800),
('Sushi Misto', 1500),
('Pasta Carbonara', 950),
('Bolo de Chocolate', 400),
('Gelado de Baunilha', 300),
('Fruta da Época', 250),
('Café Expresso', 100),
('Chá Verde', 150),
('Hot Dog', 500),
('Sanduíche de Atum', 600),
('Ceviche de Camarão', 1200),
('Polvo à Lagareiro', 1600),
('Arroz de Marisco', 1400),
('Salada Grega', 700),
('Batatas Doce Fritas', 350),
('Arroz Integral', 300),
('Copo de Limonada', 250),
('Copo de Vinho Branco', 350),
('Copo de Gin Tónico', 400),
('Salada Mista', 600),
('Salada Caesar', 750),
('Copo de Vinho Tinto', 350),
('Copo de Sumo Natural', 300);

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
('Copo de Cerveja', 'Gelo'),
('Wrap de Frango', 'Frango'),
('Wrap de Frango', 'Alface'),
('Wrap de Frango', 'Tomate'),
('Pizza Margherita', 'Tomate'),
('Pizza Margherita', 'Queijo'),
('Tacos de Carne', 'Bife de Vaca'),
('Tacos de Carne', 'Pimento'),
('Sushi Misto', 'Salmão'),
('Sushi Misto', 'Atum'),
('Pasta Carbonara', 'Ovo'),
('Pasta Carbonara', 'Bacon'),
('Bolo de Chocolate', 'Chocolate'),
('Bolo de Chocolate', 'Farinha'),
('Gelado de Baunilha', 'Leite'),
('Gelado de Baunilha', 'Açúcar'),
('Fruta da Época', 'Morango'),
('Fruta da Época', 'Banana'),
('Café Expresso', 'Café'),
('Chá Verde', 'Chá'),
('Hot Dog', 'Salsicha'),
('Hot Dog', 'Pão'),
('Sanduíche de Atum', 'Atum'),
('Sanduíche de Atum', 'Pão'),
('Ceviche de Camarão', 'Camarão'),
('Ceviche de Camarão', 'Limão'),
('Polvo à Lagareiro', 'Polvo'),
('Polvo à Lagareiro', 'Batata'),
('Arroz de Marisco', 'Arroz'),
('Arroz de Marisco', 'Camarão'),
('Salada Grega', 'Pepino'),
('Salada Grega', 'Tomate'),
('Batatas Doce Fritas', 'Batata'),
('Arroz Integral', 'Arroz'),
('Copo de Limonada', 'Limão'),
('Copo de Limonada', 'Gelo'),
('Copo de Vinho Branco', 'Vinho'),
('Copo de Gin Tónico', 'Gin'),
('Copo de Gin Tónico', 'Limão'),
('Salada Mista', 'Alface'),
('Salada Mista', 'Tomate'),
('Salada Mista', 'Cebola'),
('Salada Caesar', 'Alface'),
('Salada Caesar', 'Frango'),
('Salada Caesar', 'Queijo'),
('Copo de Vinho Tinto', 'Vinho'),
('Copo de Sumo Natural', 'Limão');

-- =============================================================
-- OPÇÕES DE MENU
-- =============================================================
INSERT INTO `opcoes_menu` (`prato_principal_nome`, `preco`) VALUES
('Hambúrguer Clássico', 1500),
('Hambúrguer Cheese', 1600),
('Hambúrguer Bacon', 1700),
('Wrap de Frango', 1300),
('Pizza Margherita', 1500),
('Tacos de Carne', 1400),
('Sushi Misto', 2000),
('Pasta Carbonara', 1600),
('Hot Dog', 1000),
('Sanduíche de Atum', 1100),
('Ceviche de Camarão', 1800),
('Polvo à Lagareiro', 2200),
('Arroz de Marisco', 2000);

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
('Hambúrguer Bacon', 'Batatas Assadas'),
('Wrap de Frango', 'Batatas Fritas'),
('Wrap de Frango', 'Salada Mista'),
('Pizza Margherita', 'Arroz Branco'),
('Pizza Margherita', 'Salada Caesar'),
('Tacos de Carne', 'Batatas Assadas'),
('Tacos de Carne', 'Arroz de Tomate'),
('Sushi Misto', 'Arroz Integral'),
('Sushi Misto', 'Salada Grega'),
('Pasta Carbonara', 'Batatas Fritas'),
('Pasta Carbonara', 'Arroz Branco'),
('Hot Dog', 'Batatas Doce Fritas'),
('Hot Dog', 'Batatas Assadas'),
('Sanduíche de Atum', 'Salada Mista'),
('Sanduíche de Atum', 'Batatas Fritas'),
('Ceviche de Camarão', 'Arroz Branco'),
('Ceviche de Camarão', 'Salada Grega'),
('Polvo à Lagareiro', 'Batatas Assadas'),
('Polvo à Lagareiro', 'Arroz Integral'),
('Arroz de Marisco', 'Salada Mista'),
('Arroz de Marisco', 'Batatas Fritas');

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
('Hambúrguer Bacon', 'Copo de Cerveja'),
('Wrap de Frango', 'Copo de Limonada'),
('Wrap de Frango', 'Copo de Água'),
('Pizza Margherita', 'Copo de Coca-Cola'),
('Pizza Margherita', 'Copo de Vinho Tinto'),
('Tacos de Carne', 'Copo de Cerveja'),
('Tacos de Carne', 'Copo de Água'),
('Sushi Misto', 'Chá Verde'),
('Sushi Misto', 'Copo de Água'),
('Pasta Carbonara', 'Copo de Vinho Branco'),
('Pasta Carbonara', 'Copo de Coca-Cola'),
('Hot Dog', 'Copo de Coca-Cola'),
('Hot Dog', 'Copo de Limonada'),
('Sanduíche de Atum', 'Copo de Água'),
('Sanduíche de Atum', 'Copo de Sumo Natural'),
('Ceviche de Camarão', 'Copo de Limonada'),
('Ceviche de Camarão', 'Copo de Gin Tónico'),
('Polvo à Lagareiro', 'Copo de Vinho Tinto'),
('Polvo à Lagareiro', 'Copo de Água'),
('Arroz de Marisco', 'Copo de Vinho Branco'),
('Arroz de Marisco', 'Copo de Cerveja');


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
('Entrega', 'Entrega', 'Entrega', 2),
('Preparar azeitona', 'Preparação Saladas', 'Azeitona', 3),
('Preparar pepino', 'Preparação Saladas', 'Pepino', 4),
('Preparar cenoura', 'Preparação Saladas', 'Cenoura', 4),
('Preparar abacate', 'Preparação Saladas', 'Abacate', 5),
('Derreter manteiga', 'Cozinha Principal', 'Manteiga', 3),
('Aquecer leite', 'Cozinha Secundária', 'Leite', 4),
('Misturar farinha', 'Padaria', 'Farinha', 5),
('Adicionar açúcar', 'Sobremesas', 'Açúcar', 2),
('Derreter chocolate', 'Sobremesas', 'Chocolate', 6),
('Cortar morango', 'Preparação Saladas', 'Morango', 3),
('Fatiar banana', 'Preparação Saladas', 'Banana', 3),
('Descascar maçã', 'Preparação Saladas', 'Maçã', 4),
('Cortar pêra', 'Preparação Saladas', 'Pêra', 3),
('Selecionar uva', 'Preparação Saladas', 'Uva', 2),
('Grelhar salsicha', 'Grelhados', 'Salsicha', 8),
('Preparar atum', 'Cozinha Principal', 'Atum', 7),
('Cozinhar camarão', 'Cozinha Principal', 'Camarão', 10),
('Preparar polvo', 'Cozinha Principal', 'Polvo', 15),
('Fritar lula', 'Frituras', 'Lula', 8),
('Temperar azeite', 'Montagem Pedidos', 'Azeite', 2),
('Misturar vinagre', 'Montagem Pedidos', 'Vinagre', 2),
('Adicionar sal', 'Montagem Pedidos', 'Sal', 1),
('Moer pimenta', 'Montagem Pedidos', 'Pimenta', 1),
('Picar alho', 'Preparação Saladas', 'Alho', 3),
('Cortar cebolinho', 'Preparação Saladas', 'Cebolinho', 2),
('Adicionar manjericão', 'Montagem Pedidos', 'Manjericão', 1),
('Polvilhar orégãos', 'Montagem Pedidos', 'Orégãos', 1),
('Adicionar molho de soja', 'Montagem Pedidos', 'Molho de Soja', 2),
('Aplicar molho barbecue', 'Montagem Pedidos', 'Molho Barbecue', 2),
('Preparar chá', 'Bebidas', 'Chá', 3),
('Tirar café', 'Bebidas', 'Café', 2),
('Servir vinho', 'Bebidas', 'Vinho', 2),
('Servir gin', 'Bebidas', 'Gin', 2),
('Adicionar tónico', 'Bebidas', 'Tónico', 1);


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
(3, 12);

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
(12, 'Copo de Cerveja', 1, 250);
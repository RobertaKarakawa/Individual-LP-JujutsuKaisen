CREATE DATABASE IF NOT EXISTS jujutsu_academy;
USE jujutsu_academy;

CREATE TABLE IF NOT EXISTS jogador (
    id_jogador INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(80) NOT NULL
);

CREATE TABLE IF NOT EXISTS tecnica_amaldicoada (
    id_tecnica INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(80) NOT NULL UNIQUE,
    descricao VARCHAR(255) NOT NULL,
    poder INT NOT NULL
);

CREATE TABLE IF NOT EXISTS feiticeiro (
    id_feiticeiro INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(80) NOT NULL,
    idade INT NOT NULL,
    grau VARCHAR(30) NOT NULL,
    energia_amaldicoada DOUBLE NOT NULL,
    id_tecnica INT NULL,
    id_jogador INT NULL,
    adversario BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (id_tecnica) REFERENCES tecnica_amaldicoada(id_tecnica),
    FOREIGN KEY (id_jogador) REFERENCES jogador(id_jogador)
);

INSERT IGNORE INTO tecnica_amaldicoada (nome, descricao, poder) VALUES
('Punho Divergente', 'Impacto físico seguido por energia amaldiçoada.', 25),
('Dez Sombras', 'Técnica de invocação e controle de shikigamis.', 35),
('Ilimitado', 'Manipulação do espaço através da energia amaldiçoada.', 50),
('Manipulação de Sangue', 'Controle e manipulação do próprio sangue.', 32),
('Construção', 'Criação de objetos a partir de energia amaldiçoada.', 28),
('Restrição Celestial', 'Capacidade física extraordinária em troca da ausência de energia amaldiçoada.', 45),
('Boogie Woogie', 'Troca a posição de alvos ao bater palmas, desde que possuam energia amaldiçoada.', 38),
('Copiar', 'Permite reproduzir técnicas amaldiçoadas de outros feiticeiros.', 48),
('Manipulação de Espíritos Amaldiçoados', 'Permite controlar espíritos amaldiçoados absorvidos.', 46),
('Transfiguração Ociosa', 'Altera a forma da alma e, consequentemente, do corpo.', 49),
('Técnica da Proporção', 'Cria um ponto fraco ao dividir o alvo na proporção de sete para três.', 34),
('Fala Amaldiçoada', 'Utiliza comandos verbais reforçados por energia amaldiçoada.', 40),
('Transplante de Cérebro', 'Permite transferir o cérebro para assumir outro corpo e suas possibilidades.', 47);

-- Personagens fixos disponíveis para os confrontos.
INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, adversario)
SELECT 'Megumi Fushiguro', 16, 'Comum', 75, id_tecnica, TRUE
FROM tecnica_amaldicoada WHERE nome = 'Dez Sombras'
AND NOT EXISTS (SELECT 1 FROM feiticeiro WHERE nome = 'Megumi Fushiguro');

INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, adversario)
SELECT 'Satoru Gojo', 28, 'Especial', 100, id_tecnica, TRUE
FROM tecnica_amaldicoada WHERE nome = 'Ilimitado'
AND NOT EXISTS (SELECT 1 FROM feiticeiro WHERE nome = 'Satoru Gojo');

INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, adversario)
SELECT 'Maki Zenin', 16, 'Especial', 0, id_tecnica, TRUE
FROM tecnica_amaldicoada WHERE nome = 'Restrição Celestial'
AND NOT EXISTS (SELECT 1 FROM feiticeiro WHERE nome = 'Maki Zenin');

INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, adversario)
SELECT 'Choso', 150, 'Especial', 85, id_tecnica, TRUE
FROM tecnica_amaldicoada WHERE nome = 'Manipulação de Sangue'
AND NOT EXISTS (SELECT 1 FROM feiticeiro WHERE nome = 'Choso');

INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, adversario)
SELECT 'Aoi Todo', 18, 'Comum', 70, id_tecnica, TRUE
FROM tecnica_amaldicoada WHERE nome = 'Boogie Woogie'
AND NOT EXISTS (SELECT 1 FROM feiticeiro WHERE nome = 'Aoi Todo');

INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, adversario)
SELECT 'Yuta Okkotsu', 17, 'Especial', 85, id_tecnica, TRUE
FROM tecnica_amaldicoada WHERE nome = 'Copiar'
AND NOT EXISTS (SELECT 1 FROM feiticeiro WHERE nome = 'Yuta Okkotsu');

INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, adversario)
SELECT 'Suguru Geto', 27, 'Especial', 85, id_tecnica, TRUE
FROM tecnica_amaldicoada WHERE nome = 'Manipulação de Espíritos Amaldiçoados'
AND NOT EXISTS (SELECT 1 FROM feiticeiro WHERE nome = 'Suguru Geto');

INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, adversario)
SELECT 'Mahito', 18, 'Especial', 85, id_tecnica, TRUE
FROM tecnica_amaldicoada WHERE nome = 'Transfiguração Ociosa'
AND NOT EXISTS (SELECT 1 FROM feiticeiro WHERE nome = 'Mahito');

INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, adversario)
SELECT 'Kento Nanami', 27, 'Comum', 85, id_tecnica, TRUE
FROM tecnica_amaldicoada WHERE nome = 'Técnica da Proporção'
AND NOT EXISTS (SELECT 1 FROM feiticeiro WHERE nome = 'Kento Nanami');

INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, adversario)
SELECT 'Toge Inumaki', 17, 'Comum', 70, id_tecnica, TRUE
FROM tecnica_amaldicoada WHERE nome = 'Fala Amaldiçoada'
AND NOT EXISTS (SELECT 1 FROM feiticeiro WHERE nome = 'Toge Inumaki');

INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, adversario)
SELECT 'Kenjaku', 1000, 'Especial', 85, id_tecnica, TRUE
FROM tecnica_amaldicoada WHERE nome = 'Transplante de Cérebro'
AND NOT EXISTS (SELECT 1 FROM feiticeiro WHERE nome = 'Kenjaku');

INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, adversario)
SELECT 'Yuji Itadori', 15, 'Comum', 70, id_tecnica, TRUE
FROM tecnica_amaldicoada WHERE nome = 'Punho Divergente'
AND NOT EXISTS (SELECT 1 FROM feiticeiro WHERE nome = 'Yuji Itadori');

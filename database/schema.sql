-- LifeHub: estrutura do banco de dados (MySQL)

CREATE DATABASE IF NOT EXISTS lifehub DEFAULT CHARACTER SET utf8mb4;
USE lifehub;

-- 1. Usuários
CREATE TABLE usuarios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(30) NOT NULL
);

-- 2. Tarefas (cada tarefa pertence a um usuário)
-- "Atrasada" não é um status: é calculada pelo prazo na consulta.
CREATE TABLE tarefas (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(100) NOT NULL,
    descricao VARCHAR(500),
    prazo DATE,
    prioridade ENUM('BAIXA', 'MEDIA', 'ALTA') NOT NULL DEFAULT 'MEDIA',
    status ENUM('PENDENTE', 'EM_ANDAMENTO', 'CONCLUIDO') NOT NULL DEFAULT 'PENDENTE',
    data_conclusao DATE,
    usuario_id INT NOT NULL,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);

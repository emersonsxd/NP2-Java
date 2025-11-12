-- Script SQL para criar o banco de dados e a tabela de professores

-- Cria o banco de dados se não existir
CREATE DATABASE IF NOT EXISTS np1_db;

-- Usa o banco de dados
USE np1_db;

-- Cria a tabela de professores
CREATE TABLE IF NOT EXISTS professores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cd_professor VARCHAR(50) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    data_atualizacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Índice para busca rápida por código do professor
CREATE INDEX idx_cd_professor ON professores(cd_professor);







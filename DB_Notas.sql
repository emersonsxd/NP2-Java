-- Configuração essencial do MySQL para o sistema de notas

ALTER USER 'root'@'localhost' IDENTIFIED WITH mysql_native_password BY '12345';
FLUSH PRIVILEGES;

CREATE DATABASE IF NOT EXISTS DB_Notas;
USE DB_Notas;

CREATE TABLE IF NOT EXISTS TB_Alunos (
    id_Aluno INT(10) NOT NULL AUTO_INCREMENT,
    nome_Aluno VARCHAR(100) NOT NULL,
    np1_Aluno DECIMAL(4,2) DEFAULT NULL,
    np2_Aluno DECIMAL(4,2) DEFAULT NULL,
    exame_Aluno DECIMAL(4,2) DEFAULT NULL,
    media_Aluno DECIMAL(4,2) DEFAULT NULL,
    PRIMARY KEY (id_Aluno)
);

CREATE TABLE IF NOT EXISTS TB_Professor (
    id_professor INT(2) NOT NULL AUTO_INCREMENT,
    nome_professor VARCHAR(100) NOT NULL,
    senha_professor VARCHAR(8) NOT NULL,
    PRIMARY KEY (id_professor)
);

INSERT INTO TB_Professor (nome_professor, senha_professor) 
VALUES ('Paulo', '123456')
ON DUPLICATE KEY UPDATE nome_professor = nome_professor;

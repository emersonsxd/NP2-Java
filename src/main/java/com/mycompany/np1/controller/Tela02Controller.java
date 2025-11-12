package com.mycompany.np1.controller;

import com.mycompany.np1.dao.AlunoDAO;
import com.mycompany.np1.model.Aluno;

public class Tela02Controller {
    
    private AlunoDAO alunoDAO;
    
    public Tela02Controller() {
        this.alunoDAO = new AlunoDAO();
    }
    
    public Double calcularMedia(Double np1, Double np2) {
        if (np1 == null || np2 == null) {
            return null;
        }
        return (np1 + np2) / 2.0;
    }
    
    public String salvarNotas(String nomeAluno, String np1Str, String np2Str) {
        // Validações básicas
        if (nomeAluno == null || nomeAluno.trim().isEmpty()) {
            return "Por favor, informe o nome do aluno";
        }
        
        if (np1Str == null || np1Str.trim().isEmpty()) {
            return "Por favor, informe a nota NP1";
        }
        
        // Converte NP1 para Double
        Double np1;
        try {
            np1 = Double.parseDouble(np1Str);
        } catch (NumberFormatException e) {
            return "A nota NP1 deve ser um número válido";
        }
        
        // Valida intervalo da NP1 (0 a 10)
        if (np1 < 0 || np1 > 10) {
            return "A nota NP1 deve estar entre 0 e 10";
        }
        
        // Verifica se NP2 foi informada
        boolean np2Informada = (np2Str != null && !np2Str.trim().isEmpty());
        Double np2 = null;
        
        if (np2Informada) {
            // Converte NP2 para Double
            try {
                np2 = Double.parseDouble(np2Str);
            } catch (NumberFormatException e) {
                return "A nota NP2 deve ser um número válido";
            }
            
            // Valida intervalo da NP2 (0 a 10)
            if (np2 < 0 || np2 > 10) {
                return "A nota NP2 deve estar entre 0 e 10";
            }
            
            // Verifica se o aluno já existe e tem NP1
            Aluno alunoExistente = alunoDAO.buscarPorNome(nomeAluno);
            if (alunoExistente != null) {
                // Aluno existe - verifica se tem NP1
                if (alunoExistente.getNp1Aluno() == null) {
                    return "Não é possível salvar NP2. O aluno precisa ter NP1 cadastrada primeiro.";
                }
                // Aluno tem NP1 - atualiza apenas NP2
                boolean sucesso = alunoDAO.atualizarNP2(nomeAluno, np2);
                if (sucesso) {
                    return null; // Atualizado com sucesso
                } else {
                    return "Erro ao atualizar NP2. Verifique a conexão com o banco de dados.";
                }
            } else {
                // Aluno não existe - não pode salvar NP2 sem NP1
                return "Não é possível salvar NP2 para um aluno novo. Salve apenas NP1 primeiro.";
            }
        } else {
            // NP2 não informada - salva apenas NP1
            // Verifica se aluno já existe
            Aluno alunoExistente = alunoDAO.buscarPorNome(nomeAluno);
            if (alunoExistente != null) {
                // Aluno existe - atualiza NP1
                Aluno aluno = new Aluno();
                aluno.setIdAluno(alunoExistente.getIdAluno());
                aluno.setNomeAluno(nomeAluno);
                aluno.setNp1Aluno(np1);
                aluno.setNp2Aluno(alunoExistente.getNp2Aluno());
                aluno.setExameAluno(alunoExistente.getExameAluno());
                
                boolean sucesso = alunoDAO.atualizar(aluno);
                if (sucesso) {
                    return null; // Atualizado com sucesso
                } else {
                    return "Erro ao atualizar NP1. Verifique a conexão com o banco de dados.";
                }
            } else {
                // Aluno não existe - salva apenas NP1
                boolean sucesso = alunoDAO.salvarNP1(nomeAluno, np1);
                if (sucesso) {
                    return null; // Salvo com sucesso
                } else {
                    return "Erro ao salvar NP1. Verifique a conexão com o banco de dados.";
                }
            }
        }
    }

    public String deletarNotasAluno(String nomeAluno) {
        if (nomeAluno == null || nomeAluno.trim().isEmpty()) {
            return "Por favor, informe o nome do aluno";
        }
        boolean sucesso = alunoDAO.deleteByNome(nomeAluno);
        if (sucesso) {
            return null;
        } else {
            return "Erro ao excluir notas do aluno. Verifique a conexão com o banco de dados.";
        }
    }
}




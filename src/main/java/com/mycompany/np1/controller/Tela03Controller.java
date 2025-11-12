package com.mycompany.np1.controller;

public class Tela03Controller {
    
    private ProfessorController professorController;
    
    public Tela03Controller() {
        this.professorController = new ProfessorController();
    }
    
    public String salvarProfessor(String cdProfessor, String senha) {
        if (cdProfessor == null || cdProfessor.trim().isEmpty()) {
            return "Por favor, informe o CD.Professor";
        }
        
        if (senha == null || senha.trim().isEmpty()) {
            return "Por favor, informe a senha";
        }
        
        boolean sucesso = professorController.registrarProfessor(cdProfessor, senha);
        
        if (sucesso) {
            return null;
        } else {
            return "Erro ao salvar professor. Verifique a conexão com o banco de dados.";
        }
    }
}


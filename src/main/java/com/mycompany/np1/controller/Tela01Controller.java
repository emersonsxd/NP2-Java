package com.mycompany.np1.controller;

public class Tela01Controller {
    
    private ProfessorController professorController;
    
    public Tela01Controller() {
        this.professorController = new ProfessorController();
    }
    
    public String realizarLogin(String cdProfessor, String senha) {
        if (cdProfessor == null || cdProfessor.trim().isEmpty()) {
            return "Por favor, informe o CD.Prof";
        }
        
        if (senha == null || senha.trim().isEmpty()) {
            return "Por favor, informe a senha";
        }
        
        boolean autenticado = professorController.autenticar(cdProfessor, senha);
        
        if (autenticado) {
            return null;
        } else {
            return "Senha inválida ou professor não encontrado";
        }
    }
}


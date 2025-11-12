package com.mycompany.np1.controller;

import com.mycompany.np1.dao.ProfessorDAO;
import com.mycompany.np1.model.Professor;

/**
 * Classe Controller para gerenciar operações relacionadas a Professor
 * @author emers
 */
public class ProfessorController {
    
    private ProfessorDAO professorDAO;
    
    public ProfessorController() {
        this.professorDAO = new ProfessorDAO();
    }
    
    /**
     * Registra um novo professor ou atualiza a senha se já existir
     * @param cdProfessor - código do professor
     * @param senha - senha do professor
     * @return true se foi salvo/atualizado com sucesso
     */
    public boolean registrarProfessor(String cdProfessor, String senha) {
        if (cdProfessor == null || cdProfessor.trim().isEmpty()) {
            return false;
        }
        
        if (senha == null || senha.trim().isEmpty()) {
            return false;
        }
        
        // Verifica se o professor já existe
        if (professorDAO.existeProfessor(cdProfessor)) {
            // Atualiza apenas a senha
            return professorDAO.atualizarSenha(cdProfessor, senha);
        } else {
            // Cria novo professor
            Professor professor = new Professor(cdProfessor, senha);
            return professorDAO.salvar(professor);
        }
    }
    
    /**
     * Autentica um professor verificando código e senha
     * @param cdProfessor - código do professor
     * @param senha - senha do professor
     * @return true se a autenticação foi bem-sucedida
     */
    public boolean autenticar(String cdProfessor, String senha) {
        if (cdProfessor == null || cdProfessor.trim().isEmpty()) {
            return false;
        }
        
        if (senha == null || senha.trim().isEmpty()) {
            return false;
        }
        
        return professorDAO.verificarSenha(cdProfessor, senha);
    }
    
    /**
     * Busca um professor pelo código
     * @param cdProfessor - código do professor
     * @return Professor encontrado ou null
     */
    public Professor buscarProfessor(String cdProfessor) {
        if (cdProfessor == null || cdProfessor.trim().isEmpty()) {
            return null;
        }
        
        return professorDAO.buscarPorCdProfessor(cdProfessor);
    }
}







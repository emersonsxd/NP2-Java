package com.mycompany.np1.model;

public class Professor {
    
    private int id;
    private String cdProfessor;
    private String senha;
    
    public Professor() {
    }
    
    public Professor(String cdProfessor, String senha) {
        this.cdProfessor = cdProfessor;
        this.senha = senha;
    }
    
    public Professor(int id, String cdProfessor, String senha) {
        this.id = id;
        this.cdProfessor = cdProfessor;
        this.senha = senha;
    }
    
    // Getters e Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getCdProfessor() {
        return cdProfessor;
    }
    
    public void setCdProfessor(String cdProfessor) {
        this.cdProfessor = cdProfessor;
    }
    
    public String getSenha() {
        return senha;
    }
    
    public void setSenha(String senha) {
        this.senha = senha;
    }
    
    @Override
    public String toString() {
        return "Professor{" + "id=" + id + ", cdProfessor=" + cdProfessor + ", senha=" + senha + '}';
    }
}






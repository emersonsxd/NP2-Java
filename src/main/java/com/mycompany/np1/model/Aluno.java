package com.mycompany.np1.model;

public class Aluno {
    
    private int idAluno;
    private String nomeAluno;
    private Double np1Aluno;
    private Double np2Aluno;
    private Double exameAluno;
    private Double mediaAluno;
    
    public Aluno() {
    }
    
    public Aluno(String nomeAluno, Double np1Aluno, Double np2Aluno) {
        this.nomeAluno = nomeAluno;
        this.np1Aluno = np1Aluno;
        this.np2Aluno = np2Aluno;
        // Calcula a média automaticamente
        this.mediaAluno = calcularMedia();
    }
    
    public Aluno(int idAluno, String nomeAluno, Double np1Aluno, Double np2Aluno, Double exameAluno, Double mediaAluno) {
        this.idAluno = idAluno;
        this.nomeAluno = nomeAluno;
        this.np1Aluno = np1Aluno;
        this.np2Aluno = np2Aluno;
        this.exameAluno = exameAluno;
        this.mediaAluno = mediaAluno;
    }
    
    /**
     * Calcula a média como (NP1 + NP2) / 2
     * @return média calculada
     */
    public Double calcularMedia() {
        if (np1Aluno != null && np2Aluno != null) {
            return (np1Aluno + np2Aluno) / 2.0;
        }
        return null;
    }
    
    // Getters e Setters
    public int getIdAluno() {
        return idAluno;
    }
    
    public void setIdAluno(int idAluno) {
        this.idAluno = idAluno;
    }
    
    public String getNomeAluno() {
        return nomeAluno;
    }
    
    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }
    
    public Double getNp1Aluno() {
        return np1Aluno;
    }
    
    public void setNp1Aluno(Double np1Aluno) {
        this.np1Aluno = np1Aluno;
        // Recalcula a média quando NP1 é alterado
        if (np2Aluno != null) {
            this.mediaAluno = calcularMedia();
        }
    }
    
    public Double getNp2Aluno() {
        return np2Aluno;
    }
    
    public void setNp2Aluno(Double np2Aluno) {
        this.np2Aluno = np2Aluno;
        // Recalcula a média quando NP2 é alterado
        if (np1Aluno != null) {
            this.mediaAluno = calcularMedia();
        }
    }
    
    public Double getExameAluno() {
        return exameAluno;
    }
    
    public void setExameAluno(Double exameAluno) {
        this.exameAluno = exameAluno;
    }
    
    public Double getMediaAluno() {
        return mediaAluno;
    }
    
    public void setMediaAluno(Double mediaAluno) {
        this.mediaAluno = mediaAluno;
    }
    
    @Override
    public String toString() {
        return "Aluno{" + "idAluno=" + idAluno + ", nomeAluno=" + nomeAluno + 
               ", np1Aluno=" + np1Aluno + ", np2Aluno=" + np2Aluno + 
               ", exameAluno=" + exameAluno + ", mediaAluno=" + mediaAluno + '}';
    }
}





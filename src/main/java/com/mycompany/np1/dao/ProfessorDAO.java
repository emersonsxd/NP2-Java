package com.mycompany.np1.dao;

import com.mycompany.np1.model.Professor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProfessorDAO {
    
    public boolean salvar(Professor professor) {
        String sql = "INSERT INTO professores (cd_professor, senha) VALUES (?, ?)";
        
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, professor.getCdProfessor());
            stmt.setString(2, professor.getSenha());
            
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao salvar professor: " + e.getMessage());
            return false;
        }
    }
    
    public boolean atualizarSenha(String cdProfessor, String novaSenha) {
        String sql = "UPDATE professores SET senha = ? WHERE cd_professor = ?";
        
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, novaSenha);
            stmt.setString(2, cdProfessor);
            
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar senha: " + e.getMessage());
            return false;
        }
    }
    
    public Professor buscarPorCdProfessor(String cdProfessor) {
        String sql = "SELECT * FROM professores WHERE cd_professor = ?";
        Professor professor = null;
        
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cdProfessor);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                professor = new Professor();
                professor.setId(rs.getInt("id"));
                professor.setCdProfessor(rs.getString("cd_professor"));
                professor.setSenha(rs.getString("senha"));
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar professor: " + e.getMessage());
        }
        
        return professor;
    }
    
    public boolean verificarSenha(String cdProfessor, String senha) {
        String sql = "SELECT senha FROM professores WHERE cd_professor = ?";
        
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cdProfessor);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                String senhaBanco = rs.getString("senha");
                return senha.equals(senhaBanco);
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao verificar senha: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean existeProfessor(String cdProfessor) {
        String sql = "SELECT COUNT(*) FROM professores WHERE cd_professor = ?";
        
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cdProfessor);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao verificar existência do professor: " + e.getMessage());
        }
        
        return false;
    }
}






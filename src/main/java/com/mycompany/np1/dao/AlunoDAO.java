package com.mycompany.np1.dao;

import com.mycompany.np1.model.Aluno;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AlunoDAO {
    
    public boolean salvar(Aluno aluno) {
        Double media = aluno.calcularMedia();
        aluno.setMediaAluno(media);
        
        String sql = "INSERT INTO TB_Alunos (nome_Aluno, np1_Aluno, np2_Aluno, exame_Aluno, media_Aluno) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, aluno.getNomeAluno());
            
            if (aluno.getNp1Aluno() != null) {
                stmt.setDouble(2, aluno.getNp1Aluno());
            } else {
                stmt.setNull(2, java.sql.Types.DECIMAL);
            }
            
            if (aluno.getNp2Aluno() != null) {
                stmt.setDouble(3, aluno.getNp2Aluno());
            } else {
                stmt.setNull(3, java.sql.Types.DECIMAL);
            }
            
            if (aluno.getExameAluno() != null) {
                stmt.setDouble(4, aluno.getExameAluno());
            } else {
                stmt.setNull(4, java.sql.Types.DECIMAL);
            }
            
            if (media != null) {
                stmt.setDouble(5, media);
            } else {
                stmt.setNull(5, java.sql.Types.DECIMAL);
            }
            
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao salvar aluno: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean salvarNP1(String nomeAluno, Double np1) {
        String sql = "INSERT INTO TB_Alunos (nome_Aluno, np1_Aluno) VALUES (?, ?)";
        
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nomeAluno);
            stmt.setDouble(2, np1);
            
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao salvar NP1: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean atualizarNP2(String nomeAluno, Double np2) {
        Aluno aluno = buscarPorNome(nomeAluno);
        if (aluno == null) {
            System.err.println("Aluno não encontrado: " + nomeAluno);
            return false;
        }
        
        if (aluno.getNp1Aluno() == null) {
            System.err.println("Aluno não possui NP1. Não é possível salvar NP2.");
            return false;
        }
        
        Double media = (aluno.getNp1Aluno() + np2) / 2.0;
        
        String sql = "UPDATE TB_Alunos SET np2_Aluno = ?, media_Aluno = ? WHERE nome_Aluno = ?";
        
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDouble(1, np2);
            stmt.setDouble(2, media);
            stmt.setString(3, nomeAluno);
            
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar NP2: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean atualizar(Aluno aluno) {
        Double media = aluno.calcularMedia();
        aluno.setMediaAluno(media);
        
        String sql = "UPDATE TB_Alunos SET nome_Aluno = ?, np1_Aluno = ?, np2_Aluno = ?, exame_Aluno = ?, media_Aluno = ? WHERE id_Aluno = ?";
        
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, aluno.getNomeAluno());
            
            if (aluno.getNp1Aluno() != null) {
                stmt.setDouble(2, aluno.getNp1Aluno());
            } else {
                stmt.setNull(2, java.sql.Types.DECIMAL);
            }
            
            if (aluno.getNp2Aluno() != null) {
                stmt.setDouble(3, aluno.getNp2Aluno());
            } else {
                stmt.setNull(3, java.sql.Types.DECIMAL);
            }
            
            if (aluno.getExameAluno() != null) {
                stmt.setDouble(4, aluno.getExameAluno());
            } else {
                stmt.setNull(4, java.sql.Types.DECIMAL);
            }
            
            if (media != null) {
                stmt.setDouble(5, media);
            } else {
                stmt.setNull(5, java.sql.Types.DECIMAL);
            }
            
            stmt.setInt(6, aluno.getIdAluno());
            
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar aluno: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public Aluno buscarPorId(int idAluno) {
        String sql = "SELECT * FROM TB_Alunos WHERE id_Aluno = ?";
        Aluno aluno = null;
        
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idAluno);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                aluno = new Aluno();
                aluno.setIdAluno(rs.getInt("id_Aluno"));
                aluno.setNomeAluno(rs.getString("nome_Aluno"));
                aluno.setNp1Aluno(rs.getDouble("np1_Aluno"));
                aluno.setNp2Aluno(rs.getDouble("np2_Aluno"));
                aluno.setExameAluno(rs.getDouble("exame_Aluno"));
                aluno.setMediaAluno(rs.getDouble("media_Aluno"));
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar aluno: " + e.getMessage());
            e.printStackTrace();
        }
        
        return aluno;
    }
    
    public boolean existeAluno(String nomeAluno) {
        String sql = "SELECT COUNT(*) FROM TB_Alunos WHERE nome_Aluno = ?";
        
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nomeAluno);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao verificar existência do aluno: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    public Aluno buscarPorNome(String nomeAluno) {
        String sql = "SELECT * FROM TB_Alunos WHERE nome_Aluno = ?";
        Aluno aluno = null;
        
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nomeAluno);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                aluno = new Aluno();
                aluno.setIdAluno(rs.getInt("id_Aluno"));
                aluno.setNomeAluno(rs.getString("nome_Aluno"));
                
                Double np1 = rs.getDouble("np1_Aluno");
                if (!rs.wasNull()) {
                    aluno.setNp1Aluno(np1);
                }
                
                Double np2 = rs.getDouble("np2_Aluno");
                if (!rs.wasNull()) {
                    aluno.setNp2Aluno(np2);
                }
                
                Double exame = rs.getDouble("exame_Aluno");
                if (!rs.wasNull()) {
                    aluno.setExameAluno(exame);
                }
                
                Double media = rs.getDouble("media_Aluno");
                if (!rs.wasNull()) {
                    aluno.setMediaAluno(media);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar aluno por nome: " + e.getMessage());
            e.printStackTrace();
        }
        
        return aluno;
    }

    // Método para excluir as notas de um aluno pelo nome
    public boolean deleteByNome(String nomeAluno) {
        String sql = "DELETE FROM TB_Alunos WHERE nome_Aluno = ?";

        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nomeAluno);
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir notas do aluno: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public java.util.List<Aluno> buscarTodosAlunos() {
        java.util.List<Aluno> lista = new java.util.ArrayList<>();
        String sql = "SELECT * FROM TB_Alunos";
        try (Connection conn = ConexaoDAO.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Aluno aluno = new Aluno();
                aluno.setIdAluno(rs.getInt("id_Aluno"));
                aluno.setNomeAluno(rs.getString("nome_Aluno"));
                double np1 = rs.getDouble("np1_Aluno");
                if (!rs.wasNull()) aluno.setNp1Aluno(np1);
                double np2 = rs.getDouble("np2_Aluno");
                if (!rs.wasNull()) aluno.setNp2Aluno(np2);
                double exame = rs.getDouble("exame_Aluno");
                if (!rs.wasNull()) aluno.setExameAluno(exame);
                double media = rs.getDouble("media_Aluno");
                if (!rs.wasNull()) aluno.setMediaAluno(media);
                lista.add(aluno);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar todos os alunos: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }
}




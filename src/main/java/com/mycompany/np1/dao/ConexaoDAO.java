package com.mycompany.np1.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsável pela conexão com o banco de dados MySQL
 * @author emers
 */
public class ConexaoDAO {
    
    // Configurações de conexão
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/DB_Notas?useSSL=true&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String SENHA = "12345"; // Senha do MySQL root
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    
    private static Connection conexao = null;
    
    /**
     * Obtém uma conexão com o banco de dados
     * @return Connection - conexão com o banco
     * @throws SQLException se houver erro na conexão
     */
    public static Connection getConexao() throws SQLException {
        if (conexao == null || conexao.isClosed()) {
            try {
                Class.forName(DRIVER);
                conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
                System.out.println("Conexão com o banco de dados estabelecida com sucesso!");
            } catch (ClassNotFoundException e) {
                throw new SQLException("Driver MySQL não encontrado: " + e.getMessage());
            } catch (SQLException e) {
                throw new SQLException("Erro ao conectar com o banco de dados: " + e.getMessage());
            }
        }
        return conexao;
    }
    
    /**
     * Fecha a conexão com o banco de dados
     */
    public static void fecharConexao() {
        if (conexao != null) {
            try {
                conexao.close();
                System.out.println("Conexão com o banco de dados fechada.");
            } catch (SQLException e) {
                System.err.println("Erro ao fechar a conexão: " + e.getMessage());
            }
        }
    }
    
    /**
     * Testa a conexão com o banco de dados
     * @return true se a conexão foi estabelecida com sucesso
     */
    public static boolean testarConexao() {
        try {
            Connection conn = getConexao();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Erro ao testar conexão: " + e.getMessage());
            return false;
        }
    }
}



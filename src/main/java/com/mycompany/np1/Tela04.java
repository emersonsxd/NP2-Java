package com.mycompany.np1;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.mycompany.np1.dao.AlunoDAO;
import com.mycompany.np1.model.Aluno;
import java.util.Vector;
import java.util.List;

public class Tela04 extends javax.swing.JFrame {
    private JTable tabela;
    private DefaultTableModel modelo;
    private JButton botaoVoltar;
    private JScrollPane scrollPane;

    public Tela04() {
        initComponents();
        carregarTabelaAlunos();
    }

    private void initComponents() {
        setTitle("Tabela de Notas dos Alunos");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        modelo = new DefaultTableModel();
        modelo.setColumnIdentifiers(new String[]{
            "ID", "Nome", "NP1", "NP2", "Exame", "Média"
        });
        tabela = new JTable(modelo);
        scrollPane = new JScrollPane(tabela);
        botaoVoltar = new JButton("Voltar");

        botaoVoltar.addActionListener(e -> dispose());

        JPanel panelBotoes = new JPanel();
        panelBotoes.add(botaoVoltar);

        add(scrollPane, java.awt.BorderLayout.CENTER);
        add(panelBotoes, java.awt.BorderLayout.SOUTH);
    }

    private void carregarTabelaAlunos() {
        modelo.setRowCount(0);
        AlunoDAO dao = new AlunoDAO();
        List<Aluno> alunos = dao.buscarTodosAlunos();
        for (Aluno aluno : alunos) {
            Vector<Object> linha = new Vector<>();
            linha.add(aluno.getIdAluno());
            linha.add(aluno.getNomeAluno());
            linha.add(aluno.getNp1Aluno());
            linha.add(aluno.getNp2Aluno());
            linha.add(aluno.getExameAluno());
            linha.add(aluno.getMediaAluno());
            modelo.addRow(linha);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new Tela04().setVisible(true);
        });
    }
}

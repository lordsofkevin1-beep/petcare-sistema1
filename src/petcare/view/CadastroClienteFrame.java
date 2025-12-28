/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package petcare.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CadastroClienteFrame extends JFrame {
    
    private MainFrame mainFrame;
    private JTextField txtNome, txtCpf, txtTelefone;
    
    public CadastroClienteFrame(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        
        setTitle("PetCare > Cadastros > Novo Cliente");
        setSize(500, 400);
        setLocationRelativeTo(mainFrame);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
        
        JLabel lblTitulo = new JLabel("> Cadastros > Novo Cliente");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        add(lblTitulo, BorderLayout.NORTH);
        
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridBagLayout());
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        
        gbc.insets = new Insets(5, 0, 5, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lblNome = new JLabel("Nome:");
        lblNome.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(lblNome, gbc);
        
        gbc.gridy = 1;
        txtNome = criarCampoGrande();
        panelForm.add(txtNome, gbc);
        
        gbc.gridy = 2;
        JLabel lblCpf = new JLabel("CPF:");
        lblCpf.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(lblCpf, gbc);
        
        gbc.gridy = 3;
        txtCpf = criarCampoGrande();
        panelForm.add(txtCpf, gbc);
        
        gbc.gridy = 4;
        JLabel lblTelefone = new JLabel("Tel:");
        lblTelefone.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(lblTelefone, gbc);
        
        gbc.gridy = 5;
        txtTelefone = criarCampoGrande();
        panelForm.add(txtTelefone, gbc);
        
        add(panelForm, BorderLayout.CENTER);
        
        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);
        panelBotoes.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));
        
        JButton btnSalvar = new JButton("SALVAR");
        btnSalvar.setFont(new Font("Arial", Font.BOLD, 14));
        btnSalvar.setBackground(new Color(42, 157, 143));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setPreferredSize(new Dimension(120, 35));
        btnSalvar.setFocusPainted(false);
        
        JButton btnCancelar = new JButton("CANCELAR");
        btnCancelar.setFont(new Font("Arial", Font.PLAIN, 14));
        btnCancelar.setBackground(new Color(233, 236, 239));
        btnCancelar.setForeground(new Color(73, 80, 87));
        btnCancelar.setPreferredSize(new Dimension(120, 35));
        
        JButton btnLimpar = new JButton("LIMPAR");
        btnLimpar.setFont(new Font("Arial", Font.PLAIN, 14));
        btnLimpar.setBackground(new Color(233, 236, 239));
        btnLimpar.setForeground(new Color(73, 80, 87));
        btnLimpar.setPreferredSize(new Dimension(120, 35));
        
        panelBotoes.add(btnSalvar);
        panelBotoes.add(Box.createHorizontalStrut(10));
        panelBotoes.add(btnCancelar);
        panelBotoes.add(Box.createHorizontalStrut(10));
        panelBotoes.add(btnLimpar);
        
        add(panelBotoes, BorderLayout.SOUTH);
        
        btnSalvar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                salvarCliente();
            }
        });
        
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        btnLimpar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtNome.setText("");
                txtCpf.setText("");
                txtTelefone.setText("");
                txtNome.requestFocus();
            }
        });
        
        txtNome.requestFocus();
    }
    
    private JTextField criarCampoGrande() {
        JTextField campo = new JTextField(25);
        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(350, 35));
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(206, 212, 218), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        return campo;
    }
    
    private void salvarCliente() {
    String nome = txtNome.getText();
    String telefone = txtTelefone.getText();
    
    if (mainFrame != null) {
        mainFrame.salvarClienteNoBanco(nome, telefone);
    }
    dispose();
  }
}
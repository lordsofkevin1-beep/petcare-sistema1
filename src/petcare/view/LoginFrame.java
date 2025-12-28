/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package petcare.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import petcare.database.ConexaoDB;
import java.sql.*;

public class LoginFrame extends JFrame {
    
    public LoginFrame() {
        setTitle("PetCare - Login");
        setSize(700, 500); // LARGURA maior
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
        
        // ========== LOGO ==========
        JPanel panelLogo = new JPanel();
        panelLogo.setBackground(Color.WHITE);
        panelLogo.setPreferredSize(new Dimension(700, 100));
        
        JLabel lblLogo = new JLabel("PETCARE");
        lblLogo.setFont(new Font("Arial", Font.BOLD, 36));
        lblLogo.setForeground(new Color(42, 157, 143));
        
        panelLogo.add(lblLogo);
        add(panelLogo, BorderLayout.NORTH);
        
        // ========== FORMULÁRIO COM CAMPOS LARGOS ==========
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridBagLayout());
        panelForm.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        
        gbc.insets = new Insets(10, 50, 10, 50); // Margens laterais maiores
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Usuário
        JLabel lblUsuario = new JLabel("Usuário:");
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(lblUsuario, gbc);
        
        gbc.gridy = 1;
        JTextField txtUsuario = new JTextField();
        txtUsuario.setFont(new Font("Arial", Font.PLAIN, 14));
        txtUsuario.setBorder(BorderFactory.createLineBorder(new Color(206, 212, 218)));
        txtUsuario.setPreferredSize(new Dimension(500, 35)); // LARGURA: 500 pixels
        panelForm.add(txtUsuario, gbc);
        
        // Senha
        gbc.gridy = 2;
        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(lblSenha, gbc);
        
        gbc.gridy = 3;
        JPasswordField txtSenha = new JPasswordField();
        txtSenha.setFont(new Font("Arial", Font.PLAIN, 14));
        txtSenha.setBorder(BorderFactory.createLineBorder(new Color(206, 212, 218)));
        txtSenha.setPreferredSize(new Dimension(500, 35)); // LARGURA: 500 pixels
        panelForm.add(txtSenha, gbc);
        
        // Botões
        gbc.gridy = 4;
        gbc.insets = new Insets(20, 50, 10, 50);
        
        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);
        
        JButton btnEntrar = new JButton("ENTRAR");
        btnEntrar.setFont(new Font("Arial", Font.BOLD, 14));
        btnEntrar.setBackground(new Color(42, 157, 143));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setPreferredSize(new Dimension(150, 35));
        btnEntrar.setFocusPainted(false);
        
        JButton btnSair = new JButton("SAIR");
        btnSair.setFont(new Font("Arial", Font.PLAIN, 14));
        btnSair.setBackground(new Color(233, 236, 239));
        btnSair.setForeground(new Color(73, 80, 87));
        btnSair.setPreferredSize(new Dimension(150, 35));
        
        panelBotoes.add(btnEntrar);
        panelBotoes.add(Box.createHorizontalStrut(10));
        panelBotoes.add(btnSair);
        panelForm.add(panelBotoes, gbc);
        
        // Link Esqueci senha
        gbc.gridy = 5;
        gbc.insets = new Insets(10, 50, 20, 50);
        JLabel lblEsqueci = new JLabel("Esqueci a senha");
        lblEsqueci.setFont(new Font("Arial", Font.PLAIN, 12));
        lblEsqueci.setForeground(new Color(42, 157, 143));
        lblEsqueci.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelForm.add(lblEsqueci, gbc);
        
        add(panelForm, BorderLayout.CENTER);
        
        // ========== AÇÕES ==========
        
        // Botão ENTRAR
        btnEntrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String usuario = txtUsuario.getText();
                String senha = new String(txtSenha.getPassword());
                
                try {
                    Connection conn = ConexaoDB.getConexao();
                    if (conn != null) {
                        String sql = "SELECT * FROM usuarios WHERE login = ? AND senha = ?";
                        PreparedStatement stmt = conn.prepareStatement(sql);
                        stmt.setString(1, usuario);
                        stmt.setString(2, senha);
                        
                        ResultSet rs = stmt.executeQuery();
                        
                        if (rs.next()) {
                            new MainFrame().setVisible(true);
                            dispose();
                        } else {
                            JOptionPane.showMessageDialog(LoginFrame.this,
                                "Usuário ou senha incorretos!\n\nUse: admin / 1234",
                                "Erro de Login",
                                JOptionPane.ERROR_MESSAGE);
                        }
                        
                        stmt.close();
                        conn.close();
                    } else {
                        // Login simulado se banco falhar
                        if (usuario.equals("admin") && senha.equals("1234")) {
                            new MainFrame().setVisible(true);
                            dispose();
                        } else {
                            JOptionPane.showMessageDialog(LoginFrame.this,
                                "Usuário ou senha incorretos!\n\nUse: admin / 1234",
                                "Erro de Login",
                                JOptionPane.ERROR_MESSAGE);
                        }
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(LoginFrame.this,
                        "Erro: " + ex.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        // Botão SAIR
        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        
        // Link Esqueci senha
        lblEsqueci.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(LoginFrame.this,
                    "Contate o administrador.",
                    "Recuperar Senha",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        // Enter no campo de senha faz login
        txtSenha.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                btnEntrar.doClick();
            }
        });
        
        // Focar no campo usuário
        txtUsuario.requestFocus();
    }
}
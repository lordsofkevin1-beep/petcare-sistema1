/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package petcare.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AgendamentoConsultaFrame extends JFrame {
    
    private MainFrame mainFrame;
    private JComboBox<String> comboAnimal, comboHora;
    private JTextField txtData;
    private JTextArea txtSintomas;
    
    public AgendamentoConsultaFrame(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        
        setTitle("Agendar Consulta");
        setSize(500, 450);
        setLocationRelativeTo(mainFrame);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
        
        JPanel panelCabecalho = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelCabecalho.setBackground(new Color(42, 157, 143));
        panelCabecalho.setPreferredSize(new Dimension(500, 50));
        
        JLabel lblTitulo = new JLabel("  Nova Consulta");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);
        panelCabecalho.add(lblTitulo);
        add(panelCabecalho, BorderLayout.NORTH);
        
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridLayout(7, 2, 10, 15));
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        panelForm.add(new JLabel("Animal:"));
        String[] animais = {"Selecione...", "Rex", "Mia", "Bob", "Luna", "Thor"};
        comboAnimal = new JComboBox<>(animais);
        comboAnimal.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(comboAnimal);
        
        panelForm.add(new JLabel("Data:"));
        txtData = new JTextField("Ex: 15/05/2024");
        txtData.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(txtData);
        
        panelForm.add(new JLabel("Hora:"));
        String[] horas = {"08:00", "09:00", "10:00", "11:00", "14:00", "15:00", "16:00", "17:00"};
        comboHora = new JComboBox<>(horas);
        comboHora.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(comboHora);
        
        panelForm.add(new JLabel("Veterinário:"));
        JTextField txtVeterinario = new JTextField("Dr. Carlos");
        txtVeterinario.setFont(new Font("Arial", Font.PLAIN, 14));
        txtVeterinario.setEditable(false);
        panelForm.add(txtVeterinario);
        
        panelForm.add(new JLabel("Sintomas:"));
        panelForm.add(new JLabel(""));
        
        add(panelForm, BorderLayout.NORTH);
        
        JPanel panelSintomas = new JPanel(new BorderLayout());
        panelSintomas.setBackground(Color.WHITE);
        panelSintomas.setBorder(BorderFactory.createEmptyBorder(0, 30, 20, 30));
        
        txtSintomas = new JTextArea(4, 30);
        txtSintomas.setFont(new Font("Arial", Font.PLAIN, 14));
        txtSintomas.setBorder(BorderFactory.createLineBorder(new Color(206, 212, 218)));
        txtSintomas.setLineWrap(true);
        
        panelSintomas.add(new JLabel("Sintomas:"), BorderLayout.NORTH);
        panelSintomas.add(new JScrollPane(txtSintomas), BorderLayout.CENTER);
        
        add(panelSintomas, BorderLayout.CENTER);
        
        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);
        panelBotoes.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JButton btnAgendar = new JButton("AGENDAR");
        btnAgendar.setFont(new Font("Arial", Font.BOLD, 14));
        btnAgendar.setBackground(new Color(42, 157, 143));
        btnAgendar.setForeground(Color.WHITE);
        btnAgendar.setPreferredSize(new Dimension(150, 40));
        btnAgendar.setFocusPainted(false);
        
        JButton btnCancelar = new JButton("CANCELAR");
        btnCancelar.setFont(new Font("Arial", Font.PLAIN, 14));
        btnCancelar.setBackground(new Color(233, 236, 239));
        btnCancelar.setForeground(new Color(73, 80, 87));
        btnCancelar.setPreferredSize(new Dimension(150, 40));
        btnCancelar.setFocusPainted(false);
        
        panelBotoes.add(btnAgendar);
        panelBotoes.add(Box.createHorizontalStrut(20));
        panelBotoes.add(btnCancelar);
        
        add(panelBotoes, BorderLayout.SOUTH);
        
        btnAgendar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agendarConsulta();
            }
        });
        
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        txtData.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (txtData.getText().equals("Ex: 15/05/2024")) {
                    txtData.setText("");
                }
            }
            
            public void focusLost(FocusEvent e) {
                if (txtData.getText().isEmpty()) {
                    txtData.setText("Ex: 15/05/2024");
                }
            }
        });
        
        comboAnimal.requestFocus();
    }
    
    private void agendarConsulta() {
        String animal = (String) comboAnimal.getSelectedItem();
        String data = txtData.getText().trim();
        String hora = (String) comboHora.getSelectedItem();
        String sintomas = txtSintomas.getText().trim();
        
        if (animal.equals("Selecione...")) {
            JOptionPane.showMessageDialog(this, "Selecione um animal!");
            comboAnimal.requestFocus();
            return;
        }
        
        if (data.isEmpty() || data.equals("Ex: 15/05/2024")) {
            JOptionPane.showMessageDialog(this, "Informe uma data!");
            txtData.requestFocus();
            return;
        }
        
        if (mainFrame != null) {
            mainFrame.salvarConsultaNoBanco(animal, data, hora, sintomas);
        }
        
        dispose();
    }
}
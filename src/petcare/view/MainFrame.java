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

public class MainFrame extends JFrame {
    
    private JTextArea areaClientes;
    private JTextArea areaConsultas;
    private Connection conn;
    
    public MainFrame() {
        setTitle("PetCare - Dashboard");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Conectar ao banco
        conn = ConexaoDB.getConexao();
        
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
        
        criarMenuSuperior();
        
        JPanel panelConteudo = new JPanel(new GridLayout(2, 2, 15, 15));
        panelConteudo.setBackground(Color.WHITE);
        panelConteudo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        panelConteudo.add(criarCardResumo());
        panelConteudo.add(criarCardAgenda());
        panelConteudo.add(criarCardClientes());
        panelConteudo.add(criarCardConsultas());
        
        add(panelConteudo, BorderLayout.CENTER);
        
        JPanel panelRodape = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelRodape.setBackground(new Color(248, 249, 250));
        panelRodape.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(206, 212, 218)));
        
        JButton btnSair = new JButton("Sair do Sistema");
        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try { if (conn != null) conn.close(); } catch (Exception ex) {}
                new LoginFrame().setVisible(true);
                dispose();
            }
        });
        panelRodape.add(btnSair);
        add(panelRodape, BorderLayout.SOUTH);
        
        // Carregar dados do banco
        carregarDados();
    }
    
    private void criarMenuSuperior() {
        JMenuBar menuBar = new JMenuBar();
        
        JMenu menuCadastros = new JMenu("Cadastros");
        JMenuItem itemCliente = new JMenuItem("Clientes");
        JMenuItem itemAnimal = new JMenuItem("Animais");
        JMenuItem itemVeterinario = new JMenuItem("Veterinários");
        
        itemCliente.addActionListener(e -> abrirCadastroCliente());
        itemAnimal.addActionListener(e -> cadastrarAnimal());
        itemVeterinario.addActionListener(e -> cadastrarVeterinario());
        
        menuCadastros.add(itemCliente);
        menuCadastros.add(itemAnimal);
        menuCadastros.add(itemVeterinario);
        
        JMenu menuConsultas = new JMenu("Consultas");
        JMenuItem itemAgendar = new JMenuItem("Agendar");
        JMenuItem itemListar = new JMenuItem("Listar");
        
        itemAgendar.addActionListener(e -> abrirAgendamentoConsulta());
        itemListar.addActionListener(e -> listarConsultas());
        
        menuConsultas.add(itemAgendar);
        menuConsultas.add(itemListar);
        
        menuBar.add(menuCadastros);
        menuBar.add(menuConsultas);
        
        setJMenuBar(menuBar);
    }
    
    private JPanel criarCardResumo() {
        JPanel card = criarCardBase("Resumo do Dia", new Color(42, 157, 143));
        
        JPanel panelConteudo = new JPanel();
        panelConteudo.setLayout(new BoxLayout(panelConteudo, BoxLayout.Y_AXIS));
        panelConteudo.setBackground(Color.WHITE);
        
        JLabel lblClientes = new JLabel("• Clientes: 0");
        JLabel lblConsultas = new JLabel("• Consultas: 0");
        JLabel lblAnimais = new JLabel("• Animais: 0");
        
        Font fonte = new Font("Arial", Font.PLAIN, 16);
        lblClientes.setFont(fonte);
        lblConsultas.setFont(fonte);
        lblAnimais.setFont(fonte);
        
        panelConteudo.add(lblClientes);
        panelConteudo.add(Box.createVerticalStrut(5));
        panelConteudo.add(lblConsultas);
        panelConteudo.add(Box.createVerticalStrut(5));
        panelConteudo.add(lblAnimais);
        panelConteudo.add(Box.createVerticalStrut(15));
        
        JButton btnAtualizar = new JButton("Atualizar");
        btnAtualizar.addActionListener(e -> carregarDados());
        panelConteudo.add(btnAtualizar);
        
        card.add(panelConteudo, BorderLayout.CENTER);
        return card;
    }
    
    private JPanel criarCardAgenda() {
        JPanel card = criarCardBase("Agenda de Hoje", new Color(108, 207, 126));
        
        JTextArea area = new JTextArea("Nenhuma consulta hoje.\n\nAgende uma consulta.");
        area.setFont(new Font("Arial", Font.PLAIN, 14));
        area.setEditable(false);
        area.setBackground(Color.WHITE);
        
        card.add(new JScrollPane(area), BorderLayout.CENTER);
        return card;
    }
    
    private JPanel criarCardClientes() {
        JPanel card = criarCardBase("Clientes", new Color(244, 162, 97));
        
        areaClientes = new JTextArea("Carregando clientes...");
        areaClientes.setFont(new Font("Arial", Font.PLAIN, 14));
        areaClientes.setEditable(false);
        areaClientes.setBackground(Color.WHITE);
        
        JButton btnNovoCliente = new JButton("+ Novo Cliente");
        btnNovoCliente.addActionListener(e -> abrirCadastroCliente());
        
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotoes.setBackground(Color.WHITE);
        panelBotoes.add(btnNovoCliente);
        
        JPanel panelConteudo = new JPanel(new BorderLayout());
        panelConteudo.setBackground(Color.WHITE);
        panelConteudo.add(new JScrollPane(areaClientes), BorderLayout.CENTER);
        panelConteudo.add(panelBotoes, BorderLayout.SOUTH);
        
        card.add(panelConteudo, BorderLayout.CENTER);
        return card;
    }
    
    private JPanel criarCardConsultas() {
        JPanel card = criarCardBase("Consultas", new Color(231, 111, 81));
        
        areaConsultas = new JTextArea("Carregando consultas...");
        areaConsultas.setFont(new Font("Arial", Font.PLAIN, 14));
        areaConsultas.setEditable(false);
        areaConsultas.setBackground(Color.WHITE);
        
        JButton btnAgendar = new JButton("+ Agendar Consulta");
        btnAgendar.addActionListener(e -> abrirAgendamentoConsulta());
        
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotoes.setBackground(Color.WHITE);
        panelBotoes.add(btnAgendar);
        
        JPanel panelConteudo = new JPanel(new BorderLayout());
        panelConteudo.setBackground(Color.WHITE);
        panelConteudo.add(new JScrollPane(areaConsultas), BorderLayout.CENTER);
        panelConteudo.add(panelBotoes, BorderLayout.SOUTH);
        
        card.add(panelConteudo, BorderLayout.CENTER);
        return card;
    }
    
    private JPanel criarCardBase(String titulo, Color cor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(206, 212, 218)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(cor);
        card.add(lblTitulo, BorderLayout.NORTH);
        return card;
    }
    
    private void carregarDados() {
        carregarClientes();
        carregarConsultas();
    }
    
    private void carregarClientes() {
        try {
            if (conn == null || conn.isClosed()) {
                areaClientes.setText("Sem conexão com banco.");
                return;
            }
            
            String sql = "SELECT * FROM clientes ORDER BY nome";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            StringBuilder sb = new StringBuilder();
            int contador = 0;
            
            while (rs.next()) {
                contador++;
                sb.append(contador).append(". ")
                  .append(rs.getString("nome"));
                
                String telefone = rs.getString("telefone");
                if (telefone != null && !telefone.isEmpty()) {
                    sb.append(" - ").append(telefone);
                }
                
                sb.append("\n");
            }
            
            if (contador == 0) {
                areaClientes.setText("Nenhum cliente cadastrado.");
            } else {
                areaClientes.setText(sb.toString());
            }
            
            rs.close();
            stmt.close();
            
        } catch (Exception e) {
            areaClientes.setText("Erro ao carregar clientes.");
        }
    }
    
    private void carregarConsultas() {
        try {
            if (conn == null || conn.isClosed()) {
                areaConsultas.setText("Sem conexão com banco.");
                return;
            }
            
            String sql = "SELECT * FROM consultas ORDER BY data_consulta";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            StringBuilder sb = new StringBuilder();
            int contador = 0;
            
            while (rs.next()) {
                contador++;
                sb.append(contador).append(". ")
                  .append(rs.getString("animal")).append(" - ")
                  .append(rs.getString("data_consulta")).append(" ")
                  .append(rs.getString("hora")).append("\n");
            }
            
            if (contador == 0) {
                areaConsultas.setText("Nenhuma consulta agendada.");
            } else {
                areaConsultas.setText(sb.toString());
            }
            
            rs.close();
            stmt.close();
            
        } catch (Exception e) {
            areaConsultas.setText("Erro ao carregar consultas.");
        }
    }
    
    private void abrirCadastroCliente() {
        CadastroClienteFrame frame = new CadastroClienteFrame(this);
        frame.setVisible(true);
    }
    
    private void abrirAgendamentoConsulta() {
        AgendamentoConsultaFrame frame = new AgendamentoConsultaFrame(this);
        frame.setVisible(true);
    }
    
    private void cadastrarAnimal() {
        String nome = JOptionPane.showInputDialog(this, "Nome do animal:");
        if (nome != null && !nome.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Animal cadastrado!");
        }
    }
    
    private void cadastrarVeterinario() {
        String nome = JOptionPane.showInputDialog(this, "Nome do veterinário:");
        if (nome != null && !nome.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veterinário cadastrado!");
        }
    }
    
    private void listarConsultas() {
        try {
            if (conn == null || conn.isClosed()) {
                JOptionPane.showMessageDialog(this, "Sem conexão com banco.");
                return;
            }
            
            String sql = "SELECT * FROM consultas ORDER BY data_consulta";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            StringBuilder sb = new StringBuilder("=== CONSULTAS ===\n\n");
            int contador = 0;
            
            while (rs.next()) {
                contador++;
                sb.append(contador).append(". ")
                  .append(rs.getString("animal")).append(" - ")
                  .append(rs.getString("data_consulta")).append(" ")
                  .append(rs.getString("hora")).append("\n");
            }
            
            if (contador == 0) {
                sb.append("Nenhuma consulta agendada.");
            }
            
            JOptionPane.showMessageDialog(this, sb.toString());
            
            rs.close();
            stmt.close();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao listar consultas.");
        }
    }
    
    public void salvarClienteNoBanco(String nome, String cpf, String telefone) {
        try {
            if (conn == null || conn.isClosed()) {
                JOptionPane.showMessageDialog(this, "Sem conexão com banco.");
                return;
            }
            
            String sql = "INSERT INTO clientes (nome, cpf, telefone) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nome);
            stmt.setString(2, cpf);
            stmt.setString(3, telefone);
            
            int linhas = stmt.executeUpdate();
            stmt.close();
            
            if (linhas > 0) {
                carregarClientes();
                JOptionPane.showMessageDialog(this,
                    "✅ Cliente salvo no banco de dados MySQL!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "❌ Erro ao salvar: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void salvarConsultaNoBanco(String animal, String data, String hora, String sintomas) {
        try {
            if (conn == null || conn.isClosed()) {
                JOptionPane.showMessageDialog(this, "Sem conexão com banco.");
                return;
            }
            
            String sql = "INSERT INTO consultas (animal, data_consulta, hora, sintomas) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, animal);
            stmt.setString(2, data);
            stmt.setString(3, hora);
            stmt.setString(4, sintomas);
            
            int linhas = stmt.executeUpdate();
            stmt.close();
            
            if (linhas > 0) {
                carregarConsultas();
                JOptionPane.showMessageDialog(this,
                    "✅ Consulta salva no banco de dados MySQL!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "❌ Erro ao salvar: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE);
        }
    } public void salvarClienteNoBanco(String nome, String telefone) {
    try {
        Connection conn = ConexaoDB.getConexao();
        String sql = "INSERT INTO clientes (nome, telefone) VALUES (?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, nome);
        stmt.setString(2, telefone);
        stmt.executeUpdate();
        stmt.close();
        conn.close();
        JOptionPane.showMessageDialog(this, "Salvo no MySQL!");
    } catch (Exception e) {
        System.out.println("Erro: " + e.getMessage());
    }
}
}
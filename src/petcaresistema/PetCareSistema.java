/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package petcaresistema;

import java.util.Scanner;

public class PetCareSistema {
    
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   SISTEMA PETCARE - VETERINÁRIA");
        System.out.println("=================================\n");
        
        // Menu principal
        int opcao;
        do {
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            
            switch (opcao) {
                case 1:
                    cadastrarCliente();
                    break;
                case 2:
                    listarClientes();
                    break;
                case 3:
                    System.out.println("Funcionalidade em desenvolvimento...");
                    break;
                case 4:
                    System.out.println("Funcionalidade em desenvolvimento...");
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            
        } while (opcao != 0);
        
        scanner.close();
    }
    
    private static void exibirMenu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. Cadastrar Cliente");
        System.out.println("2. Listar Clientes");
        System.out.println("3. Cadastrar Animal");
        System.out.println("4. Agendar Consulta");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }
    
    private static void cadastrarCliente() {
        System.out.println("\n--- CADASTRO DE CLIENTE ---");
        
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.println("Cliente cadastrado com sucesso!");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Telefone: " + telefone);
        System.out.println("Email: " + email);
    }
    
    private static void listarClientes() {
        System.out.println("\n--- LISTA DE CLIENTES ---");
        System.out.println("1. João Silva - (11) 9999-8888");
        System.out.println("2. Maria Santos - (11) 9888-7777");
        System.out.println("Total: 2 clientes");
    }
}
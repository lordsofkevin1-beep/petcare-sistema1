# PetCare Sistema - Clínica Veterinária

## Status do Projeto
✅ **Em desenvolvimento** - Projeto Integrador em andamento

## Tecnologias Aplicadas
- Java (linguagem principal)
- MySQL (banco de dados)
- JDBC (conexão Java-MySQL)
- Git/GitHub (controle de versão)

## Time de Desenvolvedores
- [Seu Nome Completo] - Desenvolvedor principal
- Disciplina: Projeto Integrador
- Curso: Análise e Desenvolvimento de Sistemas

## Objetivo do Software
Sistema desktop para gerenciamento completo de uma clínica veterinária, permitindo o controle de clientes, animais, consultas e histórico médico.

## Funcionalidades do Sistema
1. **Autenticação de Usuários**
   - Login com validação
   - Diferentes níveis de acesso

2. **Gestão de Clientes**
   - Cadastro de clientes
   - Atualização de dados
   - Consulta de histórico

3. **Controle de Animais**
   - Cadastro por cliente
   - Histórico médico
   - Controle de vacinas

4. **Agendamento**
   - Marcação de consultas
   - Controle de horários
   - Lembretes automáticos

5. **Relatórios**
   - Financeiro mensal
   - Estatísticas de atendimento
   - Exportação de dados

## Estrutura do Projeto

PetCare/
├── src/
│ ├── Main.java
│ ├── database/
│ │ └── ConexaoDB.java
│ └── view/
│ ├── LoginFrame.java
│ ├── MainFrame.java
│ ├── CadastroClienteFrame.java
│ └── AgendamentoConsultaFrame.java
├── README.md
└── petcare_db.sql

## Como Executar
1. Instalar Java JDK 8+
2. Configurar MySQL Server
3. Executar script SQL de criação
4. Importar projeto no NetBeans/Eclipse
5. Executar classe Main.java

## Histórico de Versões
- v1.0 - Sistema básico com login e cadastro
- v1.1 - Conexão com banco de dados MySQL
- v1.2 - Interface gráfica completa
- v1.3 - Persistência de dados implementada

## Contato
- Email: [lordsofkevin1@gmail.com]
- Repositório: https://github.com/lordsofkevin1-beep/petcare-sistema

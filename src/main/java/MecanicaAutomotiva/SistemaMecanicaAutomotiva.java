package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class SistemaMecanicaAutomotiva {
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private Map<String, JPanel> screens;
    private String currentUserType = "";
    private String currentUserName = "";

    // Dados
    public Map<String, String> users = new HashMap<>();
    public List<Usuario> usuariosCadastrados = new ArrayList<>();
    public List<Peca> pecasCadastradas = new ArrayList<>();
    public List<Ferramenta> ferramentasCadastradas = new ArrayList<>();
    public List<LancamentoFinanceiro> lancamentosFinanceiros = new ArrayList<>();
    public List<Funcionario> funcionarios = new ArrayList<>();
    public List<Veiculo> veiculosCadastrados = new ArrayList<>();
    public List<Servico> servicosAgendados = new ArrayList<>();

    public SistemaMecanicaAutomotiva() {
        initializeSampleData();
        initializeGUI();
    }

    private void initializeSampleData() {
        // Usuários de exemplo
        users.put("admin", "admin123");
        users.put("cliente", "cliente123");
        users.put("funcionario", "funcionario123");

        // Usuários cadastrados
        usuariosCadastrados.add(new Usuario("João Silva", "joao@email.com", "11999999999", "Cliente", "senha123"));
        usuariosCadastrados.add(new Usuario("Maria Santos", "maria@email.com", "11888888888", "Administrador", "senha456"));

        // Peças de exemplo
        pecasCadastradas.add(new Peca("P001", "Pastilha de Freio", "Pastilha para sistema de freio", 120.00, 15));
        pecasCadastradas.add(new Peca("P002", "Filtro de Óleo", "Filtro de óleo motor", 35.00, 32));

        // Ferramentas de exemplo
        ferramentasCadastradas.add(new Ferramenta("F001", "Chave de Catraca", "Chave catraca 1/2", "Disponível", "15/08/2023"));
        ferramentasCadastradas.add(new Ferramenta("F002", "Alicate Universal", "Alicate multipropósito", "Em uso", "10/08/2023"));

        // Funcionários de exemplo
        funcionarios.add(new Funcionario("Carlos Oliveira", "Mecânico", 3200.00));
        funcionarios.add(new Funcionario("Ana Costa", "Recepcionista", 2100.00));

        // Lançamentos financeiros de exemplo
        lancamentosFinanceiros.add(new LancamentoFinanceiro("NF001", "João Silva", "15/08/2023", 350.00, "Troca de óleo"));

        // Veículos de exemplo
        veiculosCadastrados.add(new Veiculo("Celta", "2009", "EME-0087", "João Silva", "Em manutenção"));
        veiculosCadastrados.add(new Veiculo("Toyota Corolla", "2020", "ONU-1987", "João Silva", "Disponível"));

        // Serviços de exemplo
        servicosAgendados.add(new Servico("15/08/2023", "Troca de óleo e filtro", "Celta - EME-0087", "Concluído", 250.00));
        servicosAgendados.add(new Servico("20/08/2023", "Revisão completa", "Toyota Corolla - ONU-1987", "Agendado", 500.00));
    }

    private void initializeGUI() {
        frame = new JFrame("Sistema Gerenciador de Mecânica Automotiva");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 700);
        frame.setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        screens = new HashMap<>();

        // Criar todas as telas
        TelaBoasVindas telaBoasVindas = new TelaBoasVindas(cardLayout, mainPanel);
        TelaLogin telaLogin = new TelaLogin(cardLayout, mainPanel, users, this);
        TelaCliente telaCliente = new TelaCliente(cardLayout, mainPanel, this);
        TelaAdmin telaAdmin = new TelaAdmin(cardLayout, mainPanel, this);
        TelaCadastroUsuario telaCadastroUsuario = new TelaCadastroUsuario(cardLayout, mainPanel, this);
        TelaCadastroPecas telaCadastroPecas = new TelaCadastroPecas(cardLayout, mainPanel, this);
        TelaCadastroFerramentas telaCadastroFerramentas = new TelaCadastroFerramentas(cardLayout, mainPanel, this);
        TelaFinanceiro telaFinanceiro = new TelaFinanceiro(cardLayout, mainPanel, this);
        TelaEstoque telaEstoque = new TelaEstoque(cardLayout, mainPanel, this);
        TelaFolhaPagamento telaFolhaPagamento = new TelaFolhaPagamento(cardLayout, mainPanel, this);
        TelaRelatorios telaRelatorios = new TelaRelatorios(cardLayout, mainPanel);
        TelaConfiguracoes telaConfiguracoes = new TelaConfiguracoes(cardLayout, mainPanel);

        // Adicionar telas ao mapa
        screens.put("welcome", telaBoasVindas.getPanel());
        screens.put("login", telaLogin.getPanel());
        screens.put("clientDashboard", telaCliente.getPanel());
        screens.put("adminDashboard", telaAdmin.getPanel());
        screens.put("userRegistration", telaCadastroUsuario.getPanel());
        screens.put("partRegistration", telaCadastroPecas.getPanel());
        screens.put("toolRegistration", telaCadastroFerramentas.getPanel());
        screens.put("financialModule", telaFinanceiro.getPanel());
        screens.put("inventory", telaEstoque.getPanel());
        screens.put("payroll", telaFolhaPagamento.getPanel());
        screens.put("reports", telaRelatorios.getPanel());
        screens.put("settings", telaConfiguracoes.getPanel());

        // Adicionar todas as telas ao painel principal
        for (Map.Entry<String, JPanel> entry : screens.entrySet()) {
            mainPanel.add(entry.getValue(), entry.getKey());
        }

        frame.add(mainPanel);
        frame.setVisible(true);

        // Mostrar a tela inicial
        cardLayout.show(mainPanel, "welcome");
    }

    public void setCurrentUser(String username, String userType) {
        this.currentUserName = username;
        this.currentUserType = userType;
    }

    public String getCurrentUserName() {
        return currentUserName;
    }

    public String getCurrentUserType() {
        return currentUserType;
    }

    public void showScreen(String screenName) {
        cardLayout.show(mainPanel, screenName);
    }

    // ===================== Classes de dados ===================== //
    public class Usuario {
        public String nome, email, telefone, tipo, senha;
        public Usuario(String nome, String email, String telefone, String tipo, String senha) {
            this.nome = nome; this.email = email; this.telefone = telefone;
            this.tipo = tipo; this.senha = senha;
        }
    }

    public class Peca {
        public String codigo, nome, descricao;
        public double preco; public int quantidade;
        public Peca(String codigo, String nome, String descricao, double preco, int quantidade) {
            this.codigo = codigo; this.nome = nome; this.descricao = descricao;
            this.preco = preco; this.quantidade = quantidade;
        }
    }

    public class Ferramenta {
        public String codigo, nome, descricao, status, ultimaManutencao;
        public Ferramenta(String codigo, String nome, String descricao, String status, String ultimaManutencao) {
            this.codigo = codigo; this.nome = nome; this.descricao = descricao;
            this.status = status; this.ultimaManutencao = ultimaManutencao;
        }
    }

    public class Funcionario {
        public String nome, cargo; public double salario;
        public Funcionario(String nome, String cargo, double salario) {
            this.nome = nome; this.cargo = cargo; this.salario = salario;
        }
    }

    public class LancamentoFinanceiro {
        public String numero, cliente, data, servico; public double valor;
        public LancamentoFinanceiro(String numero, String cliente, String data, double valor, String servico) {
            this.numero = numero; this.cliente = cliente; this.data = data;
            this.valor = valor; this.servico = servico;
        }
    }

    public class Veiculo {
        public String modelo, ano, placa, proprietario, status;
        public Veiculo(String modelo, String ano, String placa, String proprietario, String status) {
            this.modelo = modelo; this.ano = ano; this.placa = placa;
            this.proprietario = proprietario; this.status = status;
        }
    }

    public class Servico {
        public String data, motivo, veiculo, status; public double valor;
        public Servico(String data, String motivo, String veiculo, String status, double valor) {
            this.data = data; this.motivo = motivo; this.veiculo = veiculo;
            this.status = status; this.valor = valor;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SistemaMecanicaAutomotiva::new);
    }
}

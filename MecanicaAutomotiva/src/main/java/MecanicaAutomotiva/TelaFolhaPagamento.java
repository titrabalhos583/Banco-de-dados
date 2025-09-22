package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.table.DefaultTableModel;

public class TelaFolhaPagamento 
{
    private JPanel panel;
    private SistemaMecanicaAutomotiva sistema;
    private DefaultTableModel tableModel;

    public TelaFolhaPagamento(CardLayout cardLayout, JPanel mainPanel, SistemaMecanicaAutomotiva sistema) 
    {
        this.sistema = sistema;
        panel = createFormScreen("Folha de Pagamento", cardLayout, mainPanel);
        
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        
        // Tabela de funcionários
        String[] columnNames = {"Nome", "Cargo", "Salário Base", "Descontos", "Salário Líquido"};
        tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        atualizarTabelaFolha();
        
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Painel de controles
        JPanel controlPanel = new JPanel(new FlowLayout());
        JButton calculateButton = new JButton("Calcular Folha");
        JButton addButton = new JButton("Adicionar Funcionário");
        JButton refreshButton = new JButton("Atualizar");
        
        calculateButton.setBackground(new Color(0, 102, 204));
        calculateButton.setForeground(Color.WHITE);
        calculateButton.addActionListener(e -> calcularFolha());
        
        addButton.setBackground(new Color(0, 150, 0));
        addButton.setForeground(Color.WHITE);
        addButton.addActionListener(e -> adicionarFuncionario());
        
        refreshButton.addActionListener(e -> atualizarTabelaFolha());
        
        controlPanel.add(calculateButton);
        controlPanel.add(addButton);
        controlPanel.add(refreshButton);
        
        contentPanel.add(controlPanel, BorderLayout.SOUTH);
        
        panel.add(contentPanel, BorderLayout.CENTER);
        
        JButton backButton = new JButton("Voltar");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "adminDashboard"));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void atualizarTabelaFolha() 
    {
        tableModel.setRowCount(0);
        for (SistemaMecanicaAutomotiva.Funcionario func : sistema.funcionarios) 
        {
            double descontos = func.salario * 0.15; // 15% de descontos
            double salarioLiquido = func.salario - descontos;
            
            tableModel.addRow(new Object[]
            {
                func.nome,
                func.cargo,
                String.format("R$ %.2f", func.salario),
                String.format("R$ %.2f", descontos),
                String.format("R$ %.2f", salarioLiquido)
            });
        }
    }

    private void calcularFolha() 
    {
        double totalFolha = sistema.funcionarios.stream()
            .mapToDouble(func -> func.salario * 0.85) // 85% do salário (após 15% de descontos)
            .sum();
        
        JOptionPane.showMessageDialog(panel, 
            "Folha de pagamento calculada!\nTotal a pagar: R$ " + String.format("%.2f", totalFolha));
    }

    private void adicionarFuncionario() 
    {
        JTextField nomeField = new JTextField();
        JTextField cargoField = new JTextField();
        JTextField salarioField = new JTextField();
        
        Object[] fields = 
        {
            "Nome:", nomeField,
            "Cargo:", cargoField,
            "Salário:", salarioField
        };
        
        int option = JOptionPane.showConfirmDialog(panel, fields, "Novo Funcionário", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) 
        {
            try 
            {
                double salario = Double.parseDouble(salarioField.getText());
                SistemaMecanicaAutomotiva.Funcionario novoFunc = sistema.new Funcionario(
                    nomeField.getText(),
                    cargoField.getText(),
                    salario
                );
                
                sistema.funcionarios.add(novoFunc);
                atualizarTabelaFolha();
                JOptionPane.showMessageDialog(panel, "Funcionário adicionado com sucesso!");
            } catch (NumberFormatException ex) 
            {
                JOptionPane.showMessageDialog(panel, "Salário deve ser um número válido!");
            }
        }
    }

    private JPanel createFormScreen(String title, CardLayout cardLayout, JPanel mainPanel) 
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(900, 70)); // Aumentei a altura para acomodar o logo
        
        // Painel esquerdo do header com logo
        JPanel leftHeaderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        leftHeaderPanel.setBackground(new Color(0, 102, 204));
        
        try {
            // Carrega a imagem do logo
            ImageIcon originalIcon = new ImageIcon("src/logo/logo.jpg");
            Image scaledImage = originalIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);
            JLabel logoLabel = new JLabel(scaledIcon);
            leftHeaderPanel.add(logoLabel);
        } 
        	catch (Exception e) 
        {
            System.err.println("Erro ao carregar imagem do logo: " + e.getMessage());
            // Fallback com texto se a imagem não for encontrada
            JLabel fallbackLabel = new JLabel("🔧");
            fallbackLabel.setFont(new Font("Arial", Font.PLAIN, 20));
            fallbackLabel.setForeground(Color.WHITE);
            leftHeaderPanel.add(fallbackLabel);
        }
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        leftHeaderPanel.add(titleLabel);
        
        headerPanel.add(leftHeaderPanel, BorderLayout.CENTER);
        
        // Painel direito do header com botão voltar
        JPanel rightHeaderPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 15));
        rightHeaderPanel.setBackground(new Color(0, 102, 204));
        
        JButton backButton = new JButton("Voltar");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "adminDashboard"));
        rightHeaderPanel.add(backButton);
        
        headerPanel.add(rightHeaderPanel, BorderLayout.EAST);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        
        return panel;
    }

    public JPanel getPanel() 
    {
        return panel;
    }
}
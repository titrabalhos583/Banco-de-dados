package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.table.DefaultTableModel;

public class TelaFinanceiro 
{
    private JPanel panel;
    private SistemaMecanicaAutomotiva sistema;
    private DefaultTableModel tableModel;

    public TelaFinanceiro(CardLayout cardLayout, JPanel mainPanel, SistemaMecanicaAutomotiva sistema) 
    {
        this.sistema = sistema;
        panel = createFormScreen("Módulo Financeiro", cardLayout, mainPanel);
        
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(Color.WHITE);
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Aba de Notas Fiscais
        JPanel invoicePanel = new JPanel(new BorderLayout());
        invoicePanel.add(new JLabel("Emissão de Notas Fiscais", SwingConstants.CENTER), BorderLayout.NORTH);
        
        JPanel invoiceForm = new JPanel(new GridLayout(5, 2, 10, 10));
        invoiceForm.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextField numeroField = new JTextField();
        JTextField clienteField = new JTextField();
        JTextField dataField = new JTextField();
        JTextField valorField = new JTextField();
        JTextField servicoField = new JTextField();
        
        String[] invoiceLabels = {"Número:", "Cliente:", "Data:", "Valor:", "Serviço:"};
        JTextField[] invoiceFields = {numeroField, clienteField, dataField, valorField, servicoField};
        
        for (int i = 0; i < invoiceLabels.length; i++) 
        {
            invoiceForm.add(new JLabel(invoiceLabels[i]));
            invoiceForm.add(invoiceFields[i]);
        }
        
        invoicePanel.add(invoiceForm, BorderLayout.CENTER);
        
        JButton emitButton = new JButton("Emitir Nota");
        emitButton.setBackground(new Color(0, 102, 204));
        emitButton.setForeground(Color.WHITE);
        emitButton.addActionListener(e -> 
        {
            try 
            {
                double valor = Double.parseDouble(valorField.getText());
                SistemaMecanicaAutomotiva.LancamentoFinanceiro novoLancamento = sistema.new LancamentoFinanceiro(
                    numeroField.getText(),
                    clienteField.getText(),
                    dataField.getText(),
                    valor,
                    servicoField.getText()
                );
                
                sistema.lancamentosFinanceiros.add(novoLancamento);
                JOptionPane.showMessageDialog(panel, "Nota fiscal emitida com sucesso!");
                limparCampos(invoiceFields);
                atualizarTabelaFinanceira();
            } catch (NumberFormatException ex) 
            
            {
                JOptionPane.showMessageDialog(panel, "Valor deve ser um número válido!");
            }
        });
        
        invoicePanel.add(emitButton, BorderLayout.SOUTH);
        
        tabbedPane.addTab("Notas Fiscais", invoicePanel);
        
        // Aba de Contas a Receber
        JPanel receivablesPanel = new JPanel(new BorderLayout());
        receivablesPanel.add(new JLabel("Controle de Contas a Receber", SwingConstants.CENTER), BorderLayout.NORTH);
        
        String[] columnNames = {"Número", "Cliente", "Data", "Valor", "Serviço"};
        tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        atualizarTabelaFinanceira();
        
        receivablesPanel.add(scrollPane, BorderLayout.CENTER);
        
        JButton refreshButton = new JButton("Atualizar");
        refreshButton.addActionListener(e -> atualizarTabelaFinanceira());
        receivablesPanel.add(refreshButton, BorderLayout.SOUTH);
        
        tabbedPane.addTab("Contas a Receber", receivablesPanel);
        
        panel.add(tabbedPane, BorderLayout.CENTER);
        
        JButton backButton = new JButton("Voltar");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "adminDashboard"));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void atualizarTabelaFinanceira() 
    {
        tableModel.setRowCount(0);
        for (SistemaMecanicaAutomotiva.LancamentoFinanceiro lancamento : sistema.lancamentosFinanceiros) {
            tableModel.addRow(new Object[]
            {
                lancamento.numero,
                lancamento.cliente,
                lancamento.data,
                String.format("R$ %.2f", lancamento.valor),
                lancamento.servico
            });
        }
    }

    private void limparCampos(JTextField... campos) 
    {
        for (JTextField campo : campos) 
        {
            campo.setText("");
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
        
        try 
        {
            // Carrega a imagem do logo
            ImageIcon originalIcon = new ImageIcon("src/logo/logo.jpg");
            Image scaledImage = originalIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);
            JLabel logoLabel = new JLabel(scaledIcon);
            leftHeaderPanel.add(logoLabel);
        } catch (Exception e) 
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
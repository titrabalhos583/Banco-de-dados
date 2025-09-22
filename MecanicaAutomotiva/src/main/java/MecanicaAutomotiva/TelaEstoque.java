package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.table.DefaultTableModel;

public class TelaEstoque 
{
    private JPanel panel;
    private SistemaMecanicaAutomotiva sistema;
    private DefaultTableModel tableModel;
    private JTable table;

    public TelaEstoque(CardLayout cardLayout, JPanel mainPanel, SistemaMecanicaAutomotiva sistema) 
    {
        this.sistema = sistema;
        panel = createFormScreen("Gestão de Estoque", cardLayout, mainPanel);
        
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        
        // Tabela de estoque
        String[] columnNames = {"Código", "Peça", "Descrição", "Preço", "Quantidade"};
        tableModel = new DefaultTableModel(columnNames, 0) 
        {
            @Override
            public boolean isCellEditable(int row, int column) 
            {
                return column >= 3; // Permitir edição apenas do preço e quantidade
            }
        };
        
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        atualizarTabelaEstoque();
        
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Painel de controles
        JPanel controlPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Adicionar");
        JButton editButton = new JButton("Editar");
        JButton removeButton = new JButton("Remover");
        JButton saveButton = new JButton("Salvar Alterações");
        JButton refreshButton = new JButton("Atualizar");
        
        addButton.setBackground(new Color(0, 102, 204));
        addButton.setForeground(Color.WHITE);
        addButton.addActionListener(e -> cardLayout.show(mainPanel, "partRegistration"));
        
        editButton.setBackground(new Color(255, 165, 0));
        editButton.setForeground(Color.WHITE);
        editButton.addActionListener(e -> editarItemSelecionado());
        
        removeButton.setBackground(new Color(220, 20, 60));
        removeButton.setForeground(Color.WHITE);
        removeButton.addActionListener(e -> remouterItemSelecionado());
        
        saveButton.setBackground(new Color(0, 150, 0));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> salvarAlteracoes());
        
        refreshButton.addActionListener(e -> atualizarTabelaEstoque());
        
        controlPanel.add(addButton);
        controlPanel.add(editButton);
        controlPanel.add(removeButton);
        controlPanel.add(saveButton);
        controlPanel.add(refreshButton);
        
        contentPanel.add(controlPanel, BorderLayout.SOUTH);
        
        panel.add(contentPanel, BorderLayout.CENTER);
        
        JButton backButton = new JButton("Voltar");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "adminDashboard"));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void atualizarTabelaEstoque() 
    {
        tableModel.setRowCount(0);
        for (SistemaMecanicaAutomotiva.Peca peca : sistema.pecasCadastradas) 
        {
            tableModel.addRow(new Object[]
            {
                peca.codigo,
                peca.nome,
                peca.descricao,
                String.format("R$ %.2f", peca.preco),
                peca.quantidade
            });
        }
    }

    private void editarItemSelecionado() 
    {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) 
        {
            String codigo = table.getValueAt(selectedRow, 0).toString();
            for (SistemaMecanicaAutomotiva.Peca peca : sistema.pecasCadastradas) 
            {
                if (peca.codigo.equals(codigo)) 
                {
                    
                    JOptionPane.showMessageDialog(panel, "Editar item: " + peca.nome);
                    break;
                }
            }
        } 
        	else 
        {
            JOptionPane.showMessageDialog(panel, "Selecione um item para editar!");
        }
    }

    private void remouterItemSelecionado() 
    {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) 
        {
            String codigo = table.getValueAt(selectedRow, 0).toString();
            sistema.pecasCadastradas.removeIf(peca -> peca.codigo.equals(codigo));
            atualizarTabelaEstoque();
            JOptionPane.showMessageDialog(panel, "Item removido com sucesso!");
        } 
        	else 
        {
            JOptionPane.showMessageDialog(panel, "Selecione um item para remover!");
        }
    }

    private void salvarAlteracoes() 
    {
        JOptionPane.showMessageDialog(panel, "Alterações salvas com sucesso!");
    }

    private JPanel createFormScreen(String title, CardLayout cardLayout, JPanel mainPanel) 
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(900, 80)); 
        
        // Painel esquerdo do header com logo
        JPanel leftHeaderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        leftHeaderPanel.setBackground(new Color(0, 102, 204));
        
        try 
        {
            // Carrega a imagem do logo com tamanho 60x60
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
            fallbackLabel.setFont(new Font("Arial", Font.PLAIN, 24));
            fallbackLabel.setForeground(Color.WHITE);
            leftHeaderPanel.add(fallbackLabel);
        	}
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        leftHeaderPanel.add(titleLabel);
        
        headerPanel.add(leftHeaderPanel, BorderLayout.CENTER);
        
        // Painel direito do header com botão voltar
        JPanel rightHeaderPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 20));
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
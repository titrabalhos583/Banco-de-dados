package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.table.DefaultTableModel;

public class TelaCliente 
{
    private JPanel panel;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private SistemaMecanicaAutomotiva sistema;
    private String currentClientName = "João Silva"; // Nome do cliente logado

    public TelaCliente(CardLayout cardLayout, JPanel mainPanel, SistemaMecanicaAutomotiva sistema) 
    {
        this.cardLayout = cardLayout;
        this.mainPanel = mainPanel;
        this.sistema = sistema;
        initializeUI();
    }

    private void initializeUI() 
    {
        panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
        // Cabeçalho
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(900, 70)); 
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
        
        JLabel titleLabel = new JLabel("Área do Cliente - " + currentClientName);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        leftHeaderPanel.add(titleLabel);
        
        headerPanel.add(leftHeaderPanel, BorderLayout.CENTER);
        
        // Painel direito do header com botão sair
        JPanel rightHeaderPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 15));
        rightHeaderPanel.setBackground(new Color(0, 102, 204));
        
        JButton logoutButton = new JButton("Sair");
        logoutButton.addActionListener(e -> cardLayout.show(mainPanel, "login"));
        rightHeaderPanel.add(logoutButton);
        
        headerPanel.add(rightHeaderPanel, BorderLayout.EAST);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        
        // Conteúdo principal com abas
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Aba de Agendamento de Serviços
        tabbedPane.addTab("Agendar Serviço", criarAbaAgendamento());
        
        // Aba de Histórico de Serviços
        tabbedPane.addTab("Histórico de Serviços", criarAbaHistorico());
        
        // Aba de Meus Veículos
        tabbedPane.addTab("Meus Veículos", criarAbaVeiculos());
        
        // Aba de Perfil
        tabbedPane.addTab("Meu Perfil", criarAbaPerfil());
        
        panel.add(tabbedPane, BorderLayout.CENTER);
    }

    // Os métodos restantes permanecem exatamente iguais...
    private JPanel criarAbaAgendamento() 
    {
        JPanel panelAgendamento = new JPanel(new BorderLayout());
        panelAgendamento.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBackground(Color.WHITE);
        
        JComboBox<String> veiculoCombo = new JComboBox<>();
        for (SistemaMecanicaAutomotiva.Veiculo veiculo : sistema.veiculosCadastrados) 
        {
            if (veiculo.proprietario.equals(currentClientName)) 
            {
                veiculoCombo.addItem(veiculo.modelo + " - " + veiculo.placa);
            }
        }
        
        JTextField dataField = new JTextField();
        JTextArea motivoArea = new JTextArea(3, 20);
        motivoArea.setLineWrap(true);
        JScrollPane motivoScroll = new JScrollPane(motivoArea);
        
        formPanel.add(new JLabel("Veículo:"));
        formPanel.add(veiculoCombo);
        formPanel.add(new JLabel("Data (dd/mm/aaaa):"));
        formPanel.add(dataField);
        formPanel.add(new JLabel("Motivo do Serviço:"));
        formPanel.add(motivoScroll);
        
        JButton agendarButton = new JButton("Agendar Serviço");
        agendarButton.setBackground(new Color(0, 102, 204));
        agendarButton.setForeground(Color.WHITE);
        agendarButton.addActionListener(e -> 
        {
            if (veiculoCombo.getSelectedItem() != null && !dataField.getText().isEmpty() && !motivoArea.getText().isEmpty()) 
            {
                SistemaMecanicaAutomotiva.Servico novoServico = sistema.new Servico(
                    dataField.getText(),
                    motivoArea.getText(),
                    veiculoCombo.getSelectedItem().toString(),
                    "Agendado",
                    0.00 
                );
                
                sistema.servicosAgendados.add(novoServico);
                JOptionPane.showMessageDialog(panel, "Serviço agendado com sucesso!\nData: " + dataField.getText());
                dataField.setText("");
                motivoArea.setText("");
            } 
            	else 
            {
                JOptionPane.showMessageDialog(panel, "Preencha todos os campos!");
            }
        });
        
        panelAgendamento.add(formPanel, BorderLayout.NORTH);
        panelAgendamento.add(agendarButton, BorderLayout.SOUTH);
        
        return panelAgendamento;
    }

    private JPanel criarAbaHistorico() 
    {
        JPanel panelHistorico = new JPanel(new BorderLayout());
        panelHistorico.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        String[] columnNames = {"Data", "Veículo", "Serviço", "Status", "Valor"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        
        for (SistemaMecanicaAutomotiva.Servico servico : sistema.servicosAgendados) 
        {
            
            for (SistemaMecanicaAutomotiva.Veiculo veiculo : sistema.veiculosCadastrados) 
            {
                if (servico.veiculo.contains(veiculo.placa) && veiculo.proprietario.equals(currentClientName)) 
                {
                    tableModel.addRow(new Object[]
                    {
                        servico.data,
                        servico.veiculo,
                        servico.motivo,
                        servico.status,
                        servico.valor > 0 ? String.format("R$ %.2f", servico.valor) : "A definir"
                    });
                    break;
                }
            }
        }
        
        panelHistorico.add(scrollPane, BorderLayout.CENTER);
        
        JButton atualizarButton = new JButton("Atualizar Histórico");
        atualizarButton.addActionListener(e -> {
            tableModel.setRowCount(0);
            for (SistemaMecanicaAutomotiva.Servico servico : sistema.servicosAgendados) 
            {
                for (SistemaMecanicaAutomotiva.Veiculo veiculo : sistema.veiculosCadastrados) 
                {
                    if (servico.veiculo.contains(veiculo.placa) && veiculo.proprietario.equals(currentClientName)) 
                    {
                        tableModel.addRow(new Object[]
                        {
                            servico.data,
                            servico.veiculo,
                            servico.motivo,
                            servico.status,
                            servico.valor > 0 ? String.format("R$ %.2f", servico.valor) : "A definir"
                        });
                        break;
                    }
                }
            }
        });
        
        panelHistorico.add(atualizarButton, BorderLayout.SOUTH);
        
        return panelHistorico;
    }

    private JPanel criarAbaVeiculos() 
    {
        JPanel panelVeiculos = new JPanel(new BorderLayout());
        panelVeiculos.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        String[] columnNames = {"Modelo", "Ano", "Placa", "Status"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        for (SistemaMecanicaAutomotiva.Veiculo veiculo : sistema.veiculosCadastrados) 
        {
            if (veiculo.proprietario.equals(currentClientName)) 
            {
                tableModel.addRow(new Object[]
                {
                    veiculo.modelo,
                    veiculo.ano,
                    veiculo.placa,
                    veiculo.status
                });
            }
        }
        
        panelVeiculos.add(scrollPane, BorderLayout.CENTER);
                
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton adicionarButton = new JButton("Adicionar Veículo");
        adicionarButton.setBackground(new Color(0, 102, 204));
        adicionarButton.setForeground(Color.WHITE);
        adicionarButton.addActionListener(e -> adicionarVeiculo());
        
        JButton removerButton = new JButton("Remover Veículo");
        removerButton.setBackground(new Color(220, 20, 60));
        removerButton.setForeground(Color.WHITE);
        removerButton.addActionListener(e -> remouterVeiculo(table));
        
        JButton atualizarButton = new JButton("Atualizar Lista");
        atualizarButton.addActionListener(e -> 
        {
            tableModel.setRowCount(0);
            for (SistemaMecanicaAutomotiva.Veiculo veiculo : sistema.veiculosCadastrados) 
            {
                if (veiculo.proprietario.equals(currentClientName)) 
                {
                    tableModel.addRow(new Object[]
                    {
                        veiculo.modelo,
                        veiculo.ano,
                        veiculo.placa,
                        veiculo.status
                    });
                }
            }
        });
        
        buttonPanel.add(adicionarButton);
        buttonPanel.add(removerButton);
        buttonPanel.add(atualizarButton);
        
        panelVeiculos.add(buttonPanel, BorderLayout.SOUTH);
        
        return panelVeiculos;
    }

    private void adicionarVeiculo() 
    {
        JTextField modeloField = new JTextField();
        JTextField anoField = new JTextField();
        JTextField placaField = new JTextField();
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"Disponível", "Em manutenção"});
        
        Object[] fields = 
        {
            "Modelo:", modeloField,
            "Ano:", anoField,
            "Placa:", placaField,
            "Status:", statusCombo
        };
        
        int option = JOptionPane.showConfirmDialog(panel, fields, "Adicionar Veículo", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) 
        {
            if (!modeloField.getText().isEmpty() && !anoField.getText().isEmpty() && !placaField.getText().isEmpty()) 
            {
                SistemaMecanicaAutomotiva.Veiculo novoVeiculo = sistema.new Veiculo(
                    modeloField.getText(),
                    anoField.getText(),
                    placaField.getText(),
                    currentClientName,
                    statusCombo.getSelectedItem().toString()
                );
                
                sistema.veiculosCadastrados.add(novoVeiculo);
                JOptionPane.showMessageDialog(panel, "Veículo adicionado com sucesso!");
            } 
            	else 
            {
                JOptionPane.showMessageDialog(panel, "Preencha todos os campos!");
            }
        }
    }

    private void remouterVeiculo(JTable table) 
    {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) 
        {
            String placa = table.getValueAt(selectedRow, 2).toString();
            int confirm = JOptionPane.showConfirmDialog(panel, 
                "Tem certeza que deseja remover o veículo de placa " + placa + "?",
                "Confirmar Remoção",
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) 
            {
                sistema.veiculosCadastrados.removeIf(veiculo -> 
                    veiculo.placa.equals(placa) && veiculo.proprietario.equals(currentClientName));
                JOptionPane.showMessageDialog(panel, "Veículo removido com sucesso!");
            }
        } 
        	else 
        {
            JOptionPane.showMessageDialog(panel, "Selecione um veículo para remover!");
        }
    }

    private JPanel criarAbaPerfil() 
    {
        JPanel panelPerfil = new JPanel(new GridLayout(5, 2, 10, 10));
        panelPerfil.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelPerfil.setBackground(Color.WHITE);
        
        // Informações do cliente
        panelPerfil.add(new JLabel("Nome:"));
        panelPerfil.add(new JLabel(currentClientName));
        panelPerfil.add(new JLabel("E-mail:"));
        panelPerfil.add(new JLabel("joao.silva@email.com")); // Exemplo
        panelPerfil.add(new JLabel("Telefone:"));
        panelPerfil.add(new JLabel("(11) 99999-9999")); // Exemplo
        panelPerfil.add(new JLabel("Total de Veículos:"));
        panelPerfil.add(new JLabel(String.valueOf(
            sistema.veiculosCadastrados.stream()
                .filter(v -> v.proprietario.equals(currentClientName))
                .count())));
        panelPerfil.add(new JLabel("Serviços Realizados:"));
        panelPerfil.add(new JLabel(String.valueOf(
            sistema.servicosAgendados.stream()
                .filter(s -> 
                {
                    for (SistemaMecanicaAutomotiva.Veiculo v : sistema.veiculosCadastrados) 
                    {
                        if (s.veiculo.contains(v.placa) && v.proprietario.equals(currentClientName) && s.status.equals("Concluído")) 
                        {
                            return true;
                        }
                    }
                    return false;
                })
                .count())));
        
        JPanel containerPanel = new JPanel(new BorderLayout());
        containerPanel.add(panelPerfil, BorderLayout.NORTH);
        
        JButton editarButton = new JButton("Editar Perfil");
        editarButton.addActionListener(e -> JOptionPane.showMessageDialog(panel, "Funcionalidade de edição de perfil em desenvolvimento!"));
        
        containerPanel.add(editarButton, BorderLayout.SOUTH);
        
        return containerPanel;
    }

    public JPanel getPanel() 
    {
        return panel;
    }
}
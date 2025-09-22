package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class TelaAdmin {
    private JPanel panel;

    public TelaAdmin(CardLayout cardLayout, JPanel mainPanel, SistemaMecanicaAutomotiva sistema) {
        panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
        // Cabeçalho
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(900, 60));
        
        JLabel titleLabel = new JLabel("Área do Administrador - " + sistema.getCurrentUserName(), SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        JButton logoutButton = new JButton("Sair");
        logoutButton.addActionListener(e -> cardLayout.show(mainPanel, "login"));
        headerPanel.add(logoutButton, BorderLayout.EAST);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        
        // Menu lateral
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(230, 230, 230));
        menuPanel.setPreferredSize(new Dimension(200, 0));
        
        String[] menuItems = {
            "Cadastro de Usuários", "Cadastro de Peças", "Cadastro de Ferramentas",
            "Módulo Financeiro", "Gestão de Estoque", "Folha de Pagamento",
            "Relatórios", "Configurações"
        };
        
        for (String item : menuItems) {
            JButton menuButton = new JButton(item);
            menuButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuButton.setMaximumSize(new Dimension(180, 40));
            menuButton.setFocusPainted(false);
            menuButton.addActionListener(e -> {
                String screenName = convertToScreenName(item);
                cardLayout.show(mainPanel, screenName);
            });
            menuPanel.add(menuButton);
            menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        
        panel.add(menuPanel, BorderLayout.WEST);
        
        // Painel de conteúdo
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel welcomeLabel = new JLabel("Bem-vindo ao Painel de Controle", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(new Color(0, 102, 204));
        
        JLabel infoLabel = new JLabel("<html><center>Selecione uma opção no menu à esquerda para gerenciar o sistema.<br>"
                + "Aqui você pode administrar usuários, peças, ferramentas e acessar todos os módulos.</center></html>", 
                SwingConstants.CENTER);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(welcomeLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        centerPanel.add(infoLabel);
        centerPanel.add(Box.createVerticalGlue());
        
        contentPanel.add(centerPanel, BorderLayout.CENTER);
        panel.add(contentPanel, BorderLayout.CENTER);
    }

    private String convertToScreenName(String menuItem) {
        switch (menuItem) {
            case "Cadastro de Usuários": return "userRegistration";
            case "Cadastro de Peças": return "partRegistration";
            case "Cadastro de Ferramentas": return "toolRegistration";
            case "Módulo Financeiro": return "financialModule";
            case "Gestão de Estoque": return "inventory";
            case "Folha de Pagamento": return "payroll";
            case "Relatórios": return "reports";
            case "Configurações": return "settings";
            default: return "adminDashboard";
        }
    }

    public JPanel getPanel() {
        return panel;
    }
}
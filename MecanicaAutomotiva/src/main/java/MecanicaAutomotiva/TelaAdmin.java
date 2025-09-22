package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class TelaAdmin 
{
    private JPanel panel;

    public TelaAdmin(CardLayout cardLayout, JPanel mainPanel, SistemaMecanicaAutomotiva sistema) 
    {
        panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
        // Cabeçalho
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(900, 80)); // Aumentei a altura para acomodar o logo
        
       
        JPanel leftHeaderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftHeaderPanel.setBackground(new Color(0, 102, 204));
        
        try 
        {
            // Carrega a imagem da logo
            ImageIcon originalIcon = new ImageIcon("src/logo/logo.jpg");
            Image scaledImage = originalIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);
            JLabel logoLabel = new JLabel(scaledIcon);
            leftHeaderPanel.add(logoLabel);
        } catch (Exception e) 
        {
            System.err.println("Erro ao carregar imagem do logo: " + e.getMessage());
            JLabel fallbackLabel = new JLabel("🔧");
            fallbackLabel.setFont(new Font("Arial", Font.PLAIN, 24));
            leftHeaderPanel.add(fallbackLabel);
        }
        
        JLabel titleLabel = new JLabel("AutoMecânica Pro - Área do Administrador");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        leftHeaderPanel.add(titleLabel);
        
        headerPanel.add(leftHeaderPanel, BorderLayout.CENTER);
        
        // Painel direito do header com informações do usuário e botão sair
        JPanel rightHeaderPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightHeaderPanel.setBackground(new Color(0, 102, 204));
        
        JLabel userLabel = new JLabel("Usuário: " + sistema.getCurrentUserName());
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        userLabel.setForeground(Color.WHITE);
        rightHeaderPanel.add(userLabel);
        
        JButton logoutButton = new JButton("Sair");
        logoutButton.addActionListener(e -> cardLayout.show(mainPanel, "login"));
        rightHeaderPanel.add(logoutButton);
        
        headerPanel.add(rightHeaderPanel, BorderLayout.EAST);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        
        // Menu lateral
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(230, 230, 230));
        menuPanel.setPreferredSize(new Dimension(200, 0));
        
        // Adiciona o logo também no menu lateral (opcional)
        JPanel logoMenuPanel = new JPanel();
        logoMenuPanel.setBackground(new Color(230, 230, 230));
        logoMenuPanel.setMaximumSize(new Dimension(180, 80));
        

        String[] menuItems = 
        {
            "Cadastro de Usuários", "Cadastro de Peças", "Cadastro de Ferramentas",
            "Módulo Financeiro", "Gestão de Estoque", "Folha de Pagamento",
            "Relatórios", "Configurações"
        };
        
        for (String item : menuItems) 
        {
            JButton menuButton = new JButton(item);
            menuButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuButton.setMaximumSize(new Dimension(180, 40));
            menuButton.setFocusPainted(false);
            menuButton.addActionListener(e -> 
            {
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
        
        // Adiciona a logo no centro
        JPanel logoCenterPanel = new JPanel();
        logoCenterPanel.setBackground(Color.WHITE);
        
        try 
        {
            ImageIcon originalIcon = new ImageIcon("src/logo/logo.jpg");
            Image scaledImage = originalIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);
            JLabel centerLogoLabel = new JLabel(scaledIcon);
            centerLogoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            logoCenterPanel.add(centerLogoLabel);
        } catch (Exception e) 
        
        {
            JLabel fallbackLabel = new JLabel("🔧");
            fallbackLabel.setFont(new Font("Arial", Font.PLAIN, 50));
            fallbackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            logoCenterPanel.add(fallbackLabel);
        }
        
        JLabel welcomeLabel = new JLabel("Bem-vindo ao Painel de Controle", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(new Color(0, 102, 100));
        
        JLabel infoLabel = new JLabel("<html><center>Selecione uma opção no menu à esquerda para gerenciar o sistema.<br>"
                + "Aqui você pode administrar usuários, peças, ferramentas e acessar todos os módulos.</center></html>", 
                SwingConstants.CENTER);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(logoCenterPanel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        centerPanel.add(welcomeLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        centerPanel.add(infoLabel);
        centerPanel.add(Box.createVerticalGlue());
        
        contentPanel.add(centerPanel, BorderLayout.CENTER);
        panel.add(contentPanel, BorderLayout.CENTER);
    }

    private String convertToScreenName(String menuItem) 
    {
        switch (menuItem) 
        {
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

    public JPanel getPanel() 
    {
        return panel;
    }
}
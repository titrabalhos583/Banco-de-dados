package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class TelaLogin 
{
    private JPanel panel;
    private SistemaMecanicaAutomotiva sistema;

    public TelaLogin(CardLayout cardLayout, JPanel mainPanel, Map<String, String> users, SistemaMecanicaAutomotiva sistema) 
    {
        this.sistema = sistema;
        initializeUI(cardLayout, mainPanel, users);
    }

    private void initializeUI(CardLayout cardLayout, JPanel mainPanel, Map<String, String> users) 
    {
        panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Logo
        JLabel logoLabel = new JLabel("AutoMecânica Pro", SwingConstants.CENTER);
        logoLabel.setFont(new Font("Arial", Font.BOLD, 24));
        logoLabel.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(logoLabel, gbc);
        
        // Imagem - Carregando do arquivo
        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 1;
        
        try 
        {
            // Carrega a imagem do caminho especificado
            ImageIcon originalIcon = new ImageIcon("src/logo/logo.jpg");
            
            // Redimensiona a imagem para um tamanho adequado
            Image scaledImage = originalIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);
            
            imageLabel.setIcon(scaledIcon);
        } 
        	catch (Exception e) 
        {
            
            System.err.println("Erro ao carregar imagem: " + e.getMessage());
            imageLabel.setText("🔧");
            imageLabel.setFont(new Font("Arial", Font.PLAIN, 50));
        }
        
        panel.add(imageLabel, gbc);
        
        // Campos de login
        JLabel userLabel = new JLabel("Usuário:");
        gbc.gridwidth = 1;
        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(userLabel, gbc);
        
        JTextField userField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(userField, gbc);
        
        JLabel passLabel = new JLabel("Senha:");
        gbc.gridy = 3;
        gbc.gridx = 0;
        panel.add(passLabel, gbc);
        
        JPasswordField passField = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(passField, gbc);
        
        // Botões
        JButton loginButton = new JButton("Login");
        loginButton.setBackground(new Color(0, 102, 204));
        loginButton.setForeground(Color.WHITE);
        loginButton.addActionListener(e -> 
        {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            
            if (users.containsKey(username) && users.get(username).equals(password)) 
            {
                JOptionPane.showMessageDialog(panel, "Login realizado com sucesso!");
                
                String userType = (username.equals("admin") || username.equals("funcionario")) ? "admin" : "client";
                sistema.setCurrentUser(username, userType);
                
                if (userType.equals("admin")) 
                {
                    cardLayout.show(mainPanel, "adminDashboard");
                } 
                	else 
                {
                    cardLayout.show(mainPanel, "clientDashboard");
                }
            } 
            	else 
            {
                JOptionPane.showMessageDialog(panel, "Usuário ou senha inválidos!");
            }
        });
        
        JButton backButton = new JButton("Voltar");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "welcome"));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        buttonPanel.add(loginButton);
        
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);
    }

    public JPanel getPanel() 
    {
        return panel;
    }
}
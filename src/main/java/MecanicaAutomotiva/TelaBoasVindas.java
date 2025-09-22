package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class TelaBoasVindas {
    private JPanel panel;

    public TelaBoasVindas(CardLayout cardLayout, JPanel mainPanel) {
        panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
        // Logo
        JLabel logoLabel = new JLabel("AutoMecânica Pro", SwingConstants.CENTER);
        logoLabel.setFont(new Font("Arial", Font.BOLD, 28));
        logoLabel.setForeground(new Color(0, 102, 204));
        logoLabel.setBorder(BorderFactory.createEmptyBorder(50, 0, 30, 0));
        
        // Imagem de boas-vindas (simulada)
        JLabel imageLabel = new JLabel("🛠️", SwingConstants.CENTER);
        imageLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        imageLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 40, 0));
        
        // Botão de início
        JButton startButton = new JButton("Iniciar Sistema");
        startButton.setFont(new Font("Arial", Font.BOLD, 16));
        startButton.setBackground(new Color(0, 102, 204));
        startButton.setForeground(Color.WHITE);
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        startButton.addActionListener(e -> cardLayout.show(mainPanel, "login"));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.add(startButton);
        
        panel.add(logoLabel, BorderLayout.NORTH);
        panel.add(imageLabel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
    }

    public JPanel getPanel() {
        return panel;
    }
}
package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;

public class TelaRelatorios 
{
    private JPanel panel;

    public TelaRelatorios(CardLayout cardLayout, JPanel mainPanel) 
    {
        panel = createFormScreen("Relatórios Financeiros", cardLayout, mainPanel);
        
        JPanel contentPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBackground(Color.WHITE);
        
        // Botões de relatórios
        JButton cashFlowButton = createReportButton("Fluxo de Caixa", "💸");
        JButton profitButton = createReportButton("Demonstrativo de Resultados", "📊");
        JButton receivablesButton = createReportButton("Contas a Receber", "📈");
        JButton payablesButton = createReportButton("Contas a Pagar", "📉");
        
        // Adicionar ações aos botões
        cashFlowButton.addActionListener(e -> JOptionPane.showMessageDialog(panel, "Relatório de Fluxo de Caixa gerado!"));
        profitButton.addActionListener(e -> JOptionPane.showMessageDialog(panel, "Demonstrativo de Resultados gerado!"));
        receivablesButton.addActionListener(e -> JOptionPane.showMessageDialog(panel, "Relatório de Contas a Receber gerado!"));
        payablesButton.addActionListener(e -> JOptionPane.showMessageDialog(panel, "Relatório de Contas a Pagar gerado!"));
        
        contentPanel.add(cashFlowButton);
        contentPanel.add(profitButton);
        contentPanel.add(receivablesButton);
        contentPanel.add(payablesButton);
        
        panel.add(contentPanel, BorderLayout.CENTER);
        
        JButton backButton = new JButton("Voltar");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "adminDashboard"));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createFormScreen(String title, CardLayout cardLayout, JPanel mainPanel) 
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
        // Cabeçalho
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(900, 80)); // Aumentei a altura para acomodar o logo de 60px
        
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
        } 
        catch (Exception e) 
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

    private JButton createReportButton(String text, String emoji) 
    {
        JButton button = new JButton("<html><center>" + emoji + "<br>" + text + "</center></html>");
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 2));
        button.setPreferredSize(new Dimension(200, 100));
        return button;
    }

    public JPanel getPanel() 
    {
        return panel;
    }
}
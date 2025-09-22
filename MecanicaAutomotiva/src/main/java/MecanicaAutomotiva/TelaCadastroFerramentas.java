package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TelaCadastroFerramentas 
{
    private JPanel panel;
    private SistemaMecanicaAutomotiva sistema;

    public TelaCadastroFerramentas(CardLayout cardLayout, JPanel mainPanel, SistemaMecanicaAutomotiva sistema) 
    {
        this.sistema = sistema;
        panel = createFormScreen("Cadastro de Ferramentas", cardLayout, mainPanel);
        
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        formPanel.setBackground(Color.WHITE);
        
        JTextField codigoField = new JTextField();
        JTextField nomeField = new JTextField();
        JTextField descricaoField = new JTextField();
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"Disponível", "Em uso", "Em manutenção"});
        JTextField manutencaoField = new JTextField();
        
        String[] labels = {"Código:", "Nome:", "Descrição:", "Status:", "Última Manutenção:"};
        JComponent[] fields = {codigoField, nomeField, descricaoField, statusCombo, manutencaoField};
        
        for (int i = 0; i < labels.length; i++) 
        {
            formPanel.add(new JLabel(labels[i]));
            formPanel.add(fields[i]);
        }
        
        JButton saveButton = new JButton("Salvar");
        saveButton.setBackground(new Color(0, 102, 204));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> 
        {
            if (!codigoField.getText().isEmpty() && !nomeField.getText().isEmpty()) 
            {
                SistemaMecanicaAutomotiva.Ferramenta novaFerramenta = sistema.new Ferramenta(
                    codigoField.getText(),
                    nomeField.getText(),
                    descricaoField.getText(),
                    statusCombo.getSelectedItem().toString(),
                    manutencaoField.getText()
                );
                
                sistema.ferramentasCadastradas.add(novaFerramenta);
                JOptionPane.showMessageDialog(panel, "Ferramenta cadastrada com sucesso!");
                limparCampos(codigoField, nomeField, descricaoField, manutencaoField);
            } else 
            	{
                JOptionPane.showMessageDialog(panel, "Preencha pelo menos código e nome!");
            	}
        });
        
        JButton backButton = new JButton("Voltar");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "adminDashboard"));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        buttonPanel.add(saveButton);
        
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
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
        headerPanel.setPreferredSize(new Dimension(900, 80)); 
        
        
        JPanel leftHeaderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        leftHeaderPanel.setBackground(new Color(0, 102, 204));
        
        try 
        {
            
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
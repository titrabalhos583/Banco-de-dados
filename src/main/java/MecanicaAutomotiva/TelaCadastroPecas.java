package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TelaCadastroPecas {
    private JPanel panel;
    private SistemaMecanicaAutomotiva sistema;

    public TelaCadastroPecas(CardLayout cardLayout, JPanel mainPanel, SistemaMecanicaAutomotiva sistema) {
        this.sistema = sistema;
        panel = createFormScreen("Cadastro de Peças", cardLayout, mainPanel);
        
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        formPanel.setBackground(Color.WHITE);
        
        JTextField codigoField = new JTextField();
        JTextField nomeField = new JTextField();
        JTextField descricaoField = new JTextField();
        JTextField precoField = new JTextField();
        JTextField quantidadeField = new JTextField();
        
        String[] labels = {"Código:", "Nome:", "Descrição:", "Preço:", "Quantidade:"};
        JComponent[] fields = {codigoField, nomeField, descricaoField, precoField, quantidadeField};
        
        for (int i = 0; i < labels.length; i++) {
            formPanel.add(new JLabel(labels[i]));
            formPanel.add(fields[i]);
        }
        
        JButton saveButton = new JButton("Salvar");
        saveButton.setBackground(new Color(0, 102, 204));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> {
            try {
                double preco = Double.parseDouble(precoField.getText());
                int quantidade = Integer.parseInt(quantidadeField.getText());
                
                SistemaMecanicaAutomotiva.Peca novaPeca = sistema.new Peca(
                    codigoField.getText(),
                    nomeField.getText(),
                    descricaoField.getText(),
                    preco,
                    quantidade
                );
                
                sistema.pecasCadastradas.add(novaPeca);
                JOptionPane.showMessageDialog(panel, "Peça cadastrada com sucesso!");
                limparCampos(codigoField, nomeField, descricaoField, precoField, quantidadeField);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Preço e quantidade devem ser números válidos!");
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

    private void limparCampos(JTextField... campos) {
        for (JTextField campo : campos) {
            campo.setText("");
        }
    }

    private JPanel createFormScreen(String title, CardLayout cardLayout, JPanel mainPanel) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(900, 60));
        
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        JButton backButton = new JButton("Voltar");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "adminDashboard"));
        headerPanel.add(backButton, BorderLayout.WEST);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        
        return panel;
    }

    public JPanel getPanel() {
        return panel;
    }
}
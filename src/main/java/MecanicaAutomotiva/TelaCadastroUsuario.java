package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TelaCadastroUsuario {
    private JPanel panel;
    private SistemaMecanicaAutomotiva sistema;

    public TelaCadastroUsuario(CardLayout cardLayout, JPanel mainPanel, SistemaMecanicaAutomotiva sistema) {
        this.sistema = sistema;
        panel = createFormScreen("Cadastro de Usuários", cardLayout, mainPanel);
        
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        formPanel.setBackground(Color.WHITE);
        
        JTextField nomeField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField telefoneField = new JTextField();
        JComboBox<String> tipoCombo = new JComboBox<>(new String[]{"Cliente", "Administrador"});
        JPasswordField senhaField = new JPasswordField();
        
        String[] labels = {"Nome:", "E-mail:", "Telefone:", "Tipo de Usuário:", "Senha:"};
        JComponent[] fields = {nomeField, emailField, telefoneField, tipoCombo, senhaField};
        
        for (int i = 0; i < labels.length; i++) {
            formPanel.add(new JLabel(labels[i]));
            formPanel.add(fields[i]);
        }
        
        JButton saveButton = new JButton("Salvar");
        saveButton.setBackground(new Color(0, 102, 204));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> {
            if (validarCampos(nomeField, emailField, telefoneField, senhaField)) {
                SistemaMecanicaAutomotiva.Usuario novoUsuario = sistema.new Usuario(
                    nomeField.getText(),
                    emailField.getText(),
                    telefoneField.getText(),
                    tipoCombo.getSelectedItem().toString(),
                    new String(senhaField.getPassword())
                );
                
                sistema.usuariosCadastrados.add(novoUsuario);
                JOptionPane.showMessageDialog(panel, "Usuário cadastrado com sucesso!");
                limparCampos(nomeField, emailField, telefoneField, senhaField);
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

    private boolean validarCampos(JTextField nome, JTextField email, JTextField telefone, JPasswordField senha) {
        if (nome.getText().isEmpty() || email.getText().isEmpty() || 
            telefone.getText().isEmpty() || senha.getPassword().length == 0) {
            JOptionPane.showMessageDialog(panel, "Preencha todos os campos!");
            return false;
        }
        return true;
    }

    private void limparCampos(JTextField nome, JTextField email, JTextField telefone, JPasswordField senha) {
        nome.setText("");
        email.setText("");
        telefone.setText("");
        senha.setText("");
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
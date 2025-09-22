package MecanicaAutomotiva;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TelaCadastroUsuario 
{
    private JPanel panel;
    private SistemaMecanicaAutomotiva sistema;

    public TelaCadastroUsuario(CardLayout cardLayout, JPanel mainPanel, SistemaMecanicaAutomotiva sistema) 
    {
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
            if (validarCampos(nomeField, emailField, telefoneField, senhaField)) 
            {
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

    private boolean validarCampos(JTextField nome, JTextField email, JTextField telefone, JPasswordField senha) 
    {
        if (nome.getText().isEmpty() || email.getText().isEmpty() || 
            telefone.getText().isEmpty() || senha.getPassword().length == 0) 
        {
            JOptionPane.showMessageDialog(panel, "Preencha todos os campos!");
            return false;
        }
        return true;
    }

    private void limparCampos(JTextField nome, JTextField email, JTextField telefone, JPasswordField senha) 
    {
        nome.setText("");
        email.setText("");
        telefone.setText("");
        senha.setText("");
    }

    private JPanel createFormScreen(String title, CardLayout cardLayout, JPanel mainPanel) 
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        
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
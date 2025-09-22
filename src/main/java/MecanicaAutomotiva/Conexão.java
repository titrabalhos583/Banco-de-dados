package MecanicaAutomotiva;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Conexão {
	
	public static void main(String []args) throws SQLException {
		Connection conexao = null;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			conexao = DriverManager.getConnection("jdbc:mysql://localhost:3306/phpmyadmin", "adminhost", "1234");
			ResultSet rsCliente = conexao.createStatement().executeQuery("SELECT * FROM CLIENTE");
			while (rsCliente.next()) {
				System.out.println("Nome: " + rsCliente.getString("nome"));	
			}
		} catch (ClassNotFoundException ex) {
			// TODO Auto-generated catch block
			System.out.println("Banco de dados");
			
		} catch (SQLException ex) {
			// TODO Auto-generated catch block
			System.out.println("Erro ao acessar o banco de dados" + ex.getMessage());
		} finally {
			if (conexao != null) {
				conexao.close();
			}
		}
	}

}

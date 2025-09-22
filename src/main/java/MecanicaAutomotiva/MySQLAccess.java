 package MecanicaAutomotiva;

 import java.sql.Connection;
 import java.sql.DriverManager;
 import java.sql.SQLException;

 public class MySQLAccess
 {

     // Configurações do banco
     private static final String URL = "jdbc:mysql://localhost:3306/seu_banco"; 
     private static final String USER = "root"; // usuário padrão do XAMPP
     private static final String PASSWORD = ""; // senha padrão do root no XAMPP normalmente é vazia

     public static Connection conectar() {
         Connection conn = null;
         try {
             // Registrar o driver JDBC (opcional em versões novas do Java)
             Class.forName("com.mysql.cj.jdbc.Driver");

             // Estabelecer conexão
             conn = DriverManager.getConnection(URL, USER, PASSWORD);
             System.out.println("Conexão realizada com sucesso!");
         } catch (ClassNotFoundException e) {
             System.out.println("Driver JDBC não encontrado: " + e.getMessage());
         } catch (SQLException e) {
             System.out.println("Erro na conexão: " + e.getMessage());
         }
         return conn;
     }

     // Testar conexão
     public static void main(String[] args) {
         Connection conn = Main.conectar();
         if (conn != null) {
             try {
                 conn.close();
                 System.out.println("Conexão fechada.");
             } catch (SQLException e) {
                 e.printStackTrace();
             }
         }
     }

	public void readDataBase() {
		// TODO Auto-generated method stub
		
	}
 }

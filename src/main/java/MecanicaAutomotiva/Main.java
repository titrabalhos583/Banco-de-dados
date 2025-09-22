package MecanicaAutomotiva;

import java.sql.Connection;

public class Main {
  public static void main(String[] args) throws Exception {
    MySQLAccess dao = new MySQLAccess();
    dao.readDataBase();
  }

public static Connection conectar() {
	// TODO Auto-generated method stub
	return null;
}

}

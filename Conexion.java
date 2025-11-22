package jdbc;

import java.sql.*;

public class Conexion {
	
	private final static String URL = "jdbc:postgresql://localhost:5432/usuarios_db";
	private final static String USER ="postgres";
	private final static String PASS="pasword";
	
	public static Connection conectar() {
		try {
			return DriverManager.getConnection(URL,USER,PASS);
		}catch(SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public static void main(String[] args) {
		Connection con = conectar();
		
		if(con!=null) {
			System.out.println("Estamos conectados correctamente a PostgreSQL");
		}else {
			System.out.println("Hubo un error en la conexion");
		}
	}
}

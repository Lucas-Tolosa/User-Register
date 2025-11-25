package jdbc;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Scanner;
import java.sql.*;

public class RegistroUsuario {
	

	public static void  registrar(String nombre, String contraseña) {
		String sql = "INSERT INTO usuarios(nombre, hash_password, salt) VALUES(?,?,?)";
		if(userExist(nombre)) {
			System.out.println("El nombre de usuario ya esta registrado");
			return;
		}
		String salt = generarSalt();
		String ultimoHash =hashConSalt(contraseña, salt);
		try (Connection con = Conexion.conectar()){
			try(PreparedStatement ps =con.prepareStatement(sql)){
			ps.setString(1, nombre);
			ps.setString(2,ultimoHash);
			ps.setString(3, salt);
			ps.executeUpdate();
			System.out.println("Se ha registrado correctamente a el usuario");
			}
		}catch(SQLException e) {
			e.printStackTrace();}
		}
	
	private static boolean userExist(String nombre) {
		String veryf = "SELECT nombre FROM usuarios WHERE nombre = ?";
		try(Connection con = Conexion.conectar()){
		try(PreparedStatement ver = con.prepareStatement(veryf)){
			ver.setString(1, nombre);
			try(ResultSet rs = ver.executeQuery()){
				return rs.next();
				}
			} 
			}catch (SQLException e1) {
			e1.printStackTrace();
			return false;
		} 
		}
	
	public static void login(String nombre, String contraseña) {
						
						String salt = obtenerSalt(nombre);	
						
						if(salt==null) {
							System.out.println("usuario inexistente");
							return;
						}
						
						String conGuardada = obtenerContraseña(nombre);
						if(conGuardad)
						
						String conIngresada = hashConSalt(contraseña,salt);
						if(conGuardada.equals(conIngresada)) {
							System.out.println("se ha ingresado correctamente, Bienvenido :" + nombre);
						}else {
							System.out.println("Usuario o contraseña incorrectas");
						}
	}
	
	public static String generarSalt() {
		SecureRandom rd = new SecureRandom();
		byte[] formato = new byte[14];
		rd.nextBytes(formato);
		
		StringBuilder sb = new StringBuilder();
		for(byte b: formato) {
			sb.append(String.format("%02x", b));
		}
		return sb.toString();
	}
	
	public static String hashConSalt(String contraseña,String salt) {
		try {
			MessageDigest mg = MessageDigest.getInstance("SHA-256");
			mg.update((salt+contraseña).getBytes());
			byte [] by = mg.digest();
			
			StringBuilder sb = new StringBuilder();
			for(byte b: by) {
				sb.append(String.format("%02x", b));
			}
			return sb.toString();
			
			
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
			return null;
		}
		
	}
	public static String obtenerContraseña(String nombre) {
		String sql = "SELECT hash_password FROM usuarios WHERE nombre = ?";
		try(Connection con = Conexion.conectar()){
			try (PreparedStatement ps = con.prepareStatement(sql)){
				ps.setString(1, nombre);
				try(ResultSet rs = ps.executeQuery()){
					if(rs.next()) {
						String pas = rs.getString("hash_password");
						return pas;
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			
		}
		return null;
	}
	public static void actualizarContraseña(String nombre, String viejaContra, String nuevaContra) {
		String contraGuardada = obtenerContraseña(nombre);
		String salt = obtenerSalt(nombre);
		if(salt==null) {
			System.out.println("Usuario Inexistente");
			return;
		} 
		String newSalt = generarSalt();
		String contraVieja = hashConSalt(viejaContra,salt);
		if(contraGuardada.equals(contraVieja)) {
			String update = "UPDATE usuarios SET hash_password = ?, salt = ? WHERE nombre = ? ";
			try(Connection conec = Conexion.conectar()){
				try(PreparedStatement ppss =conec.prepareStatement(update)){
					ppss.setString(1, hashConSalt(nuevaContra,newSalt));
					ppss.setString(2, newSalt);
					ppss.setString(3, nombre);
					ppss.executeUpdate();
					System.out.println("Se ha cambiado la contraseña");
					return;
					}
			}catch (SQLException e) {
				e.printStackTrace();
			}
		}else {
			System.out.println("contraseña incorrecta");
		}
	}
	
	public static void eliminarUsuario(String nombre, String contraseña) {
		try(Connection con = Conexion.conectar()){
			String salt = obtenerSalt(nombre);
			
			if(salt ==null) {
				System.out.println("Usuario inexistente");
				return;
			}
			String savePass = obtenerContraseña(nombre);
			if(savePass == null) {
				System.out.println("La contrasela no coincide");
				return;
			}
			String pass = hashConSalt(contraseña,salt);
			if(savePass.equals(pass)) {
				String delete = "DELETE FROM usuarios WHERE nombre = ?";
				try(PreparedStatement ps2 = con.prepareStatement(delete)){
					ps2.setString(1, nombre);
					ps2.executeUpdate();
					System.out.println("Se ha eliminado la cuenta correctamente");
					return;
				}
			}else {
				System.out.println("Contraseña incorrecta");
			}		
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static String obtenerSalt(String nombre) {
		String select = "SELECT salt FROM usuarios WHERE nombre = ?"; 
		try(Connection c = Conexion.conectar()){
			try(PreparedStatement ps = c.prepareStatement(select)){
				ps.setString(1,nombre);
				try(ResultSet rs = ps.executeQuery()){
					if(rs.next()) {
						return rs.getString("salt");
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return null;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("¡Bienvenido! \n 1- Registrar Usuario \n 2-Ingresar \n 3-Actualizar contraseña \n 4-Eliminar usuario \n 0-Salir \n ingrese su respuesta: ");
		
		int eleccion = sc.nextInt();
		sc.nextLine();
		while (eleccion!=0) {
			
			switch(eleccion){
			case 1:
				System.out.println("ingrese el nombre del usuario  a registrar:");
				String nom = sc.nextLine().trim() ;
				System.out.println("Ingrese una contraseña: ");
				String cont = sc.nextLine().trim();
				registrar(nom,cont);
				break;
			case 2:
				System.out.println("Ingrese el nombre del usuario:");
				nom = sc.nextLine().trim();
				
				System.out.println("Ingrese la contraseña asociada al usuario:");
				cont = sc.nextLine().trim();
				login(nom,cont);
				break;
			case 3: 
				System.out.println("Ingrese el nombre del usuario:");
				nom = sc.nextLine().trim();
				
				System.out.println("Ingrese la contraseña asociada al usuario:");
				cont = sc.nextLine().trim();
				System.out.println("Ingrese la nueva conraseña");
				String nuevaCon = sc.nextLine().trim();
				
				actualizarContraseña(nom, cont, nuevaCon);
				break;
			case 4: 
				System.out.println("Ingrese el nombre del usuario:");
				nom = sc.nextLine().trim();
				
				System.out.println("Ingrese la contraseña asociada al usuario:");
				cont = sc.nextLine().trim();
				eliminarUsuario(nom, cont);
				break;
			default:
					System.out.println("numero invalido");
		}
			System.out.println(" 1- Registrar Usuario \n 2-Ingresar \n 3-actualizar contraseña \n 4-Eliminar usuario \n 0-Salir \n ingrese su respuesta: ");
			eleccion = sc.nextInt();
			sc.nextLine();
		}
		sc.close();
	}
}

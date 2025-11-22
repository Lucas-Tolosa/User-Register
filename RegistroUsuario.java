package jdbc;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;
import java.sql.*;

public class RegistroUsuario {
	

	public static void  registrar(String nombre, String contraseña) {
		
		String sql = "INSERT INTO usuarios(nombre, hash_password) VALUES(?,?)";
		
		
		if(userExist(nombre)) {
			System.out.println("El nombre de usuario ya esta registrado");
			return;
		}
		try (Connection con = Conexion.conectar()){
			
			try(PreparedStatement ps =con.prepareStatement(sql)){
			
			ps.setString(1, nombre);
			ps.setString(2, hash(contraseña));
			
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
	
	
	public static String hash(String palabra) {
		try {
			byte[] hex = MessageDigest.getInstance("SHA-256").digest(palabra.getBytes());
			StringBuilder sb = new StringBuilder();
			
			for(Byte b: hex) {
				sb.append(String.format("%02x", b));
			}
			return sb.toString();
		}catch(NoSuchAlgorithmException e) {
			e.printStackTrace();
		}
		
		
		return null;
	}
	
	public static void login(String nombre, String contraseña) {
		String sql = "SELECT hash_password FROM usuarios WHERE nombre = ?";
		
		try(Connection con = Conexion.conectar();
			PreparedStatement ps = con.prepareStatement(sql);){
				ps.setString(1, nombre);
				
				try(ResultSet rs = ps.executeQuery()){
					if(rs.next()) {
						String conGuardada = rs.getString("hash_password");
						String conIngresada = hash(contraseña);
						if(conGuardada.equals(conIngresada)) {
							System.out.println("se ha ingresado correctamente, Bienvenido :" + nombre);
						}else {
							System.out.println("La contraseña es Incorrecta");
						}
						
					}else {
						System.out.println("el usuario no existe");
					}
				}
				
		} catch (SQLException e) {
			System.out.println("ha ocurrido un error: " + e.getMessage());
		}
	}
	
	public static String obtenerContraseña(String nombre) {
		String sql = "SELECT hash_password FROM usuarios WHERE nombre = ?";
		try(Connection con = Conexion.conectar()){
			try (PreparedStatement ps = con.prepareStatement(sql)){
				ps.setString(1, "nombre");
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
		return "error";
	}
	public static void actualizarContraseña(String nombre, String viejaContra, String nuevaContra) {
		String sql  = "SELECT hash_password FROM usuarios WHERE nombre = ?";
		
		try(Connection conec = Conexion.conectar()){
			try(PreparedStatement ps = conec.prepareStatement(sql)){
			ps.setString(1, nombre);
			try(ResultSet rs = ps.executeQuery()){
				if(rs.next()) {
					String contraGuardada = rs.getString("hash_password");
					String contraVieja = hash(viejaContra);
					if(contraGuardada.equals(contraVieja)) {
						String update = "Update usuarios SET hash_password = ? WHERE nombre = ? ";
						try(	
								PreparedStatement ppss =conec.prepareStatement(update)){
							ppss.setString(1, hash(nuevaContra));
							ppss.setString(2, nombre);
							ppss.executeUpdate();
							System.out.println("Se ha cambiado la contraseña");
							return;
						}
					
					}else {
						System.out.println("contraseña incorrecta");
					}
					
				} else {
					System.out.println("no existe el usuario");
				}
			}
			
		} 
		}catch (SQLException e) {
			e.printStackTrace();
		
		}
	}
	
	public static void eliminarUsuario(String nombre, String contraseña) {
		String sql = "SELECT hash_password FROM usuarios WHERE nombre = ?";
			
		try(Connection con = Conexion.conectar()){
			try(PreparedStatement ps = con.prepareStatement(sql)){
				ps.setString(1, nombre);
				try(ResultSet rs =ps.executeQuery()){
					if(rs.next()) {
						String savePass = rs.getString("hash_password");
						String pass = hash(contraseña);
						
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
					}else {
						System.out.println("no existe el usuario");
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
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

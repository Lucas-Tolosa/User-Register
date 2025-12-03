package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
	public boolean usuarioExiste(String nombre) {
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
	
	public void registrar(String nombre, String contraseña,String salt) {
		String sql = "INSERT INTO usuarios(nombre, hash_password, salt) VALUES(?,?,?)";
		
		try (Connection con = Conexion.conectar()){
			try(PreparedStatement ps =con.prepareStatement(sql)){
			ps.setString(1, nombre);
			ps.setString(2,contraseña);
			ps.setString(3, salt);
			ps.executeUpdate();
			}
		}catch(SQLException e) {
			e.printStackTrace();}
		}
	
	public String obtenerContraseña(String nombre) {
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
	
	public void actualizarContraseña(String nombre, String contraseña, String salt) {
			String update = "UPDATE usuarios SET hash_password = ?, salt = ? WHERE nombre = ? ";
			try(Connection conec = Conexion.conectar()){
				try(PreparedStatement ppss =conec.prepareStatement(update)){
					ppss.setString(1, contraseña);
					ppss.setString(2, salt);
					ppss.setString(3, nombre);
					ppss.executeUpdate();
					return;
					}
			}catch (SQLException e) {
				e.printStackTrace();
			}
		
	}
	
	public  void eliminarUsuario(String nombre) {
		try(Connection con = Conexion.conectar()){
				String delete = "DELETE FROM usuarios WHERE nombre = ?";
				try(PreparedStatement ps2 = con.prepareStatement(delete)){
					ps2.setString(1, nombre);
					ps2.executeUpdate();
					return;
					}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public String obtenerSalt(String nombre) {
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
	
}
package jdbc;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public class ServicioSeguridad {
	
	public String generarSalt() {
		SecureRandom rd = new SecureRandom();
		byte[] formato = new byte[16];
		rd.nextBytes(formato);
		
		StringBuilder sb = new StringBuilder();
		for(byte b: formato) {
			sb.append(String.format("%02x", b));
		}
		return sb.toString();
	}
	public String genConSegura(String contraseña,String salt) {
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
}

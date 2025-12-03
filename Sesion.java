package jdbc;

public class Sesion {
	public static String usuarioConectado = null;
	public static void iniciar(String nombre) {
		usuarioConectado = nombre;
	}
	public static void cerrar() {
		usuarioConectado =null;
	}
	public static boolean activo() {
		return usuarioConectado!=null;
	}
	public static String getUsuario() {
		return usuarioConectado;
	}
}

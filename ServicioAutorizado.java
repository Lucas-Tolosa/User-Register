package jdbc;

public class ServicioAutorizado {
private ServicioSeguridad sS;
private UsuarioDAO uD;
public ServicioAutorizado() {
	uD = new UsuarioDAO();
	sS = new ServicioSeguridad();
}

public void registrar(String nombre, String contraseña) {
	if(uD.usuarioExiste(nombre)) {
		System.out.println("X El nombre de usuario ya esta registrado X \n");
		return;
	}
	String salt = sS.generarSalt();
	String contraSegura = sS.genConSegura(contraseña, salt);
	uD.registrar(nombre, contraSegura, salt);
	System.out.println("° Se ha registrado correctamente ° \n");
}
public void eliminar(String nombre, String contraseña) {
	if(!uD.usuarioExiste(nombre)) {
		System.out.println("X El nombre de usuario no existe X \n");
		return;
	}
	String salt = uD.obtenerSalt(nombre);
	String conIng = sS.genConSegura(contraseña, salt);
	String conGuar = uD.obtenerContraseña(nombre);
	
	if(!conIng.equals(conGuar)) {
		System.out.println("X Contraseña incorrecta X");
		return;
	}
	uD.eliminarUsuario(nombre);
	System.out.println("° Se ha eliminado Correctamente al usuario °");
}
public void cambiarContraseña(String nombre, String contraseña, String nueva) {
	String salt = uD.obtenerSalt(nombre);
	String conIng = sS.genConSegura(contraseña, salt);
	String conGuar = uD.obtenerContraseña(nombre);
	if(!conIng.equals(conGuar)) {
		System.out.println("X Contraseña incorrecta X");
		return;
	}
	salt = sS.generarSalt();
	String nuevaCont = sS.genConSegura(nueva, salt);
	uD.actualizarContraseña(nombre, nuevaCont, salt);
	System.out.println("° Contraseña cambiada Correctamente °");
}
public void login(String nombre, String contraseña) {
	String salt = uD.obtenerSalt(nombre);
	if(salt==null) {
		System.out.println("X El usuario no existe X");
		return;
	}
	
	String con = uD.obtenerContraseña(nombre);
	String conIng = sS.genConSegura(contraseña, salt);
	if(con.equals(conIng)) {
		Sesion.iniciar(nombre);
		System.out.println("° Sesion iniciada correctamente, Bienvenido:" + nombre +  " °");
	}else {
		System.out.println("X Usuario o contraseña incorrectas X");
	}
}

}

package jdbc;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("=========== MENU================");
		System.out.println("\n 1- Registrar Usuario \n 2-Ingresar \n 3-Actualizar contraseña \n 4-Eliminar usuario \n 0-Salir \n ingrese su respuesta: ");
		ServicioAutorizado  sa = new ServicioAutorizado();
		int eleccion = sc.nextInt();
		sc.nextLine();
		while (eleccion!=0) {
			
			switch(eleccion){
			case 1:
				System.out.println("ingrese el nombre del usuario  a registrar:");
				String nom = sc.nextLine().trim() ;
				System.out.println("Ingrese una contraseña: ");
				String cont = sc.nextLine().trim();
				sa.registrar(nom, cont);
				break;
			case 2:
				System.out.println("Ingrese el nombre del usuario:");
				nom = sc.nextLine().trim();
				
				System.out.println("Ingrese la contraseña asociada al usuario:");
				cont = sc.nextLine().trim();
				sa.login(nom,cont);
				break;
			case 3: 
				System.out.println("Ingrese el nombre del usuario:");
				nom = sc.nextLine().trim();
				
				System.out.println("Ingrese la contraseña asociada al usuario:");
				cont = sc.nextLine().trim();
				System.out.println("Ingrese la nueva conraseña");
				String nuevaCon = sc.nextLine().trim();
				
				sa.cambiarContraseña(nom, cont, nuevaCon);
				break;
			case 4: 
				System.out.println("Ingrese el nombre del usuario:");
				nom = sc.nextLine().trim();
				
				System.out.println("Ingrese la contraseña asociada al usuario:");
				cont = sc.nextLine().trim();
				sa.eliminar(nom, cont);
				break;
			default:
					System.out.println("numero invalido");
		}
			System.out.println("=========== MENU================");
			System.out.println("\n 1- Registrar Usuario \n 2-Ingresar \n 3-Actualizar contraseña \n 4-Eliminar usuario \n 0-Salir \n ingrese su respuesta: ");
			eleccion = sc.nextInt();
			sc.nextLine();
		}
		sc.close();
	}
}

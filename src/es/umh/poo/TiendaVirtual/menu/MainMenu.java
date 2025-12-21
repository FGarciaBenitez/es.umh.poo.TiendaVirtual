package es.umh.poo.TiendaVirtual.menu;

import java.util.Scanner;

/**
 * Clase abstracta utilizada para el manejo de la consola en el menu principal.
 */
public abstract class MainMenu {
	private static Scanner scanIN;
	
	/**
	 * Muestreo inicial y opciones iniciales del usuario.
	 * 
	 * @return Devuelve la opcion elegida.
	 */
	public static String initialMenu(){
		if(scanIN == null)
			scanIN = new Scanner(System.in);
		
		String in;
		
		System.out.println("|*******************************************|");
		System.out.println("|**************TIENDA  VIRTUAL**************|");
		System.out.println("|*******************************************|");
		
		System.out.println();
		
		System.out.println("---------------------------------------------");
		
		System.out.println();
		
		System.out.println("(R) Usuario Registrado");
		System.out.println("(A) Alta de usuario");
		System.out.println("(I) Ingresar como invitado");
		System.out.println("(S) Salir del programa");

		System.out.println();
		
		System.out.println("---------------------------------------------");
		
		System.out.print("Elegir opción: ");
		
		in = scanIN.nextLine().trim().toUpperCase();
		
		return in; 
	}
	
	/**
	 * Menu de los perfiles ya logueados, tanto recurrentes como invitados.
	 * 
	 * @return Devuelve la opción seleccionada.
	 */
	public static String loguedMenu() {
		if(scanIN == null)
			scanIN = new Scanner(System.in);
		
		String in;
		
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.println();
		System.out.println("(L) Listar productos seleccionados");
		System.out.println("(M) Mostrar todos los productos");
		System.out.println("(B) Buscar productos");
		System.out.println("(S) Salir del programa");
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.print("Elegir opción: ");
		
		in = scanIN.nextLine().trim().toUpperCase();
		
		return in;
	} 
	
	/**
	 * Salida del programa por pantalla.
	 */
	public static void exitMenu() {
		System.out.println(ColorMenu.GREEN + "Saliendo del programa . . ." + ColorMenu.RESET);
	}
}

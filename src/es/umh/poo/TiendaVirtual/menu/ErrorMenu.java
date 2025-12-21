package es.umh.poo.TiendaVirtual.menu;

/**
 * Clase abstractas de errores en el menu.
 */
public abstract class ErrorMenu {
	
	/**
	 * Señala el error de opciones no válidas.
	 */
	public static void IsNotOption() {
		System.out.println("El caracter ingresado no es una opción válida.");
	}
}

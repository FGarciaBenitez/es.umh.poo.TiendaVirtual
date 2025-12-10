package es.umh.poo.TiendaVirtual.exceptions.productExceptions;

/**
 * Excepción lanzada en caso de querer ingresar un precio negativo.
 */
public class NegativePriceException extends RuntimeException{
	
	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public NegativePriceException(String message) {
		super(message);
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public NegativePriceException() {
		super("No se pueden asignar valores negativos al stock");
	}
}

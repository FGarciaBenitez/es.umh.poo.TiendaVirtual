package es.umh.poo.TiendaVirtual.exceptions.productExceptions;

/**
 * Excepción lanzada al recibirse un precio negativo.
 * 
 * Unchecked Exception
 * Hereda de RuntimeException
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
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param days Cantidad de días umbral de permisividad.
	 */
	public NegativePriceException(double price) {
		super("El precio ingresado no puede ser negativo, precio ingresado: " + price);
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public NegativePriceException() {
		super("No es válido asignar un precio negativo");
	}
}

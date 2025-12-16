package es.umh.poo.TiendaVirtual.exceptions.productExceptions;

/**
 * Excepción lanzada al recibirse una cantidad en stock negativa.
 * 
 * Unchecked Exception
 * Hereda de RuntimeException
 */
public class NegativeStockException extends RuntimeException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public NegativeStockException(String message) {
		super(message);
	}
	
	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param days Cantidad de días umbral de permisividad.
	 */
	public NegativeStockException(int amount) {
		super("La cantidad de productos en stock no pueden ser negativos, valor ingresado: " + amount);
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public NegativeStockException() {
		super("La cantidad de productos en stock no pueden ser negativos");
	}
}

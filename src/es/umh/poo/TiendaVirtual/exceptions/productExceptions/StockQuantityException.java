package es.umh.poo.TiendaVirtual.exceptions.productExceptions;

/**
 * Excepción lanzada cuando se intente asignar una cantidad de stock negativa a un producto.
 */
public class StockQuantityException extends RuntimeException{
	
	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public StockQuantityException(String message) {
		super(message);
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public StockQuantityException() {
		super("No se pueden asignar valores negativos al stock");
	}
}

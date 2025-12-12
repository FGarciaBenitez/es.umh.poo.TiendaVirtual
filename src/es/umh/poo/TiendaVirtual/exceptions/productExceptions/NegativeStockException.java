package es.umh.poo.TiendaVirtual.exceptions.productExceptions;

/**
 * Excepción lanzada cuando se intente asignar una cantidad de stock negativa a un producto.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class NegativeStockException extends IllegalArgumentException{
	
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
	 * @param age Edad límite de permisividad.
	 */
	public NegativeStockException(int amount) {
		super("El stock de un producto no puede ser negativo. Valor ingresado : " + amount);
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public NegativeStockException() {
		super("No se pueden asignar valores negativos al stock");
	}
}

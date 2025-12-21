package es.umh.poo.TiendaVirtual.exceptions.productExceptions;

/**
 * Excepción lanzada al recibirse una fecha de caducidad de producto no permitida.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class IllegalExpireException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public IllegalExpireException(String message) {
		super(message);
	}
	
	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param days Cantidad de días umbral de permisividad.
	 */
	public IllegalExpireException(int days) {
		super("El producto debe expirar, por lo menos, en " + days + "días");
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public IllegalExpireException() {
		super("No es válido el producto por fecha de expiración");
	}
}

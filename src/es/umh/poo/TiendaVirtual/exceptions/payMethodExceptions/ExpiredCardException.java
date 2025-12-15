package es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions;

/**
 * Excepción lanzada al estar la tarjeta expirada.
 * 
 * Unchecked Exception
 * Hereda de RuntimeException
 */
public class ExpiredCardException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public ExpiredCardException(String message) {
		super(message);
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public ExpiredCardException() {
		super("La tarjeta ingresada está expirada");
	}
}

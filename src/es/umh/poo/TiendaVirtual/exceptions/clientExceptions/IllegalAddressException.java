package es.umh.poo.TiendaVirtual.exceptions.clientExceptions;

/**
 * Excepción lanzada al ingresarse una dirección inválida.
 */
public class IllegalAddressException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public IllegalAddressException(String message) {
		super(message);
	}

	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public IllegalAddressException() {
		super("La dirección es inválida");
	}
}

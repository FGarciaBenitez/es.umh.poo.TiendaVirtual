package es.umh.poo.TiendaVirtual.exceptions.clientExceptions;

/**
 * Excepción lanzada al ingresarse una dirección vacía.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class VoidAddressException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public VoidAddressException(String message) {
		super(message);
	}

	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public VoidAddressException() {
		super("La dirección no puede estar vacía");
	}
}

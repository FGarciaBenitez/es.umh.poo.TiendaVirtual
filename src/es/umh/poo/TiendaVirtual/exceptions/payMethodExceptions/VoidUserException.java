package es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions;

/**
 * Excepción lanzada al ingresarse un usuario vacío.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class VoidUserException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public VoidUserException(String message) {
		super(message);
	}

	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public VoidUserException() {
		super("El usuario no puede estar vacío");
	}
}

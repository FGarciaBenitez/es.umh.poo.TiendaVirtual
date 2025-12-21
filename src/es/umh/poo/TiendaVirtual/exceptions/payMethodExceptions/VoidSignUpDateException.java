package es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions;

/**
 * Excepción lanzada al ingresarse una fecha de alta vacía.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class VoidSignUpDateException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public VoidSignUpDateException(String message) {
		super(message);
	}

	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public VoidSignUpDateException() {
		super("La fecha de alta no puede estar vacía");
	}
}

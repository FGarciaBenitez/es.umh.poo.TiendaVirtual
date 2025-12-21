package es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions;

/**
 * Excepción lanzada al ingresarse un nombre vacío.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class VoidCVCException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public VoidCVCException(String message) {
		super(message);
	}

	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public VoidCVCException() {
		super("El nombre de usuario no puede estar vacío");
	}
}

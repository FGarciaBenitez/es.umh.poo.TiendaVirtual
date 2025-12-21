package es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions;

/**
 * Excepción lanzada al ingresarse un titular de la tarjeta vacío.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class VoidHolderException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public VoidHolderException(String message) {
		super(message);
	}

	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public VoidHolderException() {
		super("El titular de la tarjeta no puede estar vacío");
	}
}

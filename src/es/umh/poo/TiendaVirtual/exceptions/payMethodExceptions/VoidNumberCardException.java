package es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions;

/**
 * Excepción lanzada al ingresarse un número de tarjeta vacío.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class VoidNumberCardException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public VoidNumberCardException(String message) {
		super(message);
	}

	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public VoidNumberCardException() {
		super("El número de tarjeta no puede estar vacío");
	}
}

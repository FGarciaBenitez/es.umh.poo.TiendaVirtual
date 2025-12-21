package es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions;

/**
 * Excepción lanzada al ingresarse una fecha de caducidad de producto vacía.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class VoidExpireDateException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public VoidExpireDateException(String message) {
		super(message);
	}

	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public VoidExpireDateException() {
		super("La fecha de caducidad del producto no puede quedar vacío");
	}
}

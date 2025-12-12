package es.umh.poo.TiendaVirtual.exceptions.clientExceptions;

/**
 * Excepción lanzada al ingresarse un nombre inválido.
 */
public class IllegalNameException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public IllegalNameException(String message) {
		super(message);
	}

	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public IllegalNameException() {
		super("El nombre de usuario no puede estar vacío");
	}
}

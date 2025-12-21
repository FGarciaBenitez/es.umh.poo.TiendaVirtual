package es.umh.poo.TiendaVirtual.exceptions.clientExceptions;

/**
 * Excepción lanzada al ingresarse una contraseña inválida.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class IllegalPasswordException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public IllegalPasswordException(String message) {
		super(message);
	}

	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public IllegalPasswordException() {
		super("La contraseña de usuario no puede estar vacía, ni contener menos de 8 caracteres");
	}

}

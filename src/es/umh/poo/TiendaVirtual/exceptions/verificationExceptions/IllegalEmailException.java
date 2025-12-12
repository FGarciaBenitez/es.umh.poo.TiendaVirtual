package es.umh.poo.TiendaVirtual.exceptions.verificationExceptions;

/**
 * Excepción lanzada al recibirse un email no válido.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class IllegalEmailException extends IllegalArgumentException{
	
	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public IllegalEmailException(String message) {
		super(message);
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public IllegalEmailException() {
		super("No es válida la dirección de correo electrónico ingresada");
	}
}

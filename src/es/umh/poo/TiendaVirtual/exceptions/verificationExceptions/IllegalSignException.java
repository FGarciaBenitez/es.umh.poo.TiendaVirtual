package es.umh.poo.TiendaVirtual.exceptions.verificationExceptions;

/**
 * Excepción lanzada al recibirse una fecha de alta no válida.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class IllegalSignException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public IllegalSignException(String message) {
		super(message);
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public IllegalSignException() {
		super("No es válida la fecha de alta ingresada");
	}
}

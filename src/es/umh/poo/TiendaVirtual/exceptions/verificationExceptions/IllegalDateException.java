package es.umh.poo.TiendaVirtual.exceptions.verificationExceptions;

/**
 * Excepción lanzada al recibirse una fecha no válida.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class IllegalDateException extends IllegalArgumentException {

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public IllegalDateException(String message) {
		super(message);
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public IllegalDateException() {
		super("No es válida la fecha ingresada");
	}
}

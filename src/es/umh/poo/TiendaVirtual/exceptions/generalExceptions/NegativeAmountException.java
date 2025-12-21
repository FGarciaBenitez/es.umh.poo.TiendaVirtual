package es.umh.poo.TiendaVirtual.exceptions.generalExceptions;

/**
 * Excepción lanzada al recibirse querer ingresarse una cantidad negativa.
 * 
 * Unchecked Exception
 * Hereda de RuntimeException
 */
public class NegativeAmountException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public NegativeAmountException(String message) {
		super(message);
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public NegativeAmountException() {
		super("Las cantidades a solicitar no pueden ser negativas");
	}
}

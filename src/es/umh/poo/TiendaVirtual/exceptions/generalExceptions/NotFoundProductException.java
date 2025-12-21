package es.umh.poo.TiendaVirtual.exceptions.generalExceptions;

/**
 * Excepción lanzada al no encontrar el producto solicitado.
 * 
 * Unchecked Exception
 * Hereda de RuntimeException
 */
public class NotFoundProductException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public NotFoundProductException(String message) {
		super(message);
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public NotFoundProductException() {
		super("El producto que busca no se encuentra en la lista de productos.");
	}
}

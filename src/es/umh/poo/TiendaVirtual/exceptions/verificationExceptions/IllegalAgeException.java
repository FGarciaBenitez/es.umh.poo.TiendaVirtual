package es.umh.poo.TiendaVirtual.exceptions.verificationExceptions;

/**
 * Excepción lanzada al recibirse una edad no permitida.
 * 
 * Unchecked Exception
 * Hereda de IllegalArgumentException
 */
public class IllegalAgeException extends IllegalArgumentException{

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param message Mensaje a mostrar.
	 */
	public IllegalAgeException(String message) {
		super(message);
	}
	
	/**
	 * Constructor en caso de querer especifica el mensaje de error. (Overloaded)
	 * 
	 * @param age Edad límite de permisividad.
	 */
	public IllegalAgeException(int age) {
		super("El usuario debe ser mayor de " + age + "años");
	}
	
	/**
	 * Constructor en caso de querer dejar el mensaje por defecto. (Overloaded) 
	 */
	public IllegalAgeException() {
		super("No es válida la edad del usuario");
	}
}

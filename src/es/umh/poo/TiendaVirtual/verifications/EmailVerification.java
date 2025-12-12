package es.umh.poo.TiendaVirtual.verifications;

import es.umh.poo.TiendaVirtual.exceptions.verificationExceptions.IllegalEmailException;

/**
 * Clase para la verificación del mail
 */
public abstract class EmailVerification {
	
	// Identificador de que es un email.
	public static final CharSequence SPECIAL_MAIL_IDENTIFIER = "@";
	
	/**
	 * Verifica que sea una dirección email válida.
	 * 
	 * @param email Cadena a verificar.
	 */
	public static void isEmail(String email) {
		
		// Si no contiene el caracter identificador, lo invalida
		if(!email.contains(SPECIAL_MAIL_IDENTIFIER))
			throw new IllegalEmailException();
	}
}

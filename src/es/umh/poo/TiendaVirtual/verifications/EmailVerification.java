package es.umh.poo.TiendaVirtual.verifications;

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
	 * 
	 * @return Devuelve true si un email, false si no.
	 */
	public boolean isEmail(String email) {
		
		// Si no contiene el caracter identificador, lo invalida
		if(!email.contains(SPECIAL_MAIL_IDENTIFIER))
			return false;
		
		return true; // Si no hay invalidaciones, lo valida
	}
}

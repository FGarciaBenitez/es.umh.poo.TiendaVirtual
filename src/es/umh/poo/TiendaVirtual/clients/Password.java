package es.umh.poo.TiendaVirtual.clients;
import es.umh.poo.TiendaVirtual.interfaces.IEncryptable;
import java.security.MessageDigest;

/**
 * Clase Password dedicada al manejo de contraseñas.
 * 
 * @version 1.0
 * @since 1.0
 */
public class Password implements IEncryptable{
	
	/* ATRIBUTOS */
	private String cryptedPwd;
	
	/* OTROS METODOS */
	/**
	 * Método de implementación de encriptado con el algoritmo SHA-1.
	 * 
	 * @param data Dato a encriptar con el algoritmo SHA-1.
	 * 
	 * @return Devuelve el dato encriptado.
	 */
	public String encryptData(String data) {
		try {
			// Obtengo instancia del tipo de algoritmo
			MessageDigest msg = MessageDigest.getInstance("SHA-1");
			
			// Paso el dato a bytes
			byte[] msgInBytes = data.getBytes();
			
			// Digiero el dato en el algoritmo
			byte[] hashedBytes = msg.digest(msgInBytes);
			
			// Genero un StringBuilder para almacenar los bytes encriptados
			StringBuilder sb = new StringBuilder();
			for(byte b : hashedBytes) {
				sb.append(String.format("%02x", b));
			}
			
			// Paso el StringBuilder(Mutable) a String(Inmutable)
			String crypted = sb.toString();
			
			return crypted;
		} catch(Exception e) {
			//TODO Mejorar sistemas de exceptions
			return null;
		}
	}
	
	/* SETTERS */
	/**
	 * Método set de la contraseña.
	 * 
	 * @param pwdIN Contraseña ingresada.
	 */
	public void setPwd(String pwdIN) {
		// TODO (POSIBLE) Pedir contraseña para cambiar la contraseña
		// Sí o sí se encripta el dato
		this.cryptedPwd = encryptData(pwdIN);
	}
	
	/* GETTERS */
	/**
	 * Método get de la contraseña encriptada.
	 * 
	 * @return Devuelve la contraseña encriptada.
	 */
	public String getPwd() {
		// Contraseña original inaccesible
		return cryptedPwd;
	}
	
	/* BUILDERS */
	/**
	 * Constructor de la clase Password.
	 * 
	 * @param pwdIN Contraseña de entrada.
	 */
	public Password(String pwdIN) {
		setPwd(pwdIN);
	}
}

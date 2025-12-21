package es.umh.poo.TiendaVirtual.paymethods;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import es.umh.poo.TiendaVirtual.menu.ColorMenu;

/**
 * Clase abstracta de donde heredarán todos los métodos de pagos.
 */
public abstract class PayMethod {
	/* ABSTRACTAS */
	/**
	 * Método abstracto para pagar. Se implementarán en cada método de pago.
	 */
	public abstract void pay();
	
	/* CONCRETAS */
	/**
	 * Método de implementación de encriptado con el algoritmo SHA-1.
	 * 
	 * @param data Dato a encriptar con el algoritmo SHA-1.
	 * 
	 * @return Devuelve el dato encriptado.
	 */
	protected static String encryptData(String data) {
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
		}catch(NoSuchAlgorithmException eAlgorithm) {
			System.out.println(ColorMenu.RED + eAlgorithm.getMessage() + ColorMenu.RESET);
			return null;
		}catch(Exception e) {
			System.out.println(ColorMenu.RED + e.getMessage() + ColorMenu.RESET);
			return null;
		}
	}
}

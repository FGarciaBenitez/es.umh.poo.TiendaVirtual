package es.umh.poo.TiendaVirtual.verifications.paymethodVerifications;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.*;
import es.umh.poo.TiendaVirtual.menu.ColorMenu;

/**
 * Utilizada para las verificaciones de una tarjeta de crédito.
 */
public abstract class CreditCardVerification {
	
	private static final int MIN_LENGHT_NCARD = 14;
	private static final int MAX_LENGHT_NCARD = 16;
	
	/**
	 * Verifica que la fecha de expiración sea una fecha y que la tarjeta no esté
	 * caducada aún.
	 * 
	 * @param dateIN Fecha ingresada como cadena.
	 */
	public static void expireMonthVerification(String dateIN) {
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yyyy");
		
		try {
			LocalDate date = LocalDate.parse(dateIN, formatter);
			LocalDate nowDate = LocalDate.now(ZoneId.of("Europa/Madrid"));
			if(date.isAfter(nowDate))
				throw new ExpiredCardException();
		}catch(DateTimeException e) {
			System.out.println(ColorMenu.RED + e.getMessage() + ColorMenu.RESET);
		}
	}
	
	/**
	 * Verifica que la longitud del número de la tarjeta de crédito sea una longitud
	 * válida.
	 * 
	 * @param numberCardIN Número de la tarjeta de crédito a verificar como cadena.
	 */
	public static void numberCardVerification(String numberCardIN) {
		int numberCardLenght = numberCardIN.length();
		
		if((numberCardLenght < MIN_LENGHT_NCARD) || (numberCardLenght > MAX_LENGHT_NCARD))
			throw new InvalidNumberCardException();
	}
}

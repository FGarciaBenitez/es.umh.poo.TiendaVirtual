package es.umh.poo.TiendaVirtual.verifications;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * Clase utilizada para las verificaciones de fechas
 */
public abstract class DateVerification {
	
	// Edad admitida para validación de fecha
	public static final int ADMITTED_YEARS_OLD = 18;
	
	// Margen admitido de días hasta la expiración del producto
	public static final int ADMITTED_EXPIRE_DAYS = 20;
	
	/**
	 * Verifica que un cadena sea una fecha válida.
	 * 
	 * @param date Cadena a verificar.
	 * 
	 * @return Devuelve un LocalDate si es una fecha válida y null si no lo es.
	 * 
	 * 
	 */
	public LocalDate validateDate(String datestr) {
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		try {
			LocalDate date = LocalDate.parse(datestr, formatter);
			return date;
		}catch(DateTimeException e) {
			System.out.println("No es válida la fecha ingresada");
			return null;
		}
	}
	
	/**
	 * Verifica que la fecha de nacimiento pueda ser una fecha de nacimiento coherente.
	 * 
	 * @param date Cadena a verificar.
	 * 
	 * @return Devuelve un booleano, true si es una fecha coherente y false si no lo es.
	 */
	public boolean validateBirth(String datestr) {
		
		// Extraigo la fecha válida desde la cadena
		LocalDate date = validateDate(datestr);
		
		if(date == null) // Si la fecha no era válida devuelvo falso
			return false;

		// Extraigo la fecha de nacimiento más cercana válida para cumplir requisito de edad.
		LocalDate validBirthDate = LocalDate.now(ZoneId.of("Europa/Madrid"))
											.minusYears(ADMITTED_YEARS_OLD);
		
		
		if(date.isAfter(validBirthDate)) // Si la fecha es más reciente que la fecha 
			return false;				 // más reciente válida, es inválida la fecha.
		
		return true; // Si no hay invalidaciones, es válido
	}
	
	/**
	 * Verifica que la fecha de expiración pueda ser una fecha de expiración coherente.
	 * 
	 * @param date Cadena a verificar.
	 * 
	 * @return Devuelve un booleano, true si es una fecha coherente y false si no lo es.
	 */
	public boolean validateExpire(String datestr) {
		
		// Extraigo la fecha válida desde la cadena
		LocalDate date = validateDate(datestr);
		
		if(date == null) // Si la fecha no era válida devuelvo falso
			return false;
		
		// Extraigo la fecha de nacimiento más cercana válida para cumplir requisito de edad.
		LocalDate validExpireDate = LocalDate.now(ZoneId.of("Europa/Madrid")).plusDays(ADMITTED_EXPIRE_DAYS);
		
		if(date.isBefore(validExpireDate)) // Si la expiración es menor a la admitida
			return false;				   // invalido la fecha.
		
		return true; // Si no hay invalidaciones, es válido
	}
	
	/**
	 * Verifica que la fecha de alta pueda ser una fecha de alta coherente.
	 * 
	 * @param date Cadena a verificar.
	 * 
	 * @return Devuelve un booleano, true si es una fecha coherente y false si no lo es.
	 */
	public boolean validateSign(String datestr) {

		// Extraigo la fecha válida desde la cadena
		LocalDate date = validateDate(datestr);
		
		if(date == null) // Si la fecha no era válida devuelvo falso
			return false;
		
		// Extraigo la fecha de nacimiento más cercana válida para cumplir requisito de edad.
		LocalDate validSignDate = LocalDate.now(ZoneId.of("Europa/Madrid"));
		
		if(date.isAfter(validSignDate)) // Si el alta no es una fecha pasada
			return false;				// invalido la fecha.
		
		return true; // Si no hay invalidaciones, es válido
	}
}

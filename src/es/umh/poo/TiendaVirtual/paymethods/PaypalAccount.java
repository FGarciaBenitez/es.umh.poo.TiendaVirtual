package es.umh.poo.TiendaVirtual.paymethods;


import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.IllegalSignException;
import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.VoidSignUpDateException;
import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.VoidUserException;
import es.umh.poo.TiendaVirtual.menu.ColorMenu;
import es.umh.poo.TiendaVirtual.verifications.DateVerification;

/**
 * Clase para el manejo de una cuenta de Paypal.
 */
public class PaypalAccount extends PayMethod  {

	/* ATRIBUTOS */
	private String user;
	private String signUpDate;
	
	/* SETTERS */
	/**
	 * Método set del código de usuario de la cuenta de Paypal.
	 * 
	 * @param userIN Usuario de la cuenta de Paypal.
	 * 
	 * @throws VoidUserException Excepción lanzada para usuarios vacíos.
	 */
	public void setUser(String userIN) throws VoidUserException{
		if(userIN.length() == 0)
			throw new VoidUserException();
		this.user = userIN;
	}
	
	/**
	 * Método set de la fecha de alta de la cuenta de Paypal.
	 * 
	 * @param signUpDateIN Fecha de alta de la cuenta de Paypal.
	 * 
	 * @throws IllegalSignException Excepción para fechas de alta inválidas.
	 * @throws VoidSignUpDateException Excepción lanzada para fechas de alta vacías.
	 */
	public void setSignUpDate(String signUpDateIN) throws IllegalSignException,
														  VoidSignUpDateException{
		if(signUpDateIN.length() == 0)
			throw new VoidSignUpDateException();
		// Verifica que la fecha de alta de la cuenta sea válida, sino lanza una excepción
		DateVerification.validateSign(signUpDateIN);
		this.signUpDate = signUpDateIN;
	}
	
	/* GETTERS */
	/**
	 * Método get del código de usuario de la cuenta Paypal.
	 * 
	 * @return Devuelve el nombre de usuario de la cuenta de Paypal.
	 */
	public String getUser() {
		return user;
	}
	
	/**
	 * Método get de la fecha de alta de la cuenta Paypal.
	 * 
	 * @return Devuelve la fecha de alta de la cuenta de Paypal.
	 */
	public String getSignUpDate() {
		return signUpDate;
	}
	
	/* BUILDERS */
	/**
	 * Método constructor de la cuenta de Paypal.
	 */
	public PaypalAccount() {
	}
	
	/* OTHERS */
	/**
	 * Método encargado de efectuar el pago.
	 */
	public void pay() {
		System.out.println(ColorMenu.GREEN + "Se efectuó correctamente el pago con cuenta de Paypal" + ColorMenu.RESET);
	}
}

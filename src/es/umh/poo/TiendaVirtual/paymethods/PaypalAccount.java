package es.umh.poo.TiendaVirtual.paymethods;

/**
 * Clase pra el trato de una cuenta de Paypal.
 */
public class PaypalAccount extends PayMethod  {

	/* ATRIBUTOS */
	private String user;
	private String signUpDate;
	
	/* SETTERS */
	/**
	 * Método set del usuario de la cuenta de Paypal.
	 * 
	 * @param userIN Usuario de la cuenta de Paypal.
	 */
	public void setUser(String userIN) {
		userIN = encryptData(userIN);
		this.user = userIN;
	}
	
	/**
	 * Método set de la fecha de alta de la cuenta de Paypal.
	 * 
	 * @param userIN Fecha de alta de la cuenta de Paypal.
	 */
	public void setSignUpDate(String signUpDateIN) {
		//TODO Verificar fecha
		signUpDateIN = encryptData(signUpDateIN);
		this.signUpDate = signUpDateIN;
	}
	
	/* GETTERS */
	/**
	 * Método get del nombre de usuario de la cuenta Paypal.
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
	 * Método constructor de la clase.
	 * 
	 * @param userIN Ingreso del usuario de la cuenta de Paypal.
	 * @param signUpDateIN Ingreso de la fecha de alta de Paypal.
	 */
	public PaypalAccount(String userIN, String signUpDateIN) {
		setUser(userIN);
		setSignUpDate(signUpDateIN);
	}
	
	/* OTHERS */
	/**
	 * Método encargado de efectuar el pago.
	 */
	public void pay() {
		//TODO Método pagar
	}
}

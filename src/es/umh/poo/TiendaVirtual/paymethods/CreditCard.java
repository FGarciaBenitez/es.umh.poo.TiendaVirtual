package es.umh.poo.TiendaVirtual.paymethods;

/**
 * Clase utilizada para tratar una tarjeta de crédito
 */
public class CreditCard extends PayMethod {
	
	/* ATRIBUTOS */
	private String holder;
	private String numberCard;
	private String expireDate;
	private String cvcCode;
	
	/* SETTERS */
	/**
	 * Método set del código cvc.
	 * 
	 * @param cvcCode Código cvc.
	 */
	private void setCvcCode(String cvcCodeIN) {
		//TODO Evaluar excepciones
		this.cvcCode = cvcCodeIN;
	}
	
	/**
	 * Método set de la fecha de expiración de la tarjeta.
	 * 
	 * @param expireDate Fecha de expiración de la tarjeta.
	 */
	private void setExpireDate(String expireDateIN) {
		//TODO Evaluar excepciones
		this.expireDate = expireDateIN;
	}
	
	/**
	 * Método set del número de la tarjeta.
	 * 
	 * @param numberCard Número de la tarjeta.
	 */
	private void setNumberCard(String numberCardIN) {
		//TODO Evaluar excepciones
		this.numberCard = numberCardIN;
	}
	
	/**
	 * Método set del titular de la tarjeta.
	 * 
	 * @param holder Titular de la tarjeta.
	 */
	private void setHolder(String holderIN) {
		this.holder = holderIN;
	}
	
	/* GETTERS */
	/**
	 * Método get al código CVC.
	 * 
	 * @return Devuelve el código CVC.
	 */
	private String getCvcCode() {
		return encryptData(cvcCode);
	}
	
	/**
	 * Método get a la fecha de expiración.
	 * 
	 * @return Devuelve la fecha de expiración.
	 */
	private String getExpireDate() {
		return encryptData(expireDate);
	}
	
	/**
	 * Método get al número de la tarjeta.
	 * 
	 * @return Devuelve el número de la tarjeta.
	 */
	private String getNumberCard() {
		return encryptData(numberCard);
	}
	
	/**
	 * Método get al titular de la tarjeta.
	 * 
	 * @return Devuelve el titular de la tarjeta.
	 */
	private String getHolder() {
		return encryptData(holder);
	}
	
	/* BUILDERS */
	/**
	 * Método constructor de la tarjeta de crédito.
	 * 
	 * @param holderIN Titular de la tarjeta.
	 * @param numberCardIN Número de la tarjeta.
	 * @param expireDateIN Fecha de expirado de la tarjeta.
	 * @param cvcCodeIN Código CVC de la tarjeta.
	 */
	public CreditCard(String holderIN, String numberCardIN, String expireDateIN, String cvcCodeIN) {
		setHolder(holderIN);
		setNumberCard(numberCardIN);
		setExpireDate(expireDateIN);
		setCvcCode(cvcCodeIN);
	}
	
	/* OTHERS */
	/**
	 * Método encargado de efectuar el pago.
	 */
	public void pay() {
		//TODO Método pagar
	}
}

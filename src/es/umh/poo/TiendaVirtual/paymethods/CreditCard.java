package es.umh.poo.TiendaVirtual.paymethods;


import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.ExpiredCardException;
import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.InvalidNumberCardException;
import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.VoidCVCException;
import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.VoidExpireDateException;
import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.VoidHolderException;
import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.VoidNumberCardException;
import es.umh.poo.TiendaVirtual.menu.ColorMenu;
import es.umh.poo.TiendaVirtual.verifications.paymethodVerifications.CreditCardVerification;

/**
 * Clase utilizada para el manejo una tarjeta de crédito.
 */
public class CreditCard extends PayMethod {
	
	/* ATRIBUTOS */
	private String holder;
	private String numberCard;
	private String expireDate;
	private String cvcCode;
	
	/* SETTERS */
	/**
	 * Método set del código cvc de la tarjeta de crédito. No puede recibir un valor vacío. El valor es almacenado encriptado.
	 * 
	 * @param cvcCodeIN Código cvc de la tarjeta de crédito.
	 * 
	 * @throws VoidCVCException Excepción lanzada al recibir el código cvc vacío.
	 */
	public void setCvcCode(String cvcCodeIN) throws VoidCVCException {
		if(cvcCodeIN.length() == 0)
			throw new VoidCVCException();
		this.cvcCode = encryptData(cvcCodeIN);
	}
	
	/**
	 * Método set de la fecha de expiración de la tarjeta de crédito. No puede recibir un valor vacío. El valor es almacenado encriptado.
	 * 
	 * @param expireDateIN Fecha de expiración de la tarjeta de crédito.
	 * 
	 * @throws ExpiredCardException Excepción lanzada al ingresar tarjetas de crédito expiradas.
	 * @throws VoidExpireDateException Excepción lanzada al recibir fechas de caducidad vacías.
	 */
	public void setExpireDate(String expireDateIN) throws ExpiredCardException,
														  VoidExpireDateException{
		if(expireDateIN.length() == 0)
			throw new VoidExpireDateException();
		// Verifica que el mes de expiración de la tarjeta sea válida, sino lanza una excepción
		CreditCardVerification.expireMonthVerification(expireDateIN);
		this.expireDate = encryptData(expireDateIN);
	}
	
	/**
	 * Método set del número de la tarjeta de crédito. No puede recibir un valor vacío. El valor es almacenado encriptado.
	 * 
	 * @param numberCardIN Número de la tarjeta de crédito.
	 * 
	 * @throws InvalidNumberCardException Excepción lanzada por números de tarjeta inválidos.
	 * @throws VoidNumberCardException Excepción lanzada al recibir números de tarjeta vacíos.
	 */
	public void setNumberCard(String numberCardIN) throws InvalidNumberCardException,
														  VoidNumberCardException{
		if(numberCardIN.length() == 0)
			throw new VoidNumberCardException();
		// Verifica que el número de la tarjeta sea válido, sino lanza una excepción
		CreditCardVerification.numberCardVerification(numberCardIN);
		this.numberCard = numberCardIN;
	}
	
	/**
	 * Método set del titular de la tarjeta de crédito. No puede recibir un valor vacío. El valor es almacenado encriptado.
	 * 
	 * @param holderIN Titular de la tarjeta de crédito.
	 * 
	 * @throws VoidHolderException Excepción lanzada al recibir un titular vacío.
	 */
	public void setHolder(String holderIN) throws VoidHolderException{
		if(holderIN.length() == 0)
			throw new VoidHolderException();
		this.holder = encryptData(holderIN);
	}
	
	/* GETTERS */
	/**
	 * Método get al código CVC de la tarjeta de crédito.
	 * 
	 * @return Devuelve el código CVC de la tarjeta de crédito.
	 */
	public String getCvcCode() {
		return cvcCode;
	}
	
	/**
	 * Método get a la fecha de expiración de la tarjeta de crédito.
	 * 
	 * @return Devuelve la fecha de expiración de la tarjeta de crédito.
	 */
	public String getExpireDate() {
		return expireDate;
	}
	
	/**
	 * Método get al número de la tarjeta de crédito. Se tapan los primeros 10 dígitos.
	 * 
	 * @return Devuelve el número de la tarjeta de la tarjeta de crédito.
	 */
	public String getNumberCard() {
		return "**********" + numberCard.substring(10);
	}
	
	/**
	 * Método get al titular de la tarjeta de crédito.
	 * 
	 * @return Devuelve el titular de la tarjeta de crédito.
	 */
	public String getHolder() {
		return holder;
	}
	
	/* BUILDERS */
	/**
	 * Método constructor de la tarjeta de crédito.
	 */
	public CreditCard(){
	}
	
	/* OTHERS */
	/**
	 * Método encargado de efectuar el pago.
	 */
	public void pay() {
		System.out.println(ColorMenu.GREEN + "Se efectuó correctamente el pago con tarjeta de crédito" + ColorMenu.RESET);
	}
}

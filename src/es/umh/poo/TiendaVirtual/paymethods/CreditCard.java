package es.umh.poo.TiendaVirtual.paymethods;

import java.util.Scanner;

import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.ExpiredCardException;
import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.InvalidNumberCardException;
import es.umh.poo.TiendaVirtual.verifications.paymethodVerifications.CreditCardVerification;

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
		this.cvcCode = encryptData(cvcCodeIN);;
	}
	
	/**
	 * Método set de la fecha de expiración de la tarjeta.
	 * 
	 * @param expireDate Fecha de expiración de la tarjeta.
	 */
	private void setExpireDate(String expireDateIN) {
		CreditCardVerification.expireMonthVerification(expireDateIN);
		this.expireDate = encryptData(expireDateIN);
	}
	
	/**
	 * Método set del número de la tarjeta.
	 * 
	 * @param numberCard Número de la tarjeta.
	 */
	private void setNumberCard(String numberCardIN) {
		CreditCardVerification.numberCardVerification(numberCardIN);
		this.numberCard = encryptData(numberCardIN);
	}
	
	/**
	 * Método set del titular de la tarjeta.
	 * 
	 * @param holder Titular de la tarjeta.
	 */
	private void setHolder(String holderIN) {
		this.holder = encryptData(holderIN);
	}
	
	/* GETTERS */
	/**
	 * Método get al código CVC.
	 * 
	 * @return Devuelve el código CVC.
	 */
	public String getCvcCode() {
		return cvcCode;
	}
	
	/**
	 * Método get a la fecha de expiración.
	 * 
	 * @return Devuelve la fecha de expiración.
	 */
	public String getExpireDate() {
		return expireDate;
	}
	
	/**
	 * Método get al número de la tarjeta.
	 * 
	 * @return Devuelve el número de la tarjeta.
	 */
	public String getNumberCard() {
		return numberCard;
	}
	
	/**
	 * Método get al titular de la tarjeta.
	 * 
	 * @return Devuelve el titular de la tarjeta.
	 */
	public String getHolder() {
		return holder;
	}
	
	/* BUILDERS */
	/**
	 * Método constructor de la tarjeta de crédito.
	 * 
	 * @param holderIN Titular de la tarjeta.
	 * @param numberCardIN Número de la tarjeta.
	 * @param expireDateIN Fecha de expirado de la tarjeta.
	 * @param cvcCodeIN Código CVC de la tarjeta.
	 * 
	 * @throws ExpiredCardException Excepción lanzada al ingresar tarjetas de crédito expiradas.
	 * @throws InvalidNumberCardException Excepciónlanzada por números de tarjeta inválidos.
	 */
	private CreditCard(String holderIN, 
					  String numberCardIN, 
					  String expireDateIN, 
					  String cvcCodeIN) throws ExpiredCardException,
											   InvalidNumberCardException{
		setHolder(holderIN);
		setNumberCard(numberCardIN);
		setExpireDate(expireDateIN);
		setCvcCode(cvcCodeIN);
	}
	
	/* OTHERS */
	/**
	 * Método para inicializar e instanciar una tarjeta de crédito de manera controlada.
	 * 
	 * @param holderIN Titular de la tarjeta de crédito.
	 * @param numberCardIN Número de la tarjeta de crédito.
	 * @param expireDateIN Fecha de expiración de la tarjeta de crédito.
	 * @param cvcCodeIN Código CVC de la tarjeta de crédito.
	 * 
	 * @return Devuelve la tarjeta de crédito válida.
	 */
	public CreditCard addCreditCard(String holderIN, 
			  						String numberCardIN, 
			  						String expireDateIN, 
			  						String cvcCodeIN) {
		CreditCard card = null;
		boolean isWrong;
		Scanner scanner = new Scanner(System.in);
		
		do {
			isWrong = false;
			try {
				card = new CreditCard(holderIN, 
						  			  numberCardIN, 
						  			  expireDateIN, 
						  			  cvcCodeIN);
				return card;
			}catch(InvalidNumberCardException eNumberCard) {
				isWrong = true;
				System.out.println("Reingresar una tarjeta que sea válida\n");
				
				System.out.println("Titular de la tarjeta: ");
				holderIN = scanner.nextLine().trim();
				System.out.println("Número de la tarjeta: ");
				numberCardIN = scanner.nextLine().trim();
				System.out.println("Fecha de expiración: ");
				expireDateIN = scanner.nextLine().trim();
				System.out.println("Cvc Code: ");
				cvcCodeIN = scanner.nextLine().trim();
			}catch(ExpiredCardException eExpiration) {
				isWrong = true;
				System.out.println("Reingresar una tarjeta que no haya caducado.\n");
				
				System.out.println("Titular de la tarjeta: ");
				holderIN = scanner.nextLine().trim();
				System.out.println("Número de la tarjeta: ");
				numberCardIN = scanner.nextLine().trim();
				System.out.println("Fecha de expiración: ");
				expireDateIN = scanner.nextLine().trim();
				System.out.println("Cvc Code: ");
				cvcCodeIN = scanner.nextLine().trim();
			}
		}while(isWrong);
		
		scanner.close();
		return card;
	}
	
	/**
	 * Método encargado de efectuar el pago.
	 */
	public void pay() {
		System.out.println("Se efectuó correctamente el pago");
	}
}

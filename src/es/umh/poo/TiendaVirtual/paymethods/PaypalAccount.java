package es.umh.poo.TiendaVirtual.paymethods;

import java.util.Scanner;

import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.IllegalSignException;
import es.umh.poo.TiendaVirtual.verifications.DateVerification;

/**
 * Clase pra el trato de una cuenta de Paypal.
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
	 */
	public void setUser(String userIN) {
		this.user = encryptData(userIN);
	}
	
	/**
	 * Método set de la fecha de alta de la cuenta de Paypal.
	 * 
	 * @param userIN Fecha de alta de la cuenta de Paypal.
	 */
	public void setSignUpDate(String signUpDateIN) {
		DateVerification.validateSign(signUpDateIN);
		this.signUpDate = encryptData(signUpDateIN);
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
	 * Método constructor de la clase.
	 * 
	 * @param userIN Ingreso del código de usuario de la cuenta de Paypal.
	 * @param signUpDateIN Ingreso de la fecha de alta de Paypal.
	 */
	public PaypalAccount(String userIN, 
						 String signUpDateIN) throws IllegalSignException{
		setUser(userIN);
		setSignUpDate(signUpDateIN);
	}
	
	/* OTHERS */
	public PaypalAccount addPaypalAccount(String userIN,
										  String signUpDateIN) {
		PaypalAccount account = null;
		boolean isWrong;
		Scanner scanner = new Scanner(System.in);
		
		do {
			isWrong = false;
			try {
				account = new PaypalAccount(userIN, signUpDateIN);
				return account;
			}catch(IllegalSignException eSignDate){
				isWrong = true;
				System.out.println("La cuenta no es válida. Debe reingresarla.\n");
				
				System.out.println("Código de usuario: ");
				userIN = scanner.nextLine().trim();
				System.out.println("Fecha de alta: ");
				signUpDateIN = scanner.nextLine().trim();
			}
		}while(isWrong);
		
		scanner.close();
		return account;
	}
	
	/**
	 * Método encargado de efectuar el pago.
	 */
	public void pay() {
		//TODO Método pagar
	}
}

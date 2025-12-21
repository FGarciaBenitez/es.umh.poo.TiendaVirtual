package es.umh.poo.TiendaVirtual.clients;

import java.util.ArrayList;

import es.umh.poo.TiendaVirtual.exceptions.clientExceptions.*;
import es.umh.poo.TiendaVirtual.exceptions.generalExceptions.IllegalDateException;
import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.IllegalSignException;
import es.umh.poo.TiendaVirtual.exceptions.productExceptions.IllegalExpireException;
import es.umh.poo.TiendaVirtual.paymethods.CreditCard;
import es.umh.poo.TiendaVirtual.paymethods.PayMethod;
import es.umh.poo.TiendaVirtual.paymethods.PaypalAccount;
import es.umh.poo.TiendaVirtual.purchases.Purchase;
import es.umh.poo.TiendaVirtual.verifications.DateVerification;
import es.umh.poo.TiendaVirtual.verifications.paymethodVerifications.CreditCardVerification;

/**
 * Clase para los clientes frecuentes.
 */
public class OftenClient extends Client{

	/* ATRIBUTOS */
	private Password password;
	private String birthDay;
	private ArrayList<Purchase> purchaseList;
	private ArrayList<PayMethod> payMList;
	private ArrayList<String> addrList;
	
	/* SETTERS */
	/**
	 * Método set para la lista de direcciones del cliente.
	 * 
	 * @param addrListIN Lista de direcciones.
	 */
	public void setAddrList(ArrayList<String> addrListIN) {
		this.addrList = addrListIN;
	}

	/**
	 * Método set para la lista de formas de pago del cliente.
	 * 
	 * @param payMListIN Lista de formas de pago.
	 */
	public void setPayMList(ArrayList<PayMethod> payMListIN) {
		this.payMList = payMListIN;
	}

	/**
	 * Método set para la lista de compras hechas por el cliente.
	 * 
	 * @param purchaseListIN Lista de compras.
	 */
	public void setPurchaseList(ArrayList<Purchase> purchaseListIN) {
		this.purchaseList = purchaseListIN;
	}

	/**
	 * Método set para la fecha de nacimiento del cliente.
	 * 
	 * @param birthDayIN Fecha de nacimiento del cliente.
	 * 
	 * @throws IllegalAgeException Excepción sobre los ingresos de usuarios de edades no válidas.
	 * @throws IllegalDateException Excepción sobre el ingreso de fechas no válidas.
	 */
	public void setBirthDay(String birthDayIN) throws IllegalAgeException, 
	  												  IllegalDateException{
		DateVerification.validateBirth(birthDayIN);
		this.birthDay = birthDayIN;
	}

	/**
	 * Método set de la contraseña del cliente.
	 * 
	 * @param passwordIN Contraseña del cliente.
	 * 
	 * @throws IllegalPasswordException Excepción sobre los ingresos no válidos de contraseñas.
	 */
	public void setPassword(String passwordIN) throws IllegalPasswordException{
		if(password == null) {
			Password pwd = new Password(passwordIN);
			this.password = pwd;
		}else {
			password.setPwd(passwordIN);
		}
	}

	/* GETTERS */
	/**
	 * Método get de la lista de direcciones.
	 * 
	 * @return Devuelve la lista de direcciones guardadas del cliente.
	 */
	public ArrayList<String> getAddrList() {
		if(addrList == null)
			addrList = new ArrayList<String>();
		return addrList;
	}

	/**
	 * Método get de la lista de formas de pago.
	 * 
	 * @return Devuelve la lista de formas de pago guardadas por el cliente.
	 */
	public ArrayList<PayMethod> getPayMList() {
		if(payMList == null)
			payMList = new ArrayList<PayMethod>();
		return payMList;
	}

	/**
	 * Método get de la lista de compras.
	 * 
	 * @return Devuelve la lista de compras realizadas por el cliente.
	 */
	public ArrayList<Purchase> getPurchaseList() {
		if(purchaseList == null)
			purchaseList = new ArrayList<Purchase>();
		return purchaseList;
	}

	/**
	 * Método get de la fecha de nacimiento.
	 * 
	 * @return Devuelve la fecha de nacimiento del cliente.
	 */
	public String getBirthDay() {
		return birthDay;
	}

	/**
	 * Método get de la contraseña.
	 * 
	 * @return Devuelve la contraseña del cliente.
	 */
	public String getPassword() {
		return password.getPwd();
	}
	
	/* BUILDERS */
	/**
	 * Constructor de la clase de los clientes frecuentes.
	 */
	public OftenClient(){
		setType(this.getClass().getName());
	}

	/* OTHERS */
	
	/**
	 * Agregar una compra a la lista de compras del cliente.
	 * 
	 * @param purchaseIN Compra a agregar.
	 */
	public void addPurchase(Purchase purchaseIN) {
		if(purchaseList == null)
			purchaseList = new ArrayList<Purchase>();
		purchaseList.add(purchaseIN);
	}
	
	/**
	 * Agregar una forma de pago al cliente.
	 * 
	 * @param payMethodIN Forma de pago a agregar.
	 * 
	 * @throws IllegalExpireException Excepción sobre el ingreso de métodos de pago expirados.
	 * @throws IllegalSignException Excepción sobre el ingreso de fechas de alta de paypal no válidas.
	 */
	public void addPayMethod(PayMethod payMethodIN) throws IllegalExpireException, 
	  													   IllegalSignException{
		// Verifico validez de tarjeta de crédito
		if(payMethodIN instanceof CreditCard) {
			CreditCardVerification.numberCardVerification(((CreditCard) payMethodIN).getNumberCard());
			CreditCardVerification.expireMonthVerification(((CreditCard) payMethodIN).getExpireDate());
		}
		
		// Verifico validez de cuenta de paypal
		if(payMethodIN instanceof PaypalAccount)
			DateVerification.validateSign(((PaypalAccount) payMethodIN).getSignUpDate());
			
		if(payMList == null)
			payMList = new ArrayList<PayMethod>();
		payMList.add(payMethodIN);
	}
	
	/**
	 * Agregar una dirección de entrega al cliente.
	 * 
	 * @param addressIN Dirección a agregar.
	 */
	public void addAddress(String addressIN) {
		if(addrList == null)
			addrList = new ArrayList<String>();
		addrList.add(addressIN);
	}
	
	//TODO Métodos de recuperación de persistencias.
}

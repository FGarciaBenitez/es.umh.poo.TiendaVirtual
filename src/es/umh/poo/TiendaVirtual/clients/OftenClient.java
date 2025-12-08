package es.umh.poo.TiendaVirtual.clients;

import java.util.ArrayList;

import es.umh.poo.TiendaVirtual.paymethods.PayMethod;

/**
 * Clase para los clientes frecuentes.
 */
public class OftenClient extends Client{

	/* ATRIBUTOS */
	private Password password;
	private String birthDay;
	private ArrayList<Purchase> purchaseList;
	private ArrayList<PayMethod> payMList;
	private ArrayList<Address> addrList;
	
	/* SETTERS */
	/**
	 * Método set para la lista de direcciones del cliente.
	 * 
	 * @param addrListIN Lista de direcciones.
	 */
	public void setAddrList(ArrayList<Address> addrListIN) {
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
	 */
	public void setBirthDay(String birthDayIN) {
		//TODO Verificación de fecha
		this.birthDay = birthDayIN;
	}

	/**
	 * Método set de la contraseña del cliente.
	 * 
	 * @param passwordIN Contraseña del cliente.
	 */
	public void setPassword(Password passwordIN) {
		this.password = passwordIN;
	}

	/* GETTERS */
	/**
	 * Método get de la lista de direcciones.
	 * 
	 * @return Devuelve la lista de direcciones guardadas del cliente.
	 */
	public ArrayList<Address> getAddrList() {
		return addrList;
	}

	/**
	 * Método get de la lista de formas de pago.
	 * 
	 * @return Devuelve la lista de formas de pago guardadas por el cliente.
	 */
	public ArrayList<PayMethod> getPayMList() {
		return payMList;
	}

	/**
	 * Método get de la lista de compras.
	 * 
	 * @return Devuelve la lista de compras realizadas por el cliente.
	 */
	public ArrayList<Purchase> getPurchaseList() {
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
	public Password getPassword() {
		return password;
	}
	
	/* BUILDERS */
	/**
	 * Constructor de la clase de los clientes frecuentes.
	 * 
	 * @param emailIN Mail del cliente.
	 * @param nameIN Nombre del cliente.
	 * @param surnameIN Apellido del cliente.
	 * @param addressIN Dirección del cliente.
	 * @param passwordIN Contraseña del cliente.
	 * @param birthDayIN Fecha de nacimiento del cliente.
	 */
	public OftenClient(String emailIN, String nameIN, String surnameIN, Address addressIN, Password passwordIN, String birthDayIN) {
		super(emailIN, nameIN, surnameIN, addressIN);
	}

	/* OTHERS */
	//TODO Métodos de recuperación de persistencias.
}

package es.umh.poo.TiendaVirtual.clients;

import es.umh.poo.TiendaVirtual.exceptions.verificationExceptions.*;
import es.umh.poo.TiendaVirtual.paymethods.PayMethod;

/**
 * Clase para los clientes ocasionales.
 */
public class RarelyClient extends Client{
	
	/* ATRIBUTOS */
	private PayMethod payMethod;
	
	/* SETTERS */
	/**
	 * Método set de la forma de pago.
	 * 
	 * @param payMethodIN Forma de pago.
	 */
	public void setPayMethod(PayMethod payMethodIN) {
		this.payMethod = payMethodIN;
	}
	
	/* GETTERS */
	/**
	 * Método get de la forma de pago.
	 * 
	 * @return Devuelve la forma de pago.
	 */
	public PayMethod getPayMethod() {
		// TODO Exceptions del PayMethod
		return payMethod;
	}
	
	/**
	 * Constructor de la clase de los clientes ocasionales.
	 * 
	 * @param emailIN Mail del cliente.
	 * @param nameIN Nombre del cliente.
	 * @param surnameIN Apellido del cliente.
	 * @param addressIN Dirección del cliente.
	 * @param payMethodIN Forma de pago del cliente.
	 */
	public RarelyClient(String emailIN, 
						String nameIN, 
						String surnameIN, 
						String addressIN,
						PayMethod payMethodIN) throws IllegalDateException, 
													  IllegalAgeException, 
													  IllegalExpireException, 
													  IllegalSignException{
		instanceClient(emailIN, nameIN, surnameIN, addressIN);
		setPayMethod(payMethodIN);
	}
	
}

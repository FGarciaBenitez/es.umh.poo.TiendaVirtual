package es.umh.poo.TiendaVirtual.clients;

import es.umh.poo.TiendaVirtual.paymethods.PayMethod;

/**
 * Clase para los clientes ocasionales.
 */
public class RarelyClient extends Client{
	
	/* ATRIBUTOS */
	private PayMethod payMethod;
	
	/* SETTERS */
	/**
	 * Método set de la forma de pago del cliente.
	 * 
	 * @param payMethodIN Forma de pago del cliente.
	 */
	public void setPayMethod(PayMethod payMethodIN) {
		this.payMethod = payMethodIN;
	}
	
	/* GETTERS */
	/**
	 * Método get de la forma de pago del cliente.
	 * 
	 * @return Devuelve la forma de pago del cliente.
	 */
	public PayMethod getPayMethod() {
		return payMethod;
	}
	
	/* BUILDERS */
	/**
	 * Constructor de la clase de los clientes ocasionales.
	 */
	public RarelyClient(){
	}
	
	/* OTHERS */
}

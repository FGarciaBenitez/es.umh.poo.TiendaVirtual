package es.umh.poo.TiendaVirtual.clients;

import java.util.Scanner;

import es.umh.poo.TiendaVirtual.exceptions.clientExceptions.*;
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
		return payMethod;
	}
	
	/* BUILDERS */
	/**
	 * Constructor de la clase de los clientes ocasionales.
	 * 
	 * @param nameIN Nombre del invitado.
	 */
	public RarelyClient(String nameIN) throws IllegalNameException{
		setName(nameIN);
	}
	
	/* OTHERS */
	/**
	 * Método para instanciar e inicializar un cliente invitado.
	 * 
	 * @param nameIN Nombre del invitado.
	 */
	public RarelyClient initializeGuest(String nameIN) {
		
		RarelyClient client = null;
		boolean isWrong;
		Scanner scanner = new Scanner(System.in);
		
		do {
			isWrong = false;
			try {
				client = new RarelyClient(nameIN);
				return client;
			}catch(IllegalNameException eName) {
				isWrong = true;
				System.out.println("Reingresar nombre: ");
				nameIN = scanner.nextLine().trim();
			}
		}while(isWrong);
		
		scanner.close();
		return client;
	}
}

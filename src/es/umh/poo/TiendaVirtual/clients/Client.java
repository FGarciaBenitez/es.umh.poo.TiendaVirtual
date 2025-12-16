package es.umh.poo.TiendaVirtual.clients;

import es.umh.poo.TiendaVirtual.exceptions.clientExceptions.*;
import es.umh.poo.TiendaVirtual.verifications.EmailVerification;

/**
 * Clase Client dedicada a los clientes generales de la Tienda.
 */
public abstract class Client {
	
	/* ATRIBUTOS */
	private String email;
	private String name;
	private String surname;
	private String address;
	
	public String clientType;
	
	/* SETTERS */
	/**
	 * Método set para la dirección, requiere un objeto del tipo Address.
	 * 
	 * @param address Dirección como objeto tipo Address.
	 */
	public void setAddress(String addressIN) {
		if(addressIN.length() == 0)
			throw new IllegalAddressException();
		this.address = addressIN;
	}
	
	/**
	 * Método set para el apellido del cliente.
	 * 
	 * @param surname Apellido del cliente.
	 */
	public void setSurname(String surnameIN) {
		if(surnameIN.length() == 0)
			throw new IllegalSurnameException();
		this.surname = surnameIN;
	}
	
	/**
	 * Método set para el nombre del cliente.
	 * 
	 * @param name Nombre del cliente.
	 */
	public void setName(String nameIN) {
		if(nameIN.length() == 0)
			throw new IllegalNameException();
		this.name = nameIN;
	}
	
	/**
	 * Método set para el email del cliente.
	 * 
	 * @param email Email del cliente.
	 */
	public void setEmail(String emailIN){
		EmailVerification.isEmail(emailIN);
		this.email = emailIN;
	}

	/* GETTERS */
	/**
	 * Método get de la dirección.
	 * 
	 * @return Devuelve el objeto Address del cliente.
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * Método get del apellido.
	 * 
	 * @return Devuelve el apellido del cliente.
	 */
	public String getSurname() {
		return surname;
	}

	/**
	 * Método get del nombre.
	 * 
	 * @return Devuelve el nombre del cliente.
	 */
	public String getName() {
		return name;
	}

	/**
	 * Método get del email.
	 * 
	 * @return Devuelve el email del cliente.
	 */
	public String getEmail() {
		return email;
	}
	
	/* OTHERS */
	/**
	 * Método para setear todos los atributos de la clase Client en sus herederos.
	 * 
	 * @param emailIN Email del cliente.
	 * @param nameIN Nombre del cliente.
	 * @param surnameIN Apellido del cliente.
	 * @param addressIN Dirección del cliente. 
	 */
	protected void instanceClient(String emailIN, 
			 					  String nameIN, 
								  String surnameIN, 
								  String addressIN){
		clientType = this.getClass().getName();
		
		setEmail(emailIN);
		setName(surnameIN);
		setSurname(surnameIN);
		setAddress(addressIN);
	}
}

package es.umh.poo.TiendaVirtual.clients;

/**
 * Clase Client dedicada a los clientes generales de la Tienda.
 * 
 * @version 1.0
 * @since 1.0
 */
public class Client {
	/* ATRIBUTOS */
	protected String email;
	protected String name;
	protected String surname;
	protected Address address;
	
	/* SETTERS */
	/**
	 * Método set para la dirección, requiere un objeto del tipo Address.
	 * 
	 * @param address Dirección como objeto tipo Address.
	 */
	protected void setAddress(Address address) {
		//TODO Verificar ingreso correcto de la dirección
		this.address = address;
	}
	
	/**
	 * Método set para el apellido del cliente.
	 * 
	 * @param surname Apellido del cliente.
	 */
	protected void setSurname(String surname) {
		//TODO Máximos y mínimos apellidos
		this.surname = surname;
	}
	
	/**
	 * Método set para el nombre del cliente.
	 * 
	 * @param name Nombre del cliente.
	 */
	protected void setName(String name) {
		//TODO Máximos y mínimos nombre
		this.name = name;
	}
	
	/**
	 * Método set para el email del cliente.
	 * 
	 * @param email Email del cliente.
	 */
	protected void setEmail(String email) {
		//TODO (POSIBLE) Verificacion de mail correcto
		this.email = email;
	}

	/* GETTERS */
	/**
	 * Método get de la dirección.
	 * 
	 * @return Devuelve el objeto Address del cliente.
	 */
	protected Address getAddress() {
		return address;
	}

	/**
	 * Método get del apellido.
	 * 
	 * @return Devuelve el apellido del cliente.
	 */
	protected String getSurname() {
		return surname;
	}

	/**
	 * Método get del nombre.
	 * 
	 * @return Devuelve el nombre del cliente.
	 */
	protected String getName() {
		return name;
	}

	/**
	 * Método get del email.
	 * 
	 * @return Devuelve el email del cliente.
	 */
	protected String getEmail() {
		return email;
	}
	
	/* BUILDERS */
	/**
	 * Constructor de la clase Client.
	 * 
	 * @param emailIN Email del cliente.
	 * @param nameIN Nombre del cliente.
	 * @param surnameIN Apellido del cliente.
	 * @param addressIN Dirección del cliente. 
	 */
	protected Client(String emailIN, String nameIN, String surnameIN, Address addressIN) {
		setEmail(emailIN);
		setName(surnameIN);
		setSurname(surnameIN);
		setAddress(addressIN);
	}

	
}

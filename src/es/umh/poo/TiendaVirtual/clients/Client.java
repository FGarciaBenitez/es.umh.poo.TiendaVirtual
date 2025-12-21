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
	 * Método set para la dirección de envío del cliente.
	 * 
	 * @param addressIN Dirección de envío del cliente.
	 * 
	 * @throws VoidAddressException Excepción sobre los ingresos vacíos de direcciones de entrega.
	 */
	public void setAddress(String addressIN) throws VoidAddressException{
		if(addressIN.length() == 0)
			throw new VoidAddressException();
		this.address = addressIN;
	}
	
	/**
	 * Método set para el apellido del cliente.
	 * 
	 * @param surnameIN Apellido del cliente.
	 * 
	 * @throws VoidSurnameException Excepción sobre los ingresos vacíos de apellidos.
	 */
	public void setSurname(String surnameIN) throws VoidSurnameException{
		if(surnameIN.length() == 0)
			throw new VoidSurnameException();
		this.surname = surnameIN;
	}
	
	/**
	 * Método set para el nombre del cliente.
	 * 
	 * @param nameIN Nombre del cliente.
	 * 
	 * @throws VoidNameException Excepción sobre los ingresos vacíos de nombres.
	 */
	public void setName(String nameIN) throws VoidNameException{
		if(nameIN.length() == 0)
			throw new VoidNameException();
		this.name = nameIN;
	}
	
	/**
	 * Método set para el email del cliente.
	 * 
	 * @param emailIN Email del cliente.
	 * 
	 * @throws IllegalEmailException Excepción sobre correos electrónicos vacíos.
	 */
	public void setEmail(String emailIN) throws IllegalEmailException{
		EmailVerification.isEmail(emailIN);
		this.email = emailIN;
	}
	
	/**
	 * Método set para el tipo de cliente (Polimorfismo).
	 * 
	 * @param type Tipo de cliente.
	 */
	public void setType(String type) {
		this.clientType = type;
	}

	/* GETTERS */
	/**
	 * Método get de la dirección.
	 * 
	 * @return Devuelve la dirección de envío del cliente.
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * Método get del apellido del cliente.
	 * 
	 * @return Devuelve el apellido del cliente.
	 */
	public String getSurname() {
		return surname;
	}

	/**
	 * Método get del nombre del cliente.
	 * 
	 * @return Devuelve el nombre del cliente.
	 */
	public String getName() {
		return name;
	}

	/**
	 * Método get del email del cliente.
	 * 
	 * @return Devuelve el email del cliente.
	 */
	public String getEmail() {
		return email;
	}
	
	/**
	 * Método get del tipo de cliente (Polimorfismo).
	 * 
	 * @return Devuelve el tipo de cliente.
	 */
	public String getType() {
		return clientType;
	}

}

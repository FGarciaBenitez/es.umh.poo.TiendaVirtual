package es.umh.poo.TiendaVirtual.clients;

/**
 * Clase Address dedicada al manejo de información de dirección.
 * 
 * @version 1.0
 * @since 1.0
 */
public class Address {
	
	/* ATRIBUTOS */
	private String address;
	private String details;
	private String country;
	private String city;
	private String postalCode;
	
	/* SETTERS */
	/**
	 * Método set para la dirección.
	 * 
	 * @param address Dirección ingresada (Calle + nº).
	 */
	public void setAddress(String address) {
		//TODO (POSIBLE) Verificar condiciones de direccion
		this.address=address;
	}
	
	/**
	 * Método set para los detalles.
	 * 
	 * @param details Detalles tales como puertas, pisos, escaleras o portales.
	 */
	public void setDetails(String details) {
		//TODO (POSIBLE) Verificar condiciones de detalles(Max caracteres)
		this.details=details;
	}
	
	/**
	 * Método set para el país de envío.
	 * 
	 * @param country País de envío.
	 */
	public void setCountry(String country) {
		//TODO (POSIBLE) Verificar condiciones de paises(Paises habilitados)
		this.country=country;
	}
	
	/**
	 * Método set para la ciudad de envío.
	 * 
	 * @param city Ciudad de envío.
	 */
	public void setCity(String city) {
		//TODO (POSIBLE) Verificar condiciones de ciuddades(Ciudades habilitadas)
		this.city=city;
	}
	
	/**
	 * Método set para el código postal.
	 * 
	 * @param postalCode Código postal de envío.
	 */
	public void setPostalCode(String postalCode) {
		//TODO (POSIBLE) Verificar condiciones de código postal(Códigos postales habilitados y válidos)
		this.postalCode=postalCode;
	}
	
	/* GETTERS */
	/**
	 * Método get de la dirección de envío.
	 * 
	 * @return Devuelve la dirección de envío.
	 */
	public String getAddress() {
		return this.address;
	}
	
	/**
	 * Método get de los detalles de envío.
	 * 
	 * @return Devuelve los detalles de envío.
	 */
	public String getDetails() {
		return this.details;
	}
	
	/**
	 * Método get del país de envío.
	 * 
	 * @return Devuelve el país de envío.
	 */
	public String getCountry() {
		return this.country;
	}
	
	/**
	 * Método get de la ciudad de envío.
	 * 
	 * @return Devuelve la ciudad de envío.
	 */
	public String getCity() {
		return this.city;
	}
	
	/**
	 * Método get del código postal de envío.
	 * 
	 * @return Devuelve el de envío.
	 */
	public String getPostalCode() {
		return this.postalCode;
	}
	
	/* BUILDERS */
	/**
	 * Constructor de la clase Address.
	 * 
	 * @param addrIN Dirección ingresada (Calle + nº).
	 * @param detailsIN Detalles tales como puertas, pisos, escaleras o portales.
	 * @param countryIN País de envío.
	 * @param cityIN Ciudad de envío.
	 * @param postalCodeIN Código postal de envío.
	 */
	public Address(String addrIN, String detailsIN, String countryIN, String cityIN, String postalCodeIN){
		setAddress(addrIN);
		setDetails(detailsIN);
		setCountry(countryIN);
		setCity(cityIN);
		setPostalCode(postalCodeIN);
	}
}

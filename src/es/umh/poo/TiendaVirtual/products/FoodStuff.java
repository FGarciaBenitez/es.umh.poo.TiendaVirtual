package es.umh.poo.TiendaVirtual.products;

/**
 * Clase para los productos de alimentación.
 */
public class FoodStuff extends Product{

	/* ATRIBUTOS */
	private String expireDay;
	
	private static final double TAX_PART = 0.04;

	/* SETTERS */
	/**
	 * Método set para la fecha de expiración del alimento.
	 * 
	 * @param expireDay Fecha de expiración.
	 */
	public void setExpireDay(String expireDay) {
		//TODO Verificar fecha
		this.expireDay = expireDay;
	}
	
	/* GETTERS */
	/**
	 * Método get para la fecha de la expiración del alimento.
	 * 
	 * @return Devuelve la fecha de expiración.
	 */
	public String getExpireDay() {
		return expireDay;
	}

	/* BUILDERS */
	/**
	 * Constructor del producto del tipo alimentación.
	 * 
	 * @param descriptIN Descripción del producto.
	 * @param amount Stock del producto.
	 * @param priceNoTaxIN Precio sin impuestos del producto.
	 * @param expireDayIN Fecha de expiración del producto.
	 */
	public FoodStuff(String descriptIN, int amount, double priceNoTaxIN, String expireDayIN) {
		instanceProduct(descriptIN, amount, priceNoTaxIN, TAX_PART);
		setExpireDay(expireDayIN);
	}
}

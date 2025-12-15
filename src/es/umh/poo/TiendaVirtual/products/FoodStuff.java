package es.umh.poo.TiendaVirtual.products;

import es.umh.poo.TiendaVirtual.verifications.DateVerification;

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
		DateVerification.validateExpire(expireDay);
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
	public FoodStuff(String descriptIN, 
					 int amountIN, 
					 double priceNoTaxIN, 
					 String expireDayIN) {
		setRefCode();
		setDescript(descriptIN);
		setAmount(amountIN);
		setPriceNoTax(priceNoTaxIN);
		
		setExpireDay(expireDayIN);
	}
	
	/* OTHERS */
	@Override
	/**
	 * Método que aplicará el impuesto pertinente al precio del producto.
	 */
	public void taxPrice() {
		setPriceWTax(getPriceNoTax() * (1+TAX_PART));
	}
}

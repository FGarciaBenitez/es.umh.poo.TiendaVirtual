package es.umh.poo.TiendaVirtual.products;

import es.umh.poo.TiendaVirtual.exceptions.productExceptions.*;

/**
 * Clase dedicada a los productos a comprar.
 */
public abstract class Product {
	
	/* ATRIBUTOS */
	private String refCode;
	private String descript;
	private int amount;
	private double priceNoTax;
	private double priceWTax;
	
	protected static final double TAX_PART = 0.21;
	
	protected static int nextRefNumber = 1;
	
	public String productType;
	
	/* SETTERS */ 
	/**
	 * Método set para el precio con impuestos genéricos.
	 * 
	 * @param priceWTaxIN Precio con impuestos a agregar.
	 */
	protected void setPriceWTax(double priceWTaxIN) {
		this.priceWTax = priceWTaxIN;
	}
	
	/**
	 * Método set para el precio sin impuestos para productos con impuestos genéricos.
	 * 
	 * @param priceNoTax Precion sin incluir impuestos.
	 */
	public void setPriceNoTax(double priceNoTaxIN){
		if(priceNoTaxIN < 0) 
			throw new NegativePriceException(priceNoTaxIN);
		this.priceNoTax = priceNoTaxIN;
		taxPrice();
	}

	/**
	 * Método set para las cantidades disponibles.
	 * 
	 * @param amount Cantidad en stock.
	 */
	public void setAmount(int amountIN){
		if(amountIN < 0) {
			throw new NegativeStockException(amount);
		}
		this.priceNoTax = amountIN;
	}

	/**
	 * Método set de la descripción.
	 * 
	 * @param descript Descripción del producto.
	 */
	public void setDescript(String descriptIN) {
		this.descript = descriptIN;
	}

	/**
	 * Método set del código de refencia, deben ser códigos únicos para cada producto.
	 */
	public void setRefCode() {
		this.refCode = "RF" + nextRefNumber;
		nextRefNumber++;
	}

	/* GETTERS */
	/**
	 * Método get del precio con impuestos.
	 * 
	 * @return Devuelve el precio incluyendo impuestos.
	 */
	public double getPriceWTax() {
		return priceWTax;
	}

	/**
	 * Método get del precion sin impuestos.
	 * 
	 * @return Devuelve el precion exento de impuestos.
	 */
	public double getPriceNoTax() {
		return priceNoTax;
	}

	/**
	 * Método get de la cantidad de productos en stock.
	 * 
	 * @return Devuelve la cantidad de un mismo producto disponibles.
	 */
	public int getAmount() {
		return amount;
	}

	/**
	 * Método get de la descripción del producto.
	 * 
	 * @return Devuelve la descripción del producto.
	 */
	public String getDescript() {
		return descript;
	}

	/**
	 * Método get del código de refencia del producto.
	 * 
	 * @return Devuelve el código de refencia del producto.
	 */
	public String getRefCode() {
		return refCode;
	}
	
	/* OTHERS */
	/**
	 * Método que aplicará el impuesto pertinente al precio del producto.
	 */
	protected void taxPrice() {
		setPriceWTax(getPriceNoTax() * (1+TAX_PART));
	}
	
}

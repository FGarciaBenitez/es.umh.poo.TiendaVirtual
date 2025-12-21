package es.umh.poo.TiendaVirtual.products;

import es.umh.poo.TiendaVirtual.exceptions.productExceptions.*;
import es.umh.poo.TiendaVirtual.purchases.VirtualShop;

/**
 * Clase dedicada a los productos a comprar.
 */
public abstract class Product {
	
	/* ATRIBUTOS */
	private String refCode;
	private String descript;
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
	 * Método set para el precio sin impuestos.
	 * 
	 * @param priceNoTaxIN Precion sin incluir impuestos.
	 */
	public void setPriceNoTax(double priceNoTaxIN){
		if(priceNoTaxIN < 0) 
			throw new NegativePriceException(priceNoTaxIN);
		this.priceNoTax = priceNoTaxIN;
		taxPrice();
	}

	/**
	 * Método set de la descripción del producto.
	 * 
	 * @param descriptIN Descripción del producto.
	 */
	public void setDescript(String descriptIN) {
		this.descript = descriptIN;
	}

	/**
	 * Método set del código de refencia, deben ser códigos únicos para cada producto. Depende de una variable estática que debe actualizarse al hacer persistencias.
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
	 * Método que aplicará el impuesto pertinente al precio del producto. Redondea a dos decimales.
	 */
	protected void taxPrice() {
		setPriceWTax((Math.round(getPriceNoTax() * (1+TAX_PART) * 100.00)) / 100.00);
	}
	
	/**
	 * Actualiza el número de referencia para evitar duplicados al cargar persistencias.
	 * 
	 * @param Number Número del próximo código de referencia.
	 */
	public static void updateRefCode(int Number) {
		nextRefNumber = Number;
	}
	
	/**
	 * Busca por código de refencia si se encuentra en la lista el producto.
	 * 
	 * @param shop Tienda donde hacer la búsqueda.
	 * @param refIN Código de referencia a buscar.
	 * 
	 * @return Devuelve un booleano, true si está, false si no se encuentra.
	 */
	public static boolean isRefInList(VirtualShop shop, String refIN) {
		for(Product product : shop.getProductList()) {
			if(refIN.equals(product.getRefCode()))
				return true;
		}
		return false;
	}
}

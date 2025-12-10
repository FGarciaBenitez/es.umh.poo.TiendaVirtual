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
	
	private static int nextRefNumber = 1;
	
	/* SETTERS */
	/**
	 * Método set para el precio con impuestos genéricos.(Overloaded)
	 */
	private void setPriceWTax() {
		this.priceWTax = getPriceNoTax() * (1+TAX_PART) ;
	}
	
	/**
	 * Método set para el precio con impuestos específicos.(Overloaded)
	 * 
	 * @param TAX Impuestos en decimales.
	 */
	private void setPriceWTax(double TAX) {
		this.priceWTax = getPriceNoTax() * (1+TAX);
	}
	
	/**
	 * Método set para el precio sin impuestos para productos con impuestos genéricos.(Overloaded)
	 * 
	 * @param priceNoTax Precion sin incluir impuestos.
	 * 
	 * @throws NegativePriceException Lanzada para valores de precio negativos.
	 */
	public void setPriceNoTax(double priceNoTaxIN) throws NegativePriceException{
		if(priceNoTaxIN >= 0) {
			this.priceNoTax = priceNoTaxIN;
			setPriceWTax(); // Actualizo el precio con impuestos con cada cambio en el precio sin ellos.
		} else {
			throw new NegativePriceException("No se pueden asignar valores negativos a los precios, has intentado ingresar: " + priceNoTaxIN);
		}
	}
	
	/**
	 * Método set para el precio sin impuestos para productos con impuestos específicos.(Overloaded)
	 * 
	 * @param priceNoTax Precion sin incluir impuestos.
	 * 
	 * @throws NegativePriceException Lanzada para valores de precio negativos.
	 */
	public void setPriceNoTax(double priceNoTaxIN, double TAX) throws NegativePriceException{
		if(priceNoTaxIN >= 0) {
			this.priceNoTax = priceNoTaxIN;
			setPriceWTax(TAX); // Actualizo el precio con impuestos con cada cambio en el precio sin ellos.
		} else {
			throw new NegativePriceException("No se pueden asignar valores negativos a los precios, has intentado ingresar: " + priceNoTaxIN);
		}
	}

	/**
	 * Método set para las cantidades disponibles.
	 * 
	 * @param amount Cantidad en stock.
	 * 
	 * @throws StockQuantityException Lanzada para valores de cantidad negativos.
	 */
	public void setAmount(int amountIN) throws StockQuantityException{
		if(amountIN >= 0)
			this.amount = amountIN;
		else
			throw new StockQuantityException("No se pueden asignar valores negativos a las cantidades de stock, has intentado ingresar: " + amountIN);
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
	 * Método para cargar un producto con impuestos genéricos nuevo.(Overloaded)
	 * 
	 * @param descriptIN Descripción del producto.
	 * @param amountIN Cantidad del producto.
	 * @param priceNoTaxIN Precio libre de impuesto del producto.
	 */
	protected void cargarProducto(String descriptIN, int amountIN, double priceNoTaxIN) {
		setRefCode();
		setDescript(descriptIN);
		setAmount(amountIN);
		setPriceNoTax(priceNoTaxIN);
	}
	
	/**
	 * Método para cargar un producto con impuestos específicos nuevo.(Overloaded)
	 * 
	 * @param descriptIN Descripción del producto.
	 * @param amountIN Cantidad del producto.
	 * @param priceNoTaxIN Precio libre de impuesto del producto.
	 * @param TAX Impuesto específico del producto.
	 */
	protected void cargarProducto(String descriptIN, int amountIN, double priceNoTaxIN, double TAX) {
		setRefCode();
		setDescript(descriptIN);
		setAmount(amountIN);
		setPriceNoTax(priceNoTaxIN, TAX);
	}
	
}

package es.umh.poo.TiendaVirtual.products;

import es.umh.poo.TiendaVirtual.interfaces.IShowable;
import es.umh.poo.TiendaVirtual.verifications.DateVerification;

/**
 * Clase para los productos de alimentación.
 */
public class FoodStuff extends Product implements IShowable{

	/* ATRIBUTOS */
	private String expireDay;
	
	private static final double TAX_PART = 0.04;

	/* SETTERS */
	/**
	 * Método set para la fecha de caducidad del producto.
	 * 
	 * @param expireDay Fecha de caducidad.
	 */
	public void setExpireDay(String expireDay) {
		DateVerification.validateExpire(expireDay);
		this.expireDay = expireDay;
	}
	
	/* GETTERS */
	/**
	 * Método get para la fecha de la caducidad del producto.
	 * 
	 * @return Devuelve la fecha de caducidad.
	 */
	public String getExpireDay() {
		return expireDay;
	}

	/* BUILDERS */
	/**
	 * Constructor del producto del tipo alimentación.
	 */
	public FoodStuff(){
		productType = this.getClass().getName();
		setRefCode();
	}
	
	/* OTHERS */
	@Override
	/**
	 * Método que aplicará el impuesto pertinente al precio del producto. (Overrided)
	 */
	public void taxPrice() {
		setPriceWTax(getPriceNoTax() * (1+TAX_PART));
	}
	
	@Override
	/**
	 * Este método devuelve una cadena con la información del producto, implementa el método para los objetos de tipo alimenticio. (Overrided)
	 * 
	 * @param product Producto a mostrar.
	 * 
	 * @return Devuelve la cadena para posteriormente mostrar por pantalla.
	 */
	public String dameCadena() {
		
		StringBuilder sb = new StringBuilder();
		
		sb.append("Código: " + this.getRefCode() + "\n");
		sb.append("Descripción: " + this.getDescript() + "\n");
		sb.append("Precio sin IVA: " + this.getPriceNoTax() + "\n");
		sb.append("Precio: " + this.getPriceWTax() + "\n");
		sb.append("Fecha de caducidad: " + this.getExpireDay() + "\n");
		
		String cadena = sb.toString();
		
		return cadena;
	}
}

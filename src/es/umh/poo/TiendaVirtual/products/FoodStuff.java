package es.umh.poo.TiendaVirtual.products;

import es.umh.poo.TiendaVirtual.exceptions.productExceptions.*;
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
	 * 
	 * @throws NegativePriceException Excepción lanzada para precios negativos.
	 * @throws NegativeStockException Excepción lanzada para cantidades negativas de productos.
	 */
	private FoodStuff(String descriptIN, 
					 int amountIN, 
					 double priceNoTaxIN, 
					 String expireDayIN) throws NegativePriceException,
												NegativeStockException,
												IllegalExpireException{
		productType = this.getClass().getName();
		
		setRefCode();
		setDescript(descriptIN);
		setAmount(amountIN);
		setPriceNoTax(priceNoTaxIN);
		
		setExpireDay(expireDayIN);
	}
	
	/* CONTROL INSTANCE */
	/**
	 * Método para instanciación de productos alimenticios de manera controlada.
	 * 
	 * @param descriptIN Descripción del producto.
	 * @param amount Stock del producto.
	 * @param priceNoTaxIN Precio sin impuestos del producto.
	 * @param expireDayIN Fecha de expiración del producto.
	 * 
	 * @return Devuelve la instancia del objeto.
	 */
	public static FoodStuff instanceProduct(String descriptIN, 
			 					     		int amountIN, 
			 					     		double priceNoTaxIN, 
			 					     		String expireDayIN) {
		FoodStuff food = null;
		try {
			food = new FoodStuff(descriptIN, 
					  			 amountIN, 
								 priceNoTaxIN, 
								 expireDayIN);
			return food;
		}catch(NegativePriceException ePrice) {
			System.out.println(ePrice.getMessage());
		}catch(NegativeStockException eAmount) {
			System.out.println(eAmount.getMessage());
		}catch(IllegalExpireException eExpire) {
			System.out.println(eExpire.getMessage());
		} //Agregar catch para nuevas excepciones
		return null;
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

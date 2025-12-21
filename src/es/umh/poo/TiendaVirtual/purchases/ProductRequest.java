package es.umh.poo.TiendaVirtual.purchases;

import es.umh.poo.TiendaVirtual.exceptions.generalExceptions.NegativeAmountException;
import es.umh.poo.TiendaVirtual.exceptions.generalExceptions.NotFoundProductException;
import es.umh.poo.TiendaVirtual.products.Product;

/**
 * Clase para el manejo de requerimientos de productos.
 */
public class ProductRequest {

	/* ATRIBUTOS */
	private Product product = null;
	private int amount;
	private double price;
	
	/* SETTERS */
	/**
	 * Método set de la cantidad del producto requerido.
	 * 
	 * @param amountIN Cantidad requerida.
	 * 
	 * @throws NegativeAmountException Excepción lanzada al recibirse querer ingresarse una cantidad negativa.
	 */
	public void setAmount(int amountIN) throws NegativeAmountException{
		if(amountIN < 0)
			throw new NegativeAmountException();
		this.amount = amountIN;
		setPrice();
	}
	
	/**
	 * Método set del producto requerido, debe buscarse si el producto existe en la lista.
	 * 
	 * @param shop Tienda de donde buscar el producto.
	 * @param Ref Código de referencia buscado.
	 * 
	 * @throws NotFoundProductException Excepción lanzada al no encontrar el producto solicitado.
	 */
	public void setProduct(VirtualShop shop ,String Ref) throws NotFoundProductException{
		for(Product productIN : shop.getProductList()) {
			if(Ref.equals(productIN.getRefCode()))
				 this.product = productIN;// Implementar cantidades
		}
		if(this.product == null)
			throw new NotFoundProductException();
	}
	
	/**
	 * Método set del precio de los productos solicitados en total. Se calcula a partir del producto y la cantidad.
	 */
	public void setPrice() {
		this.price = (Math.round(this.getProduct().getPriceWTax() * this.getAmount() * 100.00)) / 100.00;
	}
	/* GETTERS */
	/**
	 * Método get de la cantidad del producto requerido.
	 * 
	 * @return Devuelve la cantidad del producto requerido.
	 */
	public int getAmount() {
		return amount;
	}
	
	/**
	 * Método get del producto requerido.
	 * 
	 * @return Devuelve el producto requerido.
	 */
	public Product getProduct() {
		return product;
	}
	
	/**
	 * Método get del precio unitario del producto requerido.
	 * 
	 * @return Devuelve el precio unitario del producto.
	 */
	public double getPrice() {
		return price;
	}
	/* BUILDERS */
	/**
	 * Constructor del requerimiento de producto.
	 */
	public ProductRequest() {
	}
}

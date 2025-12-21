package es.umh.poo.TiendaVirtual.menu;

import es.umh.poo.TiendaVirtual.exceptions.generalExceptions.NegativeAmountException;
import es.umh.poo.TiendaVirtual.exceptions.generalExceptions.NotFoundProductException;
import es.umh.poo.TiendaVirtual.interfaces.IShowable;
import es.umh.poo.TiendaVirtual.products.Product;
import es.umh.poo.TiendaVirtual.purchases.ProductRequest;
import es.umh.poo.TiendaVirtual.purchases.VirtualShop;

/**
 * Clase abstracta dedicada al manejo de servicios relacionados con productos.
 */
public abstract class ProductService {

	/**
	 * Genera una cadena de muestreo a partir de un requerimiento de producto.
	 * 
	 * @param request Producto requerido a mostrar.
	 * 
	 * @return Devuelve la cadena generada.
	 */
	public static String stringFromRequest(ProductRequest request){
		String out, product, unitaryPrice, amount, allPrice;

		product = "Producto: " + request.getProduct().getDescript() + " (" + request.getProduct().getRefCode() + ")" + "\n";
		unitaryPrice = "Precio unitario(impuestos incluidos): " + request.getProduct().getPriceWTax() + "€\n";
		amount = "Cantidad solicitada: " + request.getAmount() + "\n";
		allPrice = "Precio total(impuestos incluidos): " + request.getPrice() + "€";
		
		out = product + unitaryPrice + amount + allPrice;
		return out;
	}
	
	/**
	 * Genera una cadena de muestreo a partir de un producto.
	 * 
	 * @param product Producto a mostrar.
	 * 
	 * @return Devuelve la cadena generada.
	 */
	public static String stringFromProduct(Product product){
		IShowable show = (IShowable) product;
	
		return show.dameCadena();
	}
	
	/**
	 * Genera un requerimiento de producto a partir del código de referencia y la cantidad de productos a solicitar.
	 * 
	 * @param shop Tienda virtual donde se encuentra el requerimiento de producto.
	 * @param refIN Código de referencia del producto.
	 * @param amountIN Cantidad de producto solicitado.
	 * 
	 * @return Devuelve el requerimiento de producto.
	 */
	public static ProductRequest requestFromString(VirtualShop shop, String refIN, int amountIN) {
		ProductRequest request = new ProductRequest();
		
		try {
			request.setProduct(shop, refIN);
			request.setAmount(amountIN);
			return request;
		}catch(NotFoundProductException eNotFound) {
			System.out.println();
			System.out.println(ColorMenu.RED + eNotFound.getMessage() + ColorMenu.RESET);
			System.out.println();
		}catch(NegativeAmountException eNegativeAmount) {
			System.out.println();
			System.out.println(ColorMenu.RED + eNegativeAmount.getMessage() + ColorMenu.RESET);
			System.out.println();
		}
		 return null;
	}
}

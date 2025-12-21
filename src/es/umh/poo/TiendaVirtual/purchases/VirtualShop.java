package es.umh.poo.TiendaVirtual.purchases;

import java.util.ArrayList;

import es.umh.poo.TiendaVirtual.clients.*;
import es.umh.poo.TiendaVirtual.persistencies.*;
import es.umh.poo.TiendaVirtual.products.*;

/**
 * Clase para la tienda virtual completa. (Patrón Singleton)
 */
public class VirtualShop {

	/* ATRIBUTOS */
	private ArrayList<Client> clientList;
	private ArrayList<Product> productList;
	
	private static boolean isShopCreated = false;
	private static VirtualShop Shop;
	
	/**
	 * Método get de la lista de productos
	 * 
	 * @return Devuelve la lista de productos.
	 */
	public ArrayList<Product> getProductList() {
		return productList;
	}
	
	/**
	 * Método get de la lista de clientes
	 * 
	 * @return Devuelve la lista de clientes.
	 */
	public ArrayList<Client> getClientList(){
		return clientList;
	}
	
	/* BUILDERS */
	/**
	 * Constructor de la tienda virtual, recuperará las persistencias hechas de los
	 * productos y clientes registrados.
	 */
	private VirtualShop() {
		clientList = ClientPersist.loadClientList();
		productList = ProductPersist.loadProductList();
		updateRefCode();
	}
	
	/* OTHERS */
	/**
	 * Devuelve la instancia de la clase de manera controlada, respetando el acceso único.
	 * 
	 * @return Devuelve la tienda virtual.
	 */
	public static VirtualShop getInstance() {
		if(isShopCreated == true) 
			return Shop;	// Si la tienda ya ha sido creada, la devuelve
		
		Shop = new VirtualShop();
		isShopCreated = true;
		return Shop;
	}
	
	/**
	 * Añade productos a la lista de productos.
	 * 
	 * @param product Producto a añadir.
	 */
	public void addProduct(Product product) {
		ProductPersist.persistProductToList(product);
	}
	
	/**
	 * Actualiza el código de referencia del próximo producto, evitando errores con las persistencias.
	 */
	public void updateRefCode() {
		int ref = 1, num;
		for(Product product : productList) {
			num = Integer.parseInt(product.getRefCode().substring(2));
			if(ref <= num)
				ref = num+1;
		}
		Product.updateRefCode(ref);
	}
	
	
}

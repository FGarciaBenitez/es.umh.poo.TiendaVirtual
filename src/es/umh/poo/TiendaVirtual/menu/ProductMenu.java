package es.umh.poo.TiendaVirtual.menu;

import java.util.Scanner;

import es.umh.poo.TiendaVirtual.products.*;
import es.umh.poo.TiendaVirtual.purchases.ProductRequest;
import es.umh.poo.TiendaVirtual.purchases.Purchase;
import es.umh.poo.TiendaVirtual.purchases.VirtualShop;

/**
 * Clase abstracta dedicada a los manejos de consola relacionados a productos.
 */
public abstract class ProductMenu {
	
	// Scanner para extracción por consola
	private static Scanner scanIN;
	
	/**
	 * Muestra el carrito de compra.
	 * 
	 * @param purchase Compra a realizar.
	 */
	public static void showPurchase(Purchase purchase) {
		String item;
		
		if(purchase.getPurchaseList().isEmpty()) {
			System.out.println();
			System.out.println("-----------------------------------------");
			System.out.println(ColorMenu.YELLOW  + "No hay productos en la lista de compras." + ColorMenu.RESET);
		}else {
			System.out.println();
			System.out.print(ColorMenu.YELLOW + "CARRITO DE COMPRAS" + ColorMenu.RESET);
			System.out.println();
			
			for(ProductRequest request : purchase.getPurchaseList()) {
				item = ProductService.stringFromRequest(request);
				
				System.out.println("-----------------------------------------");
				System.out.println(item);
				System.out.println("-----------------------------------------");
			}
			
			System.out.println();
			System.out.println(ColorMenu.GREEN + "TOTAL: " + purchase.getFinalCost() + ColorMenu.RESET);
		}
	}
	
	/**
	 * Muestra todos los productos disponibles para compra.
	 * 
	 * @param shop Tienda virtual donde se encuentran los artículos.
	 */
	public static void showProducts(VirtualShop shop) {			
		System.out.println();
		System.out.print(ColorMenu.YELLOW + "LISTA DE PRODUCTOS" + ColorMenu.RESET);
		System.out.println();
		System.out.println();
		
		for(Product product : shop.getProductList()) {
			showFromProduct(product);
		}
	}
	
	/**
	 * Muestra todos los productos disponibles para compra, filtrados por tipo de producto.
	 * 
	 * @param shop Tienda virtual donde se encuentran los artículos.
	 * @param purchase Compra a realizar.
	 */
	public static void showByType(VirtualShop shop, Purchase purchase) {
		if(scanIN == null)
			scanIN = new Scanner(System.in);
		String options;
		boolean mustContinue = true;
		
		do{
			System.out.println();
			System.out.println("-----------------------------------------");
			System.out.println();
			System.out.println("(A) Alimentación");
			System.out.println("(L) Libros");
			System.out.println("(D) Discos musicales");
			System.out.println("(V) Volver al menu anterior");
			System.out.println();
			System.out.println("-----------------------------------------");
			System.out.print("Elegir opción: ");
			options = scanIN.nextLine().trim().toUpperCase();
			if(options.equals("A")) {
				System.out.println();
				System.out.print(ColorMenu.YELLOW + "LISTA DE PRODUCTOS DE ALIMENTACION" + ColorMenu.RESET);
				System.out.println();
				System.out.println();
				
				for(Product product : shop.getProductList()) {
					if(product instanceof FoodStuff)
						showFromProduct(product);
				}
				ProductMenu.addProductsInList(shop, purchase);
			} else if(options.equals("L")) {
				System.out.println();
				System.out.print(ColorMenu.YELLOW + "LISTA DE LIBROS" + ColorMenu.RESET);
				System.out.println();
				System.out.println();
				
				for(Product product : shop.getProductList()) {
					if(product instanceof BookStuff)
						showFromProduct(product);
				}
				ProductMenu.addProductsInList(shop, purchase);
			} else if(options.equals("D")) {
				System.out.println();
				System.out.print(ColorMenu.YELLOW + "LISTA DE DISCOS DE MUSICA" + ColorMenu.RESET);
				System.out.println();
				System.out.println();
				
				for(Product product : shop.getProductList()) {
					if(product instanceof DiskStuff)
						showFromProduct(product);
				}
				ProductMenu.addProductsInList(shop, purchase);
			} else if(options.equals("V")) {
				mustContinue = false;
			}else {
				ErrorMenu.IsNotOption();
			}
		}while(mustContinue);
		
	}
	
	/**
	 * Muestreo de productos a partir de un objeto producto.
	 * 
	 * @param product Producto a enseñar.
	 */
	public static void showFromProduct(Product product){
		String item;
		
		item = ProductService.stringFromProduct(product);
		System.out.println("-----------------------------------------");
		System.out.println(item);
		System.out.println("-----------------------------------------");
	}
	
	/**
	 * Agrega un producto a la lista de compras.
	 * 
	 * @param shop Tienda virtual donde agregar el producto.
	 * @param purchase Compra a realizar.
	 * 
	 * @return Devuelve la compra a realizar.
	 */
	public static Purchase addProductsInList(VirtualShop shop, Purchase purchase) {
		if(scanIN == null)
			scanIN = new Scanner(System.in);
		
		ProductRequest request;
		boolean mustContinue = true;
		String options, refIN;
		int amountIN;
		
		do {
			System.out.println();
			System.out.println("Acciones:");
			System.out.println("(A) Agregar producto");
			System.out.println("(V) Volver al menu anterior");
			System.out.println();
			options = scanIN.nextLine().trim().toUpperCase();
			if(options.equals("A")) { // Agregando productos
				System.out.print("Indique el código de referencia del producto (RF0): ");
				refIN = scanIN.nextLine().trim().toUpperCase();
				if(Product.isRefInList(shop, refIN)) {
					System.out.print("Cantidad deseada: ");
					amountIN = Integer.parseInt(scanIN.nextLine().trim());
					request = ProductService.requestFromString(shop, refIN, amountIN);
					purchase.addRequest(request);
				} else {
					System.out.println("El código consultado no es válido");
				}
			} else if(options.equals("V")) {
				mustContinue = false;
			}
		}while(mustContinue);
		
		return purchase;
	}
}

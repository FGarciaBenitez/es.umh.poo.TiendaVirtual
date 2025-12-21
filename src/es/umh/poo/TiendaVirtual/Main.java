package es.umh.poo.TiendaVirtual;

import es.umh.poo.TiendaVirtual.clients.*;
import es.umh.poo.TiendaVirtual.menu.AuthMenu;
import es.umh.poo.TiendaVirtual.menu.BuyingProcessMenu;
import es.umh.poo.TiendaVirtual.menu.ErrorMenu;
import es.umh.poo.TiendaVirtual.menu.MainMenu;
import es.umh.poo.TiendaVirtual.menu.ProductMenu;
import es.umh.poo.TiendaVirtual.purchases.Purchase;
import es.umh.poo.TiendaVirtual.purchases.VirtualShop;

/**
 * Clase principal donde se ejecutará todo el programa.
 */
public class Main {

	/**
	 * Constructor privado.
	 */
	private Main() {
		
	}
	
	/**
	 * Método principal.
	 * 
	 * @param args No se hace uso.
	 */
	public static void main(String[] args) {
		VirtualShop shop = VirtualShop.getInstance();
		
		Client client = null;
		Purchase purchase = null;
		String options;
		boolean mustContinue = true, mustShop = true;
		
		// Fase inicial
		do {
			options = MainMenu.initialMenu(); //Debe guiar el inicio del problema
			if(options.equals("R")) { // Caso usuario registrado
				client = AuthMenu.loginMenu();
			} else if(options.equals("A")) { // Caso registrar usuario
				client = AuthMenu.registerMenu();
			} else if(options.equals("I")) { // Caso usuario invitado
				client = AuthMenu.enterGuest();
			} else if(options.equals("S")) { // Caso salir del programa
				MainMenu.exitMenu();
				mustContinue = false;
			} else { // Caso opción no válido
				ErrorMenu.IsNotOption();
			}
			
			// Fase logueada
			if(client != null) {
				purchase = new Purchase(client);
				do {
					if(purchase == null)
						purchase = new Purchase(client);
					options = MainMenu.loguedMenu();
					if(options.equals("L")) { // Caso de enseñar lista de compras
						ProductMenu.showPurchase(purchase);
						if(!purchase.getPurchaseList().isEmpty())
							purchase = BuyingProcessMenu.listMenu(purchase);
					} else if(options.equals("M")) { // Caso de enseñar todos los productos comprables.
						ProductMenu.showProducts(shop);
						ProductMenu.addProductsInList(shop, purchase);
					} else if(options.equals("B")) { // Caso de enseñar sólo los productos por tipo
						ProductMenu.showByType(shop, purchase);
					} else if(options.equals("S")) { // Caso salir del programa
						MainMenu.exitMenu();
						mustShop = false;
						mustContinue = false;
					} else { // Caso opción no válido
						ErrorMenu.IsNotOption();
					}
				}while(mustShop);
			}
		
			client = null;
		}while(mustContinue);
	}
}

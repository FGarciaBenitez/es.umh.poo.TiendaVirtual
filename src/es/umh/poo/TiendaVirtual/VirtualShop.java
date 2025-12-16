package es.umh.poo.TiendaVirtual;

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
	
	/* BUILDERS */
	/**
	 * Constructor de la tienda virtual, recuperará las persistencias hechas de los
	 * productos y clientes registrados.
	 */
	private VirtualShop() {
		clientList = ClientPersist.loadClientList();
		productList = ProductPersist.loadProductList();
	}
	
	/* OTHERS */
	/**
	 * Devuelve la instancia de la clase de manera controlada, respetando el acceso único.
	 * 
	 * @return Devuelve la tienda virtual.
	 */
	public VirtualShop getInstance() {
		if(isShopCreated == true) 
			return Shop;	// Si la tienda ya ha sido creada, la devuelve
		
		Shop = new VirtualShop();
		isShopCreated = true;
		return Shop;
	}
	
	/**
	 * Busca por el email al cliente que busca identificarse
	 * 
	 * @param emailIN Dirección de correo electrónico.
	 * 
	 * @return Devuelve el cliente que intenta identificarse.
	 */
	private Client searchByEmail(String emailIN) {
		for(Client client : clientList) {
			if(client.getEmail().equals(emailIN))
				return client;
		}
		return null;
	}
	
	/**
	 * Utiliza el cliente encontrado a partir del email, y comprueba sus credenciales de acceso, con el que intenta ingresar.
	 * 
	 * @param emailIN Dirección de correo electrónico.
	 * @param pwdIN	Contraseña a corroborar.
	 * 
	 * @return Devuelve el cliente una vez se verifique el login como válido. 
	 */
	public OftenClient loginClient(String emailIN, String pwdIN) {
		Password cryptedPwdIN = new Password(pwdIN);
		OftenClient posibleClient = (OftenClient)searchByEmail(emailIN);
		
		if(posibleClient == null)
			return null;	//Devuelve nulo si no se encontró el cliente
		
		if(!cryptedPwdIN.getPwd().equals(posibleClient.getPassword()))
			return null;	//Devuelve nulo si la contraseña no coincide
		
		return posibleClient;
	}
	
	
}

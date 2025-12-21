package es.umh.poo.TiendaVirtual.menu;

import java.util.ArrayList;

import es.umh.poo.TiendaVirtual.clients.Client;
import es.umh.poo.TiendaVirtual.clients.OftenClient;
import es.umh.poo.TiendaVirtual.clients.Password;
import es.umh.poo.TiendaVirtual.persistencies.ClientPersist;

/**
 * Clase abstracta dedicada a los servicios necesarios para autenticación de clientes.
 */
public abstract class AuthService {

	/**
	 * Busca por el email al cliente que busca identificarse
	 * 
	 * @param clientList Lista de clientes.
	 * @param emailIN Dirección de correo electrónico.
	 * 
	 * @return Devuelve el cliente que intenta identificarse.
	 */
	private static Client searchByEmail(ArrayList<Client> clientListIN, String emailIN) {
		if(clientListIN == null)
			return null;
		for(Client client : clientListIN) {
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
	public static OftenClient loginClient(String emailIN, String pwdIN) {
		ArrayList<Client> clientList = ClientPersist.loadClientList();
		
		Password cryptedPwdIN = new Password(pwdIN);
		OftenClient posibleClient = (OftenClient)searchByEmail(clientList ,emailIN);
		
		if(posibleClient == null)
			return null;	//Devuelve nulo si no se encontró el cliente
		
		if(!cryptedPwdIN.getPwd().equals(posibleClient.getPassword()))
			return null;	//Devuelve nulo si la contraseña no coincide
		
		return posibleClient;
	}
	
	/**
	 * Registra un cliente en la lista de clientes persistidos.
	 * 
	 * @param user Usuario a registrar.
	 */
	public static void registClient(OftenClient user) {
		ClientPersist.persistClientToList(user);
	}
}

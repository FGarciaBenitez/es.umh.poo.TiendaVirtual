package es.umh.poo.TiendaVirtual.clients;

import java.util.ArrayList;
import java.util.Scanner;

import es.umh.poo.TiendaVirtual.exceptions.clientExceptions.*;
import es.umh.poo.TiendaVirtual.exceptions.generalExceptions.IllegalDateException;
import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.IllegalSignException;
import es.umh.poo.TiendaVirtual.exceptions.productExceptions.IllegalExpireException;
import es.umh.poo.TiendaVirtual.paymethods.PayMethod;
import es.umh.poo.TiendaVirtual.verifications.DateVerification;

/**
 * Clase para los clientes frecuentes.
 */
public class OftenClient extends Client{

	/* ATRIBUTOS */
	private Password password;
	private String birthDay;
	private ArrayList<Purchase> purchaseList;
	private ArrayList<PayMethod> payMList;
	private ArrayList<String> addrList;
	
	/* SETTERS */
	/**
	 * Método set para la lista de direcciones del cliente.
	 * 
	 * @param addrListIN Lista de direcciones.
	 */
	public void setAddrList(ArrayList<String> addrListIN) {
		this.addrList = addrListIN;
	}

	/**
	 * Método set para la lista de formas de pago del cliente.
	 * 
	 * @param payMListIN Lista de formas de pago.
	 */
	public void setPayMList(ArrayList<PayMethod> payMListIN) {
		this.payMList = payMListIN;
	}

	/**
	 * Método set para la lista de compras hechas por el cliente.
	 * 
	 * @param purchaseListIN Lista de compras.
	 */
	public void setPurchaseList(ArrayList<Purchase> purchaseListIN) {
		this.purchaseList = purchaseListIN;
	}

	/**
	 * Método set para la fecha de nacimiento del cliente.
	 * 
	 * @param birthDayIN Fecha de nacimiento del cliente.
	 */
	public void setBirthDay(String birthDayIN) {
		DateVerification.validateBirth(birthDayIN);
		this.birthDay = birthDayIN;
	}

	/**
	 * Método set de la contraseña del cliente.
	 * 
	 * @param passwordIN Contraseña del cliente.
	 */
	public void setPassword(String passwordIN) {
		if(password == null) {
			Password pwd = new Password(passwordIN);
			this.password = pwd;
		}else {
			password.setPwd(passwordIN);
		}
	}

	/* GETTERS */
	/**
	 * Método get de la lista de direcciones.
	 * 
	 * @return Devuelve la lista de direcciones guardadas del cliente.
	 */
	public ArrayList<String> getAddrList() {
		return addrList;
	}

	/**
	 * Método get de la lista de formas de pago.
	 * 
	 * @return Devuelve la lista de formas de pago guardadas por el cliente.
	 */
	public ArrayList<PayMethod> getPayMList() {
		return payMList;
	}

	/**
	 * Método get de la lista de compras.
	 * 
	 * @return Devuelve la lista de compras realizadas por el cliente.
	 */
	public ArrayList<Purchase> getPurchaseList() {
		return purchaseList;
	}

	/**
	 * Método get de la fecha de nacimiento.
	 * 
	 * @return Devuelve la fecha de nacimiento del cliente.
	 */
	public String getBirthDay() {
		return birthDay;
	}

	/**
	 * Método get de la contraseña.
	 * 
	 * @return Devuelve la contraseña del cliente.
	 */
	public String getPassword() {
		return password.getPwd();
	}
	
	/* BUILDERS */
	/**
	 * Constructor de la clase de los clientes frecuentes.
	 * 
	 * @param emailIN Mail del cliente.
	 * @param nameIN Nombre del cliente.
	 * @param surnameIN Apellido del cliente.
	 * @param addressIN Dirección del cliente.
	 * @param passwordIN Contraseña del cliente.
	 * @param birthDayIN Fecha de nacimiento del cliente.
	 * 
	 * @throws IllegalEmailException Excepción sobre correos electrónicos no válidos.
	 * @throws IllegalNameException Excepción sobre los ingresos no válidos de nombres.
	 * @throws IllegalSurnameException Excepción sobre los ingresos no válidos de apellidos.
	 * @throws IllegalAddressException Excepción sobre los ingresos no válidos de direcciones de entrega.
	 * @throws IllegalPasswordException Excepción sobre los ingresos no válidos de contraseñas.
	 * @throws IllegalAgeException Excepción sobre los ingresos de usuarios de edades no válidas.
	 * @throws IllegalExpireException Excepción sobre el ingreso de métodos de pago expirados.
	 * @throws IllegalSignException Excepción sobre el ingreso de fechas de alta de paypal no válidas.
	 * @throws IllegalDateException Excepción sobre el ingreso de fechas no válidas.
	 */
	private OftenClient(String emailIN, 
					   String nameIN, 
					   String surnameIN, 
					   String addressIN, 
					   String passwordIN, 
					   String birthDayIN) throws IllegalEmailException, 
												 IllegalNameException, 
												 IllegalSurnameException, 
												 IllegalAddressException, 
												 IllegalPasswordException, 
												 IllegalAgeException, 
												 IllegalExpireException, 
												 IllegalSignException, 
												 IllegalDateException {
		instanceClient(emailIN, nameIN, surnameIN, addressIN);
		setPassword(passwordIN);
		setBirthDay(birthDayIN);
		
		addAddress(addressIN);
	}

	/* OTHERS */
	/**
	 * Método para instanciar de manera controlada los objetos de tipo cliente frecuente.
	 * 
	 * @param emailIN Mail del cliente.
	 * @param nameIN Nombre del cliente.
	 * @param surnameIN Apellido del cliente.
	 * @param addressIN Dirección del cliente.
	 * @param passwordIN Contraseña del cliente.
	 * @param birthDayIN Fecha de nacimiento del cliente.
	 */
	public OftenClient initializeUser(String emailIN, 
			   						String nameIN, 
									String surnameIN, 
									String addressIN, 
									String passwordIN, 
									String birthDayIN){
		
		OftenClient client = null;
		boolean isWrong;
		Scanner scanner = new Scanner(System.in);
		
		do {
			isWrong = false;
			try {
				client = new OftenClient(emailIN, 
					     				 nameIN, 
					     				 surnameIN, 
					     				 addressIN, 
					     				 passwordIN, 
					     				 birthDayIN);
				scanner.close();
				return client;
			}catch(IllegalEmailException eEmail) {
				isWrong = true;
				System.out.println("Reingresar el email: ");
				emailIN = scanner.nextLine().trim();
			}catch(IllegalNameException eName) {
				isWrong = true;
				System.out.println("Reingresar el nombre: ");
				nameIN = scanner.nextLine().trim();
			}catch(IllegalSurnameException eSurname) {
				isWrong = true;
				System.out.println("Reingresar el apellido: ");
				surnameIN = scanner.nextLine().trim();
			}catch(IllegalAddressException eAddress) {
				isWrong = true;
				System.out.println("Reingresar el dirección de envío: ");
				addressIN = scanner.nextLine().trim();
			}catch(IllegalPasswordException ePassword) {
				isWrong = true;
				System.out.println("Reingresar el contraseña: ");
				passwordIN = scanner.nextLine().trim();
			}catch(IllegalDateException eInvalidDate) {
				isWrong = true;
				System.out.println("Reingresar el fecha de nacimiento: ");
				birthDayIN = scanner.nextLine().trim();
			}catch(IllegalAgeException eAge) {
				isWrong = true;
				System.out.println("Reingresar el fecha de nacimiento: ");
				birthDayIN = scanner.nextLine().trim();
			}
		}while(isWrong);
		
		scanner.close();
		return client;
	}
	
	/**
	 * Agregar una compra a la lista de compras del cliente.
	 * 
	 * @param purchaseIN Compra a agregar.
	 */
	public void addPurchase(Purchase purchaseIN) {
		purchaseList.add(purchaseIN);
	}
	
	/**
	 * Agregar una forma de pago al cliente.
	 * 
	 * @param payMethodIN Forma de pago a agregar.
	 */
	public void addPayMethod(PayMethod payMethodIN) {
		payMList.add(payMethodIN);
	}
	
	/**
	 * Agregar una dirección de entrega al cliente.
	 * 
	 * @param addressIN Dirección a agregar.
	 */
	public void addAddress(String addressIN) {
		addrList.add(addressIN);
	}
	
	//TODO Métodos de recuperación de persistencias.
}

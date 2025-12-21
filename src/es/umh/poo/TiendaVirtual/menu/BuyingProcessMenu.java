package es.umh.poo.TiendaVirtual.menu;

import java.util.Scanner;

import es.umh.poo.TiendaVirtual.clients.OftenClient;
import es.umh.poo.TiendaVirtual.clients.RarelyClient;
import es.umh.poo.TiendaVirtual.exceptions.clientExceptions.*;
import es.umh.poo.TiendaVirtual.exceptions.generalExceptions.IllegalDateException;
import es.umh.poo.TiendaVirtual.exceptions.payMethodExceptions.*;
import es.umh.poo.TiendaVirtual.exceptions.productExceptions.IllegalExpireException;
import es.umh.poo.TiendaVirtual.paymethods.CreditCard;
import es.umh.poo.TiendaVirtual.paymethods.PayMethod;
import es.umh.poo.TiendaVirtual.paymethods.PaypalAccount;
import es.umh.poo.TiendaVirtual.persistencies.ClientPersist;
import es.umh.poo.TiendaVirtual.purchases.ProductRequest;
import es.umh.poo.TiendaVirtual.purchases.Purchase;
import es.umh.poo.TiendaVirtual.sendmethods.*;

/**
 * Clase abstracta dedicada al proceso de compra mostrado por pantalla.
 */
public abstract class BuyingProcessMenu {
	
	// Scanner para el ingreso por consola
	private static Scanner scanIN;
	
	/**
	 * Menu de acciones sobre el carrito de compras.
	 * 
	 * @param purchase Compra a realizar.
	 * 
	 * @return Devuelve la compra.
	 */
	public static Purchase listMenu(Purchase purchase) {
		if(scanIN == null)
			scanIN = new Scanner(System.in);
		String options;
		boolean mustContinue = true;
		
		do {
			System.out.println();
			System.out.println("---------------------------------------------");
			System.out.println();
			System.out.println("(F) Formalizar compra");
			System.out.println("(R) Vaciar todos los productos seleccionados");
			System.out.println("(V) Volver al menu anterior");
			System.out.println();
			System.out.println("---------------------------------------------");
			System.out.print("Elegir opción: ");
			options = scanIN.nextLine().trim().toUpperCase();
			if(options.equals("F")) {
				BuyingProcessMenu.initializeProcess(purchase);
				mustContinue = false;
			} else if(options.equals("R")) {
				System.out.println(ColorMenu.GREEN + "La lista ha sido vaciada con éxito" + ColorMenu.RESET);
				return null;
			} else if(options.equals("V")) {
				mustContinue = false;
			} else {
				ErrorMenu.IsNotOption();
			}
		}while(mustContinue);
		return purchase;
	}
	
	/**
	 * Inicializa el proceso por consola y guia al cliente.
	 * 
	 * @param purchase Compra a realizar.
	 */
	public static void initializeProcess(Purchase purchase) {
		if(purchase.getClient() instanceof RarelyClient) {
			System.out.println();
			System.out.println();
			System.out.println("---------------------------------------------");
			System.out.println();
			System.out.println("A continuación, le guiaremos en el proceso de compra del pedido, para ello pasará por los siguientes pasos:");
			System.out.println("	Paso 1. Identificación del comprador");
			System.out.println("	Paso 2. Opción de envío");
			System.out.println("	Paso 3. Dirección de envío");
			System.out.println("	Paso 4. Forma de pago");
			System.out.println("	Paso 5. Resumen y confirmación");
			System.out.println();
			System.out.println("---------------------------------------------");
			
			identificationAsk(purchase);
		} else if(purchase.getClient() instanceof OftenClient) {
			System.out.println();
			System.out.println();
			System.out.println("---------------------------------------------");
			System.out.println();
			System.out.println("A continuación, le guiaremos en el proceso de compra del pedido, para ello pasará por los siguientes pasos:");
			System.out.println("	Paso 1. Opción de envío");
			System.out.println("	Paso 2. Dirección de envío");
			System.out.println("	Paso 3. Forma de pago");
			System.out.println("	Paso 4. Resumen y confirmación");
			System.out.println();
			System.out.println("---------------------------------------------");
			System.out.println();
			
			sendMethodAsk(purchase);
		}
	}
	
	/**
	 * Fase de identificación para clientes ocasionales.
	 * 
	 * @param purchase Compra a realizar.
	 */
	public static void identificationAsk(Purchase purchase) {
		String in;
		boolean isWrong;
		
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.println();
		System.out.println("(I) Ingresar datos de identificación");
		System.out.println("(V) Volver al menu anterior");
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.print("Elegir opción: ");
		
		in = scanIN.nextLine().trim().toUpperCase();
		do {
			if(in.equals("I")) {
				isWrong = false;
			} else if(in.equals("V")) {
				return;
			} else {
				ErrorMenu.IsNotOption();
				isWrong = true;
			}
		}while(isWrong);
		
		// INGRESO DEL NOMBRE
		do {
			isWrong = false;
			System.out.print("Ingresar nombre: ");
			try {
				in = scanIN.nextLine().trim();
				purchase.getClient().setName(in);
			}catch(VoidNameException eName) {
				System.out.println();
				System.out.println(ColorMenu.RED + eName.getMessage() + ColorMenu.RESET);
				isWrong = true;
			}
		}while(isWrong);
		
		// INGRESO DEL APELLIDO
		do {
			isWrong = false;
			System.out.print("Ingresar apellido: ");
			try {
				in = scanIN.nextLine().trim();
				purchase.getClient().setSurname(in);
			}catch(VoidSurnameException eSurname) {
				System.out.println();
				System.out.println(ColorMenu.RED + eSurname.getMessage() + ColorMenu.RESET);
				isWrong = true;
			}
		}while(isWrong);
		
		// INGRESO DEL CORREO ELECTRONICO
		do {
			isWrong = false;
			System.out.print("Ingresar email: ");
			try {
				in = scanIN.nextLine().trim();
				purchase.getClient().setEmail(in);
			}catch(VoidNameException eEmail) {
				System.out.println();
				System.out.println(ColorMenu.RED + eEmail.getMessage() + ColorMenu.RESET);
				isWrong = true;
			}
		}while(isWrong);
		
		sendMethodAsk(purchase);
	}
	
	/**
	 * Fase de selección de método de envío.
	 * 
	 * @param purchase Compra a realizar.
	 */
	public static void sendMethodAsk(Purchase purchase) {
		String in;
		boolean isWrong = false;
		
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.println();
		System.out.println("(1) Entrega hoy (9,99€, mismo día)");
		System.out.println("(2) Envío 1 día (5€, al día siguiente)");
		System.out.println("(3) Envío exprés (3,45€, 3 días laborales)");
		System.out.println("(4) Envío estándar (gratis, 5 días laborales)");
		System.out.println("(V) Volver al menu anterior");
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.print("Elegir opción: ");
		
		in = scanIN.nextLine().trim().toUpperCase();
		do {
			if(in.equals("1")) {
				purchase.setSendMethod(new SendToday());
				isWrong = false;
			} else if(in.equals("2")) {
				purchase.setSendMethod(new SendTomorrow());
				isWrong = false;
			} else if(in.equals("3")) {
				purchase.setSendMethod(new SendExpress());
				isWrong = false;
			} else if(in.equals("4")) {
				purchase.setSendMethod(new SendStandard());
				isWrong = false;
			} else if(in.equals("V")) {
				identificationAsk(purchase);
				isWrong = false;
			} else {
				ErrorMenu.IsNotOption();
				isWrong = true;
			}
		}while(isWrong);
		
		addressAsk(purchase);
	}
	
	/**
	 * Fase de selección de dirección de envío.
	 * 
	 * @param purchase Compra a realizar.
	 */
	public static void addressAsk(Purchase purchase) {
		String in;
		boolean isWrong = false;
		
		// Caso de clientes recurrentes
		if(purchase.getClient() instanceof OftenClient) {
			OftenClient client = (OftenClient)purchase.getClient();
			if(!client.getAddrList().isEmpty()) {
				do {
					System.out.println();
					System.out.println("---------------------------------------------");
					System.out.println();
					System.out.println("(G) Usar una dirección guardada");
					System.out.println("(N) Usar una dirección nueva");
					System.out.println("(V) Volver al menu anterior");
					System.out.println();
					System.out.println("---------------------------------------------");
					System.out.print("Elegir opción: ");
					in = scanIN.nextLine().trim().toUpperCase();
					if(in.equals("G")) {
						addressSelection(client, purchase);
						payMethodAsk(purchase);
						return;
					} else if(in.equals("N")) {
						isWrong = false;
					} else if(in.equals("V")) {
						sendMethodAsk(purchase);
					} else {
						ErrorMenu.IsNotOption();
						isWrong = true;
					}
				}while(isWrong);
			}
		}
		
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.println();
		
		// Caso de clientes ocasionales o direcciones nuevas
		do {
			System.out.print("Ingrese dirección de envío: ");
			try {
				purchase.setAddress(scanIN.nextLine().trim());
				if(purchase.getClient() instanceof OftenClient) {
					OftenClient client = (OftenClient)purchase.getClient();
					do {
						System.out.println();
						System.out.println("Quiere guardar la dirección para futuras compras? (s/n)");
						in = scanIN.nextLine().trim().toUpperCase();
						if(in.equals("S")) {
							client.addAddress(purchase.getAddress());
							ClientPersist.updateClient(client);
							payMethodAsk(purchase);
							isWrong = false;
						} else if (in.equals("N")) {
							isWrong = false;
						} else {
							ErrorMenu.IsNotOption();
							isWrong = true;
						}
					}while(isWrong);
				}
			}catch(VoidAddressException eAddress) {
				System.out.println();
				System.out.println(ColorMenu.RED + eAddress.getMessage() + ColorMenu.RESET);
				isWrong = true;
			}
			
		} while(isWrong);
		payMethodAsk(purchase);
	}
	
	/**
	 * Fase de selección de método de pago.
	 * 
	 * @param purchase Compra a realizar.
	 */
	public static void payMethodAsk(Purchase purchase) {
		String in;
		boolean isWrong = false;
		
		// Caso de clientes recurrentes
		if(purchase.getClient() instanceof OftenClient) {
			OftenClient client = (OftenClient)purchase.getClient();
			if(!client.getPayMList().isEmpty()) {
				do {
					System.out.println();
					System.out.println("---------------------------------------------");
					System.out.println();
					System.out.println("(G) Usar un método de pago guardado");
					System.out.println("(N) Usar un método de pago nuevo");
					System.out.println("(V) Volver al menu anterior");
					System.out.println();
					System.out.println("---------------------------------------------");
					System.out.print("Elegir opción: ");
					in = scanIN.nextLine().trim().toUpperCase();
					if(in.equals("G")) {
						payMSelection(client, purchase);
						summaryAndConfirmation(purchase);
						return;
					} else if(in.equals("N")) {
						isWrong = false;
					} else if(in.equals("V")) {
						addressAsk(purchase);
					} else {
						ErrorMenu.IsNotOption();
						isWrong = true;
					}
				}while(isWrong);
			}
		}
		
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.println();
		
		// Caso de clientes ocasionales o direcciones nuevas
		do {
			System.out.print("Ingrese un método de pago: ");
			try {
				purchase.setPayMethod(inPayMethod(purchase));
				if(purchase.getClient() instanceof OftenClient) {
					OftenClient client = (OftenClient)purchase.getClient();
					do {
						System.out.println();
						System.out.println("Quiere guardar el método de pago para futuras compras? (s/n)");
						in = scanIN.nextLine().trim().toUpperCase();
						if(in.equals("S")) {
							client.addPayMethod(purchase.getPayMethod());
							ClientPersist.updateClient(client);
							isWrong = false;
						} else if (in.equals("N")) {
							isWrong = false;
						} else {
							ErrorMenu.IsNotOption();
							isWrong = true;
						}
					}while(isWrong);
				}
			}catch(IllegalExpireException eExpire) {
				System.out.println();
				System.out.println(ColorMenu.RED + eExpire.getMessage() + ColorMenu.RESET);
				isWrong = true;
			}catch(IllegalSignException eSign) {
				System.out.println();
				System.out.println(ColorMenu.RED + eSign.getMessage() + ColorMenu.RESET);
				isWrong = true;
			}
		} while(isWrong);
		
		summaryAndConfirmation(purchase);
	}
	
	/**
	 * Fase de resumen y confirmación de compra.
	 * 
	 * @param purchase Compra a realizar.
	 */
	public static void summaryAndConfirmation(Purchase purchase) {
		String in;
		boolean isWrong;
		
		System.out.println();
		System.out.println();
		System.out.println(ColorMenu.GREEN + "---------------------------------------------" + ColorMenu.RESET);
		System.out.println();
		System.out.println(ColorMenu.YELLOW + "RESUMEN DE COMPRA" + ColorMenu.RESET);
		showSummary(purchase);
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.println();
		System.out.println("(R) Realizar pedido");
		System.out.println("(D) Descartar pedido");
		System.out.println("(V) Volver al menu anterior");
		System.out.println();
		System.out.println(ColorMenu.GREEN + "---------------------------------------------" + ColorMenu.RESET);
		System.out.print("Elegir opción: ");
		do {
			in = scanIN.nextLine().trim().toUpperCase();
			if(in.equals("R")) {
				purchase.getPayMethod().pay();
				isWrong = false;
			} else if(in.equals("D")) {
				isWrong = false;
				return;
			} else if(in.equals("V")) {
				payMethodAsk(purchase);
				isWrong = false;
			} else {
				ErrorMenu.IsNotOption();
				isWrong = true;
			}
		}while(isWrong);
	}
	
	/**
	 * Selección de direcciones previamente ingresadas en clientes recurrentes.
	 * 
	 * @param client Cliente responsable de dirección.
	 * @param purchase Compra a realizar.
	 */
	public static void addressSelection(OftenClient client, Purchase purchase) {
		String in;
		int i = 1;
		
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.println();
		for(String address : client.getAddrList()) {
			System.out.println("(" + i + ") " + address);
		}
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.print("Elegir opción: ");
		in = scanIN.nextLine().trim();
		i = Integer.parseInt(in);
		
		purchase.setAddress(client.getAddrList().get(i-1));
	}
	
	/**
	 * Selección de métodos de pago ya almacenados por el cliente recurrente.
	 * 
	 * @param client Clientes responsables de los métodods de pago.
	 * @param purchase Compra a realizar.
	 */
	public static void payMSelection(OftenClient client, Purchase purchase) {
		String in;
		int i = 1;
		
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.println();
		for(PayMethod payM : client.getPayMList()) {
			System.out.println("(" + i + ") " + payM);
		}
		System.out.println();
		System.out.println("---------------------------------------------");
		System.out.print("Elegir opción: ");
		in = scanIN.nextLine().trim();
		i = Integer.parseInt(in);
		
		purchase.setPayMethod(client.getPayMList().get(i-1));
	}
	
	/**
	 * Solicita el ingreso de un método de pago.
	 * 
	 * @param purchase Compra a realizar.
	 * 
	 * @return Devuelve el método de pago.
	 */
	public static PayMethod inPayMethod(Purchase purchase) {
		CreditCard card;
		PaypalAccount account;
		
		String in;
		boolean isWrong = false;
		
		System.out.println();
		System.out.println("(C) Tarjeta de crédito");
		System.out.println("(P) Cuenta de Paypal");
		System.out.println("(V) Volver al menu anterior");
		do {
			System.out.println();
			System.out.println("---------------------------------------------");
			System.out.print("Elegir opción: ");
			in = scanIN.nextLine().trim().toUpperCase();
			if(in.equals("C")) {
				card = new CreditCard();
				
				System.out.println();
				System.out.println();
				
				// INGRESO DEL TITULAR
				do {
					isWrong = false;
					System.out.print("Ingrese el titular de la tarjeta: ");
					in = scanIN.nextLine().trim();
					try {
						card.setHolder(in);
					}catch(VoidHolderException eHolder) {
						System.out.println();
						System.out.println(ColorMenu.RED + eHolder.getMessage() + ColorMenu.RESET);
						isWrong = true;
					}
				}while(isWrong);
				
				// INGRESO DEL NUMERO DE LA TARJETA
				do {
					isWrong = false;
					System.out.print("Ingrese el número de la tarjeta: ");
					in = scanIN.nextLine().trim();
					try {
						card.setNumberCard(in);
					}catch(VoidNumberCardException eVoidNumber) {
						System.out.println();
						System.out.println(ColorMenu.RED + eVoidNumber.getMessage() + ColorMenu.RESET);
						isWrong = true;
					}catch(InvalidNumberCardException eInvalidNumber) {
						System.out.println();
						System.out.println(ColorMenu.RED + eInvalidNumber.getMessage() + ColorMenu.RESET);
						isWrong = true;
					}
				}while(isWrong);
				
				// INGRESO DE LA CADUCIDAD DE LA TARJETA
				do {
					isWrong = false;
					System.out.print("Ingrese la fecha de caducidad de la tarjeta (mm/aaaa): ");
					in = scanIN.nextLine().trim();
					try {
						card.setExpireDate(in);
					}catch(VoidExpireDateException eVoidExpire) {
						System.out.println();
						System.out.println(ColorMenu.RED + eVoidExpire.getMessage() + ColorMenu.RESET);
						isWrong = true;
					}catch(ExpiredCardException eExpired) {
						System.out.println();
						System.out.println(ColorMenu.RED + eExpired.getMessage() + ColorMenu.RESET);
						isWrong = true;
					}catch(IllegalDateException eDate) {
						System.out.println();
						System.out.println(ColorMenu.RED + eDate.getMessage() + ColorMenu.RESET);
						isWrong = true;
					}
				}while(isWrong);
				
				// INGRESO DEL CODIGO CVC DE LA TARJETA
				do {
					isWrong = false;
					System.out.print("Ingrese el código cvc de la tarjeta: ");
					in = scanIN.nextLine().trim();
					try {
						card.setCvcCode(in);
					}catch(VoidCVCException eVoidCVC) {
						System.out.println();
						System.out.println(ColorMenu.RED + eVoidCVC.getMessage() + ColorMenu.RESET);
						isWrong = true;
					}
				}while(isWrong);
				System.out.println();
				
				return (PayMethod)card;
			} else if(in.equals("P")) {
				account = new PaypalAccount();
				
				System.out.println();
				System.out.println();
				
				// INGRESO DEL USUARIO DE PAYPAL
				do {
					isWrong = false;
					System.out.print("Ingrese el usuario de Paypal: ");
					in = scanIN.nextLine().trim();
					try {
						account.setUser(in);
					}catch(VoidUserException eVoidUser) {
						System.out.println();
						System.out.println(ColorMenu.RED + eVoidUser.getMessage() + ColorMenu.RESET);
						isWrong = true;
					}
				}while(isWrong);
				
				// INGRESO DE LA FECHA DE ALTA DEL USUARIO
				do {
					isWrong = false;
					System.out.print("Ingrese la fecha de alta del usuario: ");
					in = scanIN.nextLine().trim();
					try {
						account.setSignUpDate(in);
					}catch(VoidSignUpDateException eVoidSignDate) {
						System.out.println();
						System.out.println(ColorMenu.RED + eVoidSignDate.getMessage() + ColorMenu.RESET);
						isWrong = true;
					}catch(IllegalSignException eInvalidSignDate) {
						System.out.println();
						System.out.println(ColorMenu.RED + eInvalidSignDate.getMessage() + ColorMenu.RESET);
						isWrong = true;
					}
				}while(isWrong);
				
				System.out.println();
				
				return (PayMethod)account;
			} else if(in.equals("V")) {
				addressAsk(purchase);
				isWrong = false;
			} else {
				ErrorMenu.IsNotOption();
				isWrong = true;
			}
		}while(isWrong);
		return null;
	}
	
	/**
	 * Enseña el resumen de la lista de compra.
	 * 
	 * @param purchase Compra a realizar.
	 */
	public static void showSummary(Purchase purchase) {
		PaypalAccount account;
		CreditCard card;
		String item;
		
		for(ProductRequest request : purchase.getPurchaseList()) {
			item = ProductService.stringFromRequest(request);
			
			System.out.println("-----------------------------------------");
			System.out.println(item);
			System.out.println("-----------------------------------------");
		}
		System.out.println();
		System.out.println("Método de envío: " + purchase.getSendMethod().getDescription());
		System.out.println("Dirección de envío: " + purchase.getAddress());
		if(purchase.getPayMethod() instanceof CreditCard) {
			card = (CreditCard) purchase.getPayMethod();
			System.out.println("Método de pago: " + card.getNumberCard());
		} else if(purchase.getPayMethod() instanceof PaypalAccount) {
			account = (PaypalAccount) purchase.getPayMethod();
			System.out.println("Método de pago: " + account.getUser());
		}
	}
}

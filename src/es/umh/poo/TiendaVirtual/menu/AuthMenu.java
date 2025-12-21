package es.umh.poo.TiendaVirtual.menu;

import java.util.Scanner;

import es.umh.poo.TiendaVirtual.clients.OftenClient;
import es.umh.poo.TiendaVirtual.clients.RarelyClient;
import es.umh.poo.TiendaVirtual.exceptions.clientExceptions.IllegalAgeException;
import es.umh.poo.TiendaVirtual.exceptions.clientExceptions.IllegalEmailException;
import es.umh.poo.TiendaVirtual.exceptions.clientExceptions.IllegalPasswordException;
import es.umh.poo.TiendaVirtual.exceptions.clientExceptions.VoidAddressException;
import es.umh.poo.TiendaVirtual.exceptions.clientExceptions.VoidNameException;
import es.umh.poo.TiendaVirtual.exceptions.clientExceptions.VoidSurnameException;
import es.umh.poo.TiendaVirtual.exceptions.generalExceptions.IllegalDateException;

/**
 * Clase abstracta dedicada las autenticaciones de perfiles de usuario.
 */
public abstract class AuthMenu {
	
	/* ATRIBUTOS */
	private static Scanner scanIN;
	
	/* OTHERS */
	/**
	 * Muestreo por pantalla y extracción de credenciales para autenticación en el logueo.
	 * 
	 * @return Devuelve el cliente autenticado.
	 */
	public static OftenClient loginMenu() {
		if(scanIN == null)
			scanIN = new Scanner(System.in);
		
		OftenClient clientAuth;
		String emailIN, pswdIN;
		boolean mustContinue;
		
		do {
			mustContinue = false;
			
			System.out.println();
			
			System.out.print("Ingresar el email: ");
			emailIN = scanIN.nextLine().trim();
			
			System.out.print("Ingresar la contraseña: ");
			pswdIN = scanIN.nextLine().trim();
			
			System.out.println();
			
			clientAuth = AuthService.loginClient(emailIN, pswdIN);
			
			if(clientAuth == null) {
				mustContinue = true;
				System.out.print("Quiere reintentar el logueo (s/n): ");
				if(scanIN.nextLine().trim().toUpperCase().equals("N"))
					mustContinue = false;
			}
				
			System.out.println();
			
		}while(mustContinue);
		
		if(clientAuth == null)
			return null;
		
		System.out.println("---------------------------------------------");
		
		System.out.println("Bienvenido de nuevo, " + clientAuth.getName());
		
		return clientAuth;
	}

	/**
	 * Muestreo y extracción de credenciales para el registro de un nuevo perfil.
	 * 
	 * @return Devuelve el cliente registrado.
	 */
	public static OftenClient registerMenu() {
		if(scanIN == null)
			scanIN = new Scanner(System.in);
		
		OftenClient user = new OftenClient();
	
		boolean isWrong;
		
		// INGRESO DEL NOMBRE
		do {
			isWrong = false;
			System.out.print("Ingresar nombre: ");
			try {
				user.setName(scanIN.nextLine().trim());
			}catch(VoidNameException eName) {
				System.out.println(ColorMenu.RED + eName.getMessage() + ColorMenu.RESET);
				System.out.println(ColorMenu.YELLOW + "Debe reingresar el nombre" + ColorMenu.RESET);
				System.out.println();
				isWrong = true;
			}
		}while(isWrong);
		
		// INGRESO DEL APELLIDO
		do {
			isWrong = false;
			System.out.print("Ingresar apellido: ");
			try {
				user.setSurname(scanIN.nextLine().trim());
			}catch(VoidSurnameException eSurname) {
				System.out.println(ColorMenu.RED + eSurname.getMessage() + ColorMenu.RESET);
				System.out.println(ColorMenu.YELLOW + "Debe reingresar el apellido" + ColorMenu.RESET);
				System.out.println();
				isWrong = true;
			}
		}while(isWrong);
		
		// INGRESO DEL EMAIL
		do {
			isWrong = false;
			System.out.print("Ingresar email: ");
			try {
				user.setEmail(scanIN.nextLine().trim());
			}catch(IllegalEmailException eEmail) {
				System.out.println(ColorMenu.RED + eEmail.getMessage() + ColorMenu.RESET);
				System.out.println(ColorMenu.YELLOW + "Debe reingresar el email" + ColorMenu.RESET);
				System.out.println();
				isWrong = true;
			}
		}while(isWrong);
		
		// INGRESO DE LA DIRECCION DE ENVIO
		do {
			isWrong = false;
			System.out.print("Ingresar una dirección de envío: ");
			try {
				user.setAddress(scanIN.nextLine().trim());
				user.addAddress(user.getAddress());
			}catch(VoidAddressException eAddress) {
				System.out.println(ColorMenu.RED + eAddress.getMessage() + ColorMenu.RESET);
				System.out.println(ColorMenu.YELLOW + "Debe reingresar la dirección de envío" + ColorMenu.RESET);
				System.out.println();
				isWrong = true;
			}
		}while(isWrong);
		
		// INGRESO DE LA FECHA DE NACIMIENTO
		do {
			isWrong = false;
			System.out.print("Ingresar la fecha de nacimiento (dd/mm/aaaa): ");
			try {
				user.setBirthDay(scanIN.nextLine().trim());
			}catch(IllegalDateException eDate) {
				System.out.println(ColorMenu.RED + eDate.getMessage() + ColorMenu.RESET);
				System.out.println(ColorMenu.YELLOW + "Debe reingresar la fecha, recuerde el formato (dd/mm/aaaa)" + ColorMenu.RESET);
				System.out.println();
				isWrong = true;
			}catch(IllegalAgeException eAge) {
				System.out.println(ColorMenu.RED + eAge.getMessage() + ColorMenu.RESET);
				System.out.println();
				return null;
			}		
		}while(isWrong);
		
		// INGRESO DE LA CONTRASEÑA
		do {
			isWrong = false;
			System.out.print("Ingresar una contraseña: ");
			try {
				user.setPassword(scanIN.nextLine().trim());
			}catch(IllegalPasswordException ePswd) {
				System.out.println(ColorMenu.RED + ePswd.getMessage() + ColorMenu.RESET);
				System.out.println(ColorMenu.YELLOW + "Debe reingresar la contraseña" + ColorMenu.RESET);
				System.out.println();
				isWrong = true;
			}
		}while(isWrong);
		
		AuthService.registClient(user);
		
		return user;
	}
	
	/**
	 * Muestreo del ingreso de perfiles de invitados.
	 * 
	 * @return Devuelve el cliente a ingresar.
	 */
	public static RarelyClient enterGuest() {
		RarelyClient guest = new RarelyClient();
		
		System.out.println();
		
		System.out.println("---------------------------------------------");
		
		System.out.println("Bienvenido invitado");
		
		return guest;
	}

}

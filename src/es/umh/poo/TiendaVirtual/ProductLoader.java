package es.umh.poo.TiendaVirtual;

import java.util.Scanner;

import es.umh.poo.TiendaVirtual.products.*;
import es.umh.poo.TiendaVirtual.purchases.VirtualShop;

/**
 * Carga productos a la lista de productos.
 */
public class ProductLoader {

	/**
	 * Método principal.
	 * 
	 * @param args No hace uso.
	 */
	public static void main(String[] args) {
		
		Scanner scanIN = new Scanner(System.in);
		String type;
		boolean quiereCargar;
		
		VirtualShop shop = VirtualShop.getInstance();
		
		FoodStuff food;
		DiskStuff disk;
		BookStuff book;

		do {
			System.out.println("Cargar producto? (s/n)");
			
			// CONFIRMACION
			if((scanIN.nextLine().trim()).equals("s"))
				quiereCargar = true;
			else
				quiereCargar = false;
			
			// LOADER
			if(quiereCargar) {
				System.out.println("Tipo de producto? (f/d/b)");
				type = scanIN.nextLine().trim();
				if(type.equals("f")) {
					food = new FoodStuff();
					
					System.out.print("Descripción: "); food.setDescript(scanIN.nextLine().trim());
					System.out.print("Precio sin IVA: "); food.setPriceNoTax(Double.parseDouble(scanIN.nextLine().trim()));
					System.out.print("Fecha de caducidad (dd/mm/aaaa): "); food.setExpireDay(scanIN.nextLine().trim());
					
					shop.addProduct(food);
					
				}else if(type.equals("d")){
					disk = new DiskStuff();
					
					System.out.print("Descripción: "); disk.setDescript(scanIN.nextLine().trim());
					System.out.print("Precio sin IVA: "); disk.setPriceNoTax(Double.parseDouble(scanIN.nextLine().trim()));
					System.out.print("Autor: "); disk.setAutorName(scanIN.nextLine().trim());
					System.out.print("Categoría: "); disk.setCategory(scanIN.nextLine().trim());
					
					shop.addProduct(disk);
					
				}else if(type.equals("b")){
					book = new BookStuff();
					
					System.out.print("Descripción: "); book.setDescript(scanIN.nextLine().trim());
					System.out.print("Precio sin IVA: "); book.setPriceNoTax(Double.parseDouble(scanIN.nextLine().trim()));
					System.out.print("Título: "); book.setTitle(scanIN.nextLine().trim());
					System.out.print("Autor: "); book.setAutor(scanIN.nextLine().trim());
					System.out.print("Editorial: "); book.setEditorial(scanIN.nextLine().trim());
					System.out.print("Código ISBN: "); book.setIsbnCode(scanIN.nextLine().trim());
					
					shop.addProduct(book);
					
				}else {
					System.out.println("No existe producto");
				}
				
				System.out.println();
			}
		}while(quiereCargar);
		
		scanIN.close();
	}

}

package es.umh.poo.TiendaVirtual.products;

import es.umh.poo.TiendaVirtual.exceptions.productExceptions.NegativePriceException;
import es.umh.poo.TiendaVirtual.exceptions.productExceptions.NegativeStockException;

/**
 * Clase de los productos del tipo disco de música.
 */
public class DiskStuff extends Product{
	
	/* ATRIBUTOS */
	private String autorName;
	private MusicCategory category;
	
	/* SETTERS */
	/**
	 * Método set de la categoría musical del disco.
	 * 
	 * @param category Categoría del disco.
	 */
	public void setCategory(MusicCategory categoryIN) {
		this.category = categoryIN;
	}
	
	/**
	 * Método set del nombre del autor.
	 * 
	 * @param autorNameIN Nombre del autor.
	 */
	public void setAutorName(String autorNameIN) {
		this.autorName = autorNameIN;
	}
	
	/* GETTERS */
	/**
	 * Método get de la categoría musical del disco.
	 * 
	 * @return Devuelve la categoría muscial del disco.
	 */
	public MusicCategory getCategory() {
		return category;
	}
	
	/**
	 * Método get del nombre del autor.
	 * 
	 * @return Devuelve el nombre del autor.
	 */
	public String getAutorName() {
		return autorName;
	}

	/* BUILDERS */
	/**
	 * Constructor del producto del tipo disco de música.
	 * 
	 * @param descriptIN Descripción del disco.
	 * @param amountIN Stock del disco.
	 * @param priceNoTaxIN Precio sin impuestos del disco.
	 * @param autorNameIN Nombre del autor del disco.
	 * @param categoryIN Categoría del disco.
	 * 
	 * @throws NegativePriceException Excepción lanzada para precios negativos.
	 * @throws NegativeStockException Excepción lanzada para cantidades negativas de productos.
	 */
	private DiskStuff(String descriptIN, 
					 int amountIN, 
					 double priceNoTaxIN, 
					 String autorNameIN, 
					 MusicCategory categoryIN) throws NegativePriceException,
	 												  NegativeStockException{
		productType = this.getClass().getName();
		
		setRefCode();
		setDescript(descriptIN);
		setAmount(amountIN);
		setPriceNoTax(priceNoTaxIN);
		
		setAutorName(autorNameIN);
		setCategory(categoryIN);
	}
	
	/* CONTROL INSTANCE */
	/**
	 * Método para la instanciación controlada de productos de discos musicales.
	 * 
	 * @param descriptIN Descripción del disco.
	 * @param amountIN Stock del disco.
	 * @param priceNoTaxIN Precio sin impuestos del disco.
	 * @param autorNameIN Nombre del autor del disco.
	 * @param categoryIN Categoría del disco.
	 * 
	 * @return Devuelve la instancia del objeto.
	 */
	public static DiskStuff instanceProduct(String descriptIN, 
			 					  			int amountIN, 
			 					  			double priceNoTaxIN, 
			 					  			String autorNameIN, 
			 					  			MusicCategory categoryIN) {
		DiskStuff disk = null;
		try {
			disk = new DiskStuff(descriptIN, 
					  			 amountIN, 
								 priceNoTaxIN, 
								 autorNameIN, 
								 categoryIN);
			return disk;
		}catch(NegativePriceException ePrice) {
			System.out.println(ePrice.getMessage());
		}catch(NegativeStockException eAmount) {
			System.out.println(eAmount.getMessage());
		} //Agregar catch para nuevas excepciones
		return null;
	}
	
	/* OTHERS */
}

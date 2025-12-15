package es.umh.poo.TiendaVirtual.products;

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
	 */
	public DiskStuff(String descriptIN, 
					 int amountIN, 
					 double priceNoTaxIN, 
					 String autorNameIN, 
					 MusicCategory categoryIN) {
		setRefCode();
		setDescript(descriptIN);
		setAmount(amountIN);
		setPriceNoTax(priceNoTaxIN);
		
		setAutorName(autorNameIN);
		setCategory(categoryIN);
	}
}

package es.umh.poo.TiendaVirtual.products;

import es.umh.poo.TiendaVirtual.interfaces.IShowable;

/**
 * Clase de los productos del tipo disco de música.
 */
public class DiskStuff extends Product implements IShowable{
	
	/* ATRIBUTOS */
	private String autorName;
	private MusicCategory category;
	
	/* SETTERS */
	/**
	 * Método set de la categoría musical del disco.
	 * 
	 * @param categoryIN Categoría del disco ingresada como cadena.
	 */
	public void setCategory(String categoryIN) {
		if(categoryIN.toUpperCase().equals("ROCK"))
			this.category = MusicCategory.ROCK;
		else if(categoryIN.toUpperCase().equals("POP"))
			this.category = MusicCategory.POP;
		else if(categoryIN.toUpperCase().equals("RAP"))
			this.category = MusicCategory.RAP;
		else
			this.category = MusicCategory.UNKNOWN;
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
	public String getCategory() {
		if(category.equals(MusicCategory.ROCK))
			return "ROCK";
		else if(category.equals(MusicCategory.POP))
			return "POP";
		else if(category.equals(MusicCategory.RAP))
			return "RAP";
		else
			return "UNKNOWN";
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
	 */
	public DiskStuff(){
		productType = this.getClass().getName();
		setRefCode();
	}
	
	/* OTHERS */
	@Override
	/**
	 * Este método devuelve una cadena con la información del producto, implementa el método para los objetos de tipo disco de música. (Overrided)
	 * 
	 * @param product Producto a mostrar.
	 * 
	 * @return Devuelve la cadena para posteriormente mostrar por pantalla.
	 */
	public String dameCadena() {
		
		StringBuilder sb = new StringBuilder();
		
		sb.append("Código: " + this.getRefCode() + "\n");
		sb.append("Descripción: " + this.getDescript() + "\n");
		sb.append("Precio sin IVA: " + this.getPriceNoTax() + "\n");
		sb.append("Precio: " + this.getPriceWTax() + "\n");
		sb.append("Autor: " + this.getAutorName() + "\n");
		sb.append("Categoría: " + this.getCategory() + "\n");
		
		String cadena = sb.toString();
		
		return cadena;
	}
}

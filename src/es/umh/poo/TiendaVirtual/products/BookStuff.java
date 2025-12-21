package es.umh.poo.TiendaVirtual.products;

import es.umh.poo.TiendaVirtual.interfaces.IShowable;

/**
 * Clase de los productos del tipo libro.
 */
public class BookStuff extends Product implements IShowable{
	
	/* ATRIBUTOS */
	private String isbnCode;
	private String title;
	private String autor;
	private String editorial;
	
	private static final double TAX_PART = 0.1;
	
	/* SETTERS */
	/**
	 * Método set para la editorial del libro.
	 * 
	 * @param editorial Editorial del libro.
	 */
	public void setEditorial(String editorial) {
		this.editorial = editorial;
	}

	/**
	 * Método set para el autor del libro.
	 * 
	 * @param autor Autor del libro.
	 */
	public void setAutor(String autor) {
		this.autor = autor;
	}

	/**
	 * Método set para el título del libro.
	 * 
	 * @param title Título del libro.
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * Método set para el código ISBN del libro.
	 * 
	 * @param isbnCode Código ISBN del libro.
	 */
	public void setIsbnCode(String isbnCode) {
		this.isbnCode = isbnCode;
	}
	
	/* GETTERS */
	/**
	 * Método get de la editorial del libro.
	 * 
	 * @return Devuelve la editorial del libro.
	 */
	public String getEditorial() {
		return editorial;
	}

	/**
	 * Método get del autor del libro.
	 * 
	 * @return Devuelve el autor del libro.
	 */
	public String getAutor() {
		return autor;
	}

	/**
	 * Método get del título del libro.
	 * 
	 * @return Devuelve el título del libro.
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Método get del código ISBN del libro.
	 * 
	 * @return Devuelve el código ISBN del libro.
	 */
	public String getIsbnCode() {
		return isbnCode;
	}
	
	/* BUILDERS */
	/**
	 * Constructor de los productos del tipo libro.
	 */
	public BookStuff(){
		productType = this.getClass().getName();
		setRefCode();
	}
	
	/* OTHERS */
	@Override
	/**
	 * Método que aplicará el impuesto pertinente al precio del producto. (Overrided)
	 */
	public void taxPrice() {
		setPriceWTax(getPriceNoTax() * (1+TAX_PART));
	}
	
	@Override
	/**
	 * Este método devuelve una cadena con la información del producto, implementa el método para los objetos de tipo libros. (Overrided)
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
		sb.append("Título: " + this.getTitle() + "\n");
		sb.append("Autor: " + this.getAutor() + "\n");
		sb.append("Editorial: " + this.getEditorial() + "\n");
		sb.append("Código ISBN: " + this.getIsbnCode() + "\n");
		
		String cadena = sb.toString();
		
		return cadena;
	}
}

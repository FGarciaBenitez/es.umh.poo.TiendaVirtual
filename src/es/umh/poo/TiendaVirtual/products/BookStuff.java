package es.umh.poo.TiendaVirtual.products;

/**
 * Clase de los productos del tipo Libro.
 */
public class BookStuff extends Product{
	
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
	 * 
	 * @param descriptIN Decripción del libro.
	 * @param amountIN Stock del libro.
	 * @param priceNoTaxIN Precio sin impuestos del libro.
	 * @param isbnCodeIN Código ISBN del libro.
	 * @param titleIN Título del libro.
	 * @param autorIN Autor del libro.
	 * @param editorialIN Editorial del libro.
	 */
	public BookStuff(String descriptIN,
					 int amountIN, 
					 double priceNoTaxIN, 
					 String isbnCodeIN, 
					 String titleIN, 
					 String autorIN, 
					 String editorialIN) {
		setRefCode();
		setDescript(descriptIN);
		setAmount(amountIN);
		setPriceNoTax(priceNoTaxIN);
		
		setIsbnCode(isbnCodeIN);
		setTitle(titleIN);
		setAutor(autorIN);
		setEditorial(editorialIN);
	}
	
	/* OTHERS */
	@Override
	/**
	 * Método que aplicará el impuesto pertinente al precio del producto.
	 */
	public void taxPrice() {
		setPriceWTax(getPriceNoTax() * (1+TAX_PART));
	}
}

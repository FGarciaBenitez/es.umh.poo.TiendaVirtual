package es.umh.poo.TiendaVirtual.interfaces;

/**
 * Interfaz utilizada para mostrar los productos. (Polimorfismo)
 */
public interface IShowable {
	
	/**
	 * Genera un string de muestreo del producto.
	 * 
	 * @return Devuelve un string con el formato y los datos de cada producto.
	 */
	String dameCadena();
}

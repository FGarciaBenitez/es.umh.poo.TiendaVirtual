package es.umh.poo.TiendaVirtual.sendmethods;

/**
 * Clase para los envíos en el mismo día.
 */
public class SendToday extends SendMethod{
	
	/* CONSTANTES */
	private static final String DESCRIPTION = "Envío a realizar en el mismo día de la compra";
	private static final double PRICE = 9.99;
	private static final int DAYSTORECEIVE = 0;

	/* BUILDERS */
	/**
	 * Constructor que seteará los atributos del método de envío a los propios de sí mismo.
	 */
	public SendToday() {
		sendMethodType = this.getClass().getName();
		
		setDescription(DESCRIPTION);
		setPrice(PRICE);
		setDaysToReceive(DAYSTORECEIVE);
	}
}

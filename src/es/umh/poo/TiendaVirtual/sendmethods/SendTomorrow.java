package es.umh.poo.TiendaVirtual.sendmethods;

/**
 * Clase para los envíos en 1 día.
 */
public class SendTomorrow extends SendMethod{

	/* CONSTANTES */
	private static final String DESCRIPTION = "Envío a realizar el día siguiente a la compra";
	private static final double PRICE = 5;
	private static final int DAYSTORECEIVE = 1;

	/* BUILDERS */
	/**
	 * Constructor que seteará los atributos del método de envío a los propios de sí mismo.
	 */
	public SendTomorrow() {
		sendMethodType = this.getClass().getName();
		
		setDescription(DESCRIPTION);
		setPrice(PRICE);
		setDaysToReceive(DAYSTORECEIVE);
	}
}

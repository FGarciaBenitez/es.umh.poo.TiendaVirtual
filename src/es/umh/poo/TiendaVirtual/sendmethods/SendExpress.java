package es.umh.poo.TiendaVirtual.sendmethods;

/**
 * Clase para los envíos en 3 días.
 */
public class SendExpress extends SendMethod{

	/* CONSTANTES */
	private static final String DESCRIPTION = "Envío a realizar en 3 días laborales";
	private static final double PRICE = 3.45;
	private static final int DAYSTORECEIVE = 3;

	/* BUILDERS */
	/**
	 * Constructor que seteará los atributos del método de envío a los propios de sí mismo.
	 */
	public SendExpress() {
		sendMethodType = this.getClass().getName();
		
		setDescription(DESCRIPTION);
		setPrice(PRICE);
		setDaysToReceive(DAYSTORECEIVE);
	}
}

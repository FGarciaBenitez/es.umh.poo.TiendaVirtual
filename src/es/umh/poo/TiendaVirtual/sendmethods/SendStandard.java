package es.umh.poo.TiendaVirtual.sendmethods;

/**
 * Clase para los envíos en 5 días.
 */
public class SendStandard extends SendMethod{

	/* CONSTANTES */
	private static final String DESCRIPTION = "Envío a realizar en 5 días laborales";
	private static final double PRICE = 0;
	private static final int DAYSTORECEIVE = 5;

	/* BUILDERS */
	/**
	 * Constructor que seteará los atributos del método de envío a los propios de sí mismo.
	 */
	public SendStandard() {
		sendMethodType = this.getClass().getName();
		
		setDescription(DESCRIPTION);
		setPrice(PRICE);
		setDaysToReceive(DAYSTORECEIVE);
	}
}

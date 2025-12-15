package es.umh.poo.TiendaVirtual.sendmethods;

public class SendExpress extends SendMethod{

	private static final String DESCRIPTION = "Envío a realizar en 3 días laborales";
	private static final double PRICE = 3.45;
	private static final int DAYSTORECEIVE = 3;

	public SendExpress() {
		setDescription(DESCRIPTION);
		setPrice(PRICE);
		setDaysToReceive(DAYSTORECEIVE);
	}
}

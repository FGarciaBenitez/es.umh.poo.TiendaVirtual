package es.umh.poo.TiendaVirtual.sendmethods;

public class SendTomorrow extends SendMethod{

	private static final String DESCRIPTION = "Envío a realizar el día siguiente a la compra";
	private static final double PRICE = 5;
	private static final int DAYSTORECEIVE = 1;

	public SendTomorrow() {
		setDescription(DESCRIPTION);
		setPrice(PRICE);
		setDaysToReceive(DAYSTORECEIVE);
	}
}

package es.umh.poo.TiendaVirtual.sendmethods;

public class SendToday extends SendMethod{
	
	private static final String DESCRIPTION = "Envío a realizar en el mismo día de la compra";
	private static final double PRICE = 9.99;
	private static final int DAYSTORECEIVE = 0;

	public SendToday() {
		setDescription(DESCRIPTION);
		setPrice(PRICE);
		setDaysToReceive(DAYSTORECEIVE);
	}
}

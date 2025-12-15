package es.umh.poo.TiendaVirtual.sendmethods;

public class SendStandard extends SendMethod{

	private static final String DESCRIPTION = "Envío a realizar en 5 días laborales";
	private static final double PRICE = 0;
	private static final int DAYSTORECEIVE = 5;

	public SendStandard() {
		setDescription(DESCRIPTION);
		setPrice(PRICE);
		setDaysToReceive(DAYSTORECEIVE);
	}
}

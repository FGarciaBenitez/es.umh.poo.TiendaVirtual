package es.umh.poo.TiendaVirtual.sendmethods;

/**
 * Clase dedicada para los métodos de envío.
 */
public class SendMethod {
	
	/* ATRIBUTOS */
	private String description;
	private double price;
	private int daysToReceive;
	
	/* SETTER */
	/**
	 * Método set para los días que tardará en hacerse el envío de la compra.
	 * 
	 * @param daysToReceive Días que tardará en recibirse la compra.
	 */
	private void setDaysToReceive(int daysToReceive) {
		this.daysToReceive = daysToReceive;
	}

	/**
	 * Método set para el precio de envío.
	 * 
	 * @param price Precio del envío.
	 */
	private void setPrice(double price) {
		this.price = price;
	}

	/**
	 * Método set para la descripción del envío
	 * 
	 * @param description Descripción del envío.
	 */
	private void setDescription(String description) {
		this.description = description;
	}

	/* GETTER */
	/**
	 * Método get de los días que tardará en hacerse el envío de la compra.
	 * 
	 * @return Devuelve los días que tardará en efectuarse el envío.
	 */
	public int getDaysToReceive() {
		return daysToReceive;
	}

	/**
	 * Método get del precio de envío.
	 * 
	 * @return Devuelve el precio de envío.
	 */
	public double getPrice() {
		return price;
	}

	/**
	 * Método get de la descripción del envío.
	 * 
	 * @return Devuelve la descripción del envío.
	 */
	public String getDescription() {
		return description;
	}

	/* BUILDER */
	/**
	 * Constructor del método de envío.
	 */
	public SendMethod(SendOption option) {
		switch(option) {
		
		case SendOption.TODAY:
			setDaysToReceive(SendToday.DAYSTORECEIVE);
			setPrice(SendToday.PRICE);
			setDescription(SendToday.DESCRIPTION);
			break;
			
		case SendOption.TOMORROW:
			setDaysToReceive(SendTomorrow.DAYSTORECEIVE);
			setPrice(SendTomorrow.PRICE);
			setDescription(SendTomorrow.DESCRIPTION);
			break;
			
		case SendOption.EXPRESS:
			setDaysToReceive(SendExpress.DAYSTORECEIVE);
			setPrice(SendExpress.PRICE);
			setDescription(SendExpress.DESCRIPTION);
			break;
			
		case SendOption.STANDARD:
			setDaysToReceive(SendStandard.DAYSTORECEIVE);
			setPrice(SendStandard.PRICE);
			setDescription(SendStandard.DESCRIPTION);
			break;
			
		}
	}
}

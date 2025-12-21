package es.umh.poo.TiendaVirtual.purchases;

import java.util.ArrayList;

import es.umh.poo.TiendaVirtual.clients.Client;
import es.umh.poo.TiendaVirtual.paymethods.PayMethod;
import es.umh.poo.TiendaVirtual.sendmethods.SendMethod;

/**
 * Clase para las compras realizadas.
 */
public class Purchase {
	
	/* ATRIBUTOS */
	private String purchaseID;
	private PayMethod payMethod;
	private String address;
	private SendMethod sendMethod;
	private double finalCost;
	private Client client;
	
	private ArrayList<ProductRequest> purchaseList;

	/* SETTERS */
	/**
	 * Método set de la lista de compra de productos.
	 * 
	 * @param purchaseListIN Lista de compras de productos.
	 */
	public void setPurchaseList(ArrayList<ProductRequest> purchaseListIN) {
		this.purchaseList = purchaseListIN;
	}

	/**
	 * Método set para el cliente de la compra.
	 * 
	 * @param clientIN Cliente de la compra.
	 */
	public void setClient(Client clientIN) {
		this.client = clientIN;
	}

	/**
	 * Método set del coste final de la compra.
	 * 
	 * @param finalCostIN Coste final de la compra.
	 */
	public void setFinalCost(double finalCostIN) {
		this.finalCost = (Math.round(finalCostIN * 100.00)) / 100.00;
	}

	/**
	 * Método set del método de envío de la compra.
	 * 
	 * @param sendMethodIN Método de envío de la compra.
	 */
	public void setSendMethod(SendMethod sendMethodIN) {
		if(getSendMethod() != null)
			setFinalCost(getFinalCost() - getSendMethod().getPrice());
		setFinalCost(getFinalCost() + sendMethodIN.getPrice()); 
		this.sendMethod = sendMethodIN;
	}

	/**
	 * Método set de la dirección de envío de la compra.
	 * 
	 * @param addressIN Dirección de envío de la compra.
	 */
	public void setAddress(String addressIN) {
		this.address = addressIN;
	}

	/**
	 * Método set de la forma de pago de la compra.
	 * 
	 * @param payMethodIN Forma de pago de la compra.
	 */
	public void setPayMethod(PayMethod payMethodIN) {
		this.payMethod = payMethodIN;
	}

	/**
	 * Método set del ID de la compra.
	 * 
	 * @param purchaseIDIN ID de la compra.
	 */
	public void setPurchaseID(String purchaseIDIN) {
		this.purchaseID = purchaseIDIN;
	}
	
	/* GETTERS */
	/**
	 * Método get de la lista de compra de productos.
	 * 
	 * @return Devuelve la lista de compra.
	 */
	public ArrayList<ProductRequest> getPurchaseList() {
		return purchaseList;
	}

	/**
	 * Método get del cliente de la compra.
	 * 
	 * @return Devuelve el cliente de la compra.
	 */
	public Client getClient() {
		return client;
	}

	/**
	 * Método get del coste final de la compra.
	 * 
	 * @return Devuelve el coste final de la compra.
	 */
	public double getFinalCost() {
		return finalCost;
	}

	/**
	 * Método get del método de envío de la compra.
	 * 
	 * @return Devuelve el método de envío de la compra.
	 */
	public SendMethod getSendMethod() {
		return sendMethod;
	}

	/**
	 * Método get de la dirección de envío de la compra.
	 * 
	 * @return Devuelve la dirección de envío de la compra.
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * Método get de la forma de pago de la compra.
	 * 
	 * @return Devuelve la forma de pago de la compra.
	 */
	public PayMethod getPayMethod() {
		return payMethod;
	}

	/**
	 * Método get del ID de la compra.
	 * 
	 * @return Devuelve el ID de la compra.
	 */
	public String getPurchaseID() {
		return purchaseID;
	}
	
	/* BUILDERS */
	/**
	 * Constructor de la compra.
	 */
	public Purchase(Client clientIN) {
		purchaseList = new ArrayList<ProductRequest>();	
		setClient(clientIN);
	}
	
	/* OTHERS */
	/**
	 * Añade un producto requerido a la lista de productos requeridos (Carrito de compras). Verifica si se encuentra en la lista y si ya se encuentra se pueden añadir cantidades del mismo producto.
	 * 
	 * @param requestIN Producto requerido ingresado,
	 */
	public void addRequest(ProductRequest requestIN) {
		boolean isExisting = false;
		
		for(ProductRequest request : this.getPurchaseList()) { // Producto agregado previamente
			if(requestIN.getProduct().equals(request.getProduct())) {
				request.setAmount(request.getAmount() + requestIN.getAmount());
				isExisting = true;
				setFinalCost(getFinalCost() + requestIN.getPrice());
			}
		}
		if(!isExisting) { // Producto nuevo a agregar
			purchaseList.add(requestIN);
			setFinalCost(getFinalCost() + requestIN.getPrice());
		}
	}
}

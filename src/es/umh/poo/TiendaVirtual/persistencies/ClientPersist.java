package es.umh.poo.TiendaVirtual.persistencies;

/**
 * Clase abstracta para el manejo de persistencias de clientes.
 */
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import es.umh.poo.TiendaVirtual.clients.Client;
import es.umh.poo.TiendaVirtual.clients.OftenClient;
import es.umh.poo.TiendaVirtual.paymethods.*;
import es.umh.poo.TiendaVirtual.products.*;
import es.umh.poo.TiendaVirtual.sendmethods.*;

public abstract class ClientPersist {
	
	/* ATRIBUTOS Y CONSTANTES */
	private static ArrayList<Client> clientList = null;
	
	private static final String CLIENT_PATH = "./src/data/clients.txt";
	
	/* METODOS */
	/**
	 * Persiste una lista de clientes a la lista persistida.
	 * 
	 * @param clientListIN Lista a persistir.
	 */
	public static void persistClientListToList(ArrayList<Client> clientListIN) {
		if(clientList == null) {
			clientList = new ArrayList<Client>();
		}
		for(Client client : clientListIN) {
			clientList.add(client);
		}
		persistToJson();
	}
	
	/**
	 * Persiste un cliente a la lista de clientes persistida.
	 * 
	 * @param client Cliente a persistir.
	 */
	public static void persistClientToList(Client client) {
		if(clientList == null) {
			clientList = new ArrayList<Client>();
		}
		clientList.add(client);
		persistToJson();
	}
	
	/**
	 * Actualiza a los clientes ya persistidos.
	 * 
	 * @param client Cliente a actualizar.
	 */
	public static void updateClient(Client client) {
		for(Client clientIndex : clientList) {
			if(client.getEmail().equals(clientIndex.getEmail())) {
				clientIndex = client;
			}
		}
		persistToJson();
	}
	
	/**
	 * Carga y entrega la lista de clientes.
	 * 
	 * @return Devuelve la lista de clientes.
	 */
	public static ArrayList<Client> loadClientList(){
		if(clientList == null)
			loadFromJson();
		return clientList;
	}
	
	/**
	 * Persiste la lista a un fichero en formato GSON.
	 */
	private static void persistToJson() {
		
		RuntimeTypeAdapterFactory<Client> clientFactory = RuntimeTypeAdapterFactory
			    .of(Client.class, "clientType")
			    .registerSubtype(OftenClient.class, OftenClient.class.getName());
    	
    	RuntimeTypeAdapterFactory<Product> productFactory = RuntimeTypeAdapterFactory
			    .of(Product.class, "productType")
			    .registerSubtype(DiskStuff.class, DiskStuff.class.getName())
			    .registerSubtype(BookStuff.class, BookStuff.class.getName())
			    .registerSubtype(FoodStuff.class, FoodStuff.class.getName());
    	
    	RuntimeTypeAdapterFactory<PayMethod> payMethodFactory = RuntimeTypeAdapterFactory
			    .of(PayMethod.class, "json_type_hint")
			    .registerSubtype(CreditCard.class, CreditCard.class.getName())
			    .registerSubtype(PaypalAccount.class, PaypalAccount.class.getName());
    	
    	RuntimeTypeAdapterFactory<SendMethod> sendMethodFactory = RuntimeTypeAdapterFactory
			    .of(SendMethod.class, "sendMethodType")
			    .registerSubtype(SendExpress.class, SendExpress.class.getName())
			    .registerSubtype(SendStandard.class, SendStandard.class.getName())
			    .registerSubtype(SendTomorrow.class, SendTomorrow.class.getName())
			    .registerSubtype(SendToday.class, SendToday.class.getName());
    	
    	
    	// Creo un objeto Gson
    	Gson gson = new GsonBuilder()
    			.registerTypeAdapterFactory(clientFactory)
    			.registerTypeAdapterFactory(productFactory)
    			.registerTypeAdapterFactory(payMethodFactory)
    			.registerTypeAdapterFactory(sendMethodFactory)
    			.create();
					
		// Serializo la lista de registros
        String registrosSerializados = gson.toJson(clientList);
        
        
        try{
  
        	// Intento abrir el fichero de texto
            FileOutputStream fop;
            File file = new File(CLIENT_PATH);
			fop = new FileOutputStream(file);
            OutputStreamWriter osw = new OutputStreamWriter(fop);
            
            // Escribo la información
            osw.write(registrosSerializados);
            
            // Cierro el fichero de texto
            osw.close();

        }
        // Capturo excepción de archivo no encontrado
        catch(FileNotFoundException e) {
        	System.out.println("Error al recuperar persistencias de clientes: NotFoundPath");
        }
        // Capturo excepción de inputs y outputs
        catch (IOException e){
        	System.out.println("Error al recuperar persistencias de clientes: IOERROR");
        }
        
    }
	
	/**
     * Carga la lista de registros a partir del fichero en formato GSON.
     */
    private static void loadFromJson() {
        String cadena = "";

        try {
        	
        	// Intento abrir el fichero de texto
            FileInputStream fis;
            File file = new File(CLIENT_PATH);
            fis = new FileInputStream(file);
            
            // Si se encontró un fichero en la ruta, copio la información leida en un StrinBuilder (mutable)
            if (fis != null) {
                InputStreamReader isr = new InputStreamReader(fis);
                BufferedReader br = new BufferedReader(isr);
                String linea = "";
                StringBuilder sb = new StringBuilder();
                while ((linea = br.readLine()) != null) {
                    sb.append(linea);
                }
                
                // Cierro el lector
                isr.close();
                
                // Transformp a un String (inmutable)
                cadena = sb.toString();
            }
        }
        // Capturo excepción de archivo no encontrado
        catch(FileNotFoundException e) {
        	System.out.println("Error al recuperar persistencias de clientes: NotFoundPath");
        }
        // Capturo excepción de inputs y outputs
        catch (IOException e){
        	System.out.println("Error al recuperar persistencias de clientes: IOERROR");
        }

        // Si la cadena no está vacía, trataré la información
        if (!cadena.isEmpty()) {
        	
        	RuntimeTypeAdapterFactory<Client> clientFactory = RuntimeTypeAdapterFactory
    			    .of(Client.class, "clientType")
    			    .registerSubtype(OftenClient.class, OftenClient.class.getName());
        	
        	RuntimeTypeAdapterFactory<Product> productFactory = RuntimeTypeAdapterFactory
    			    .of(Product.class, "productType")
    			    .registerSubtype(DiskStuff.class, DiskStuff.class.getName())
    			    .registerSubtype(BookStuff.class, BookStuff.class.getName())
    			    .registerSubtype(FoodStuff.class, FoodStuff.class.getName());
        	
        	RuntimeTypeAdapterFactory<PayMethod> payMethodFactory = RuntimeTypeAdapterFactory
    			    .of(PayMethod.class, "json_type_hint")
    			    .registerSubtype(CreditCard.class, CreditCard.class.getName())
    			    .registerSubtype(PaypalAccount.class, PaypalAccount.class.getName());
        	
        	RuntimeTypeAdapterFactory<SendMethod> sendMethodFactory = RuntimeTypeAdapterFactory
    			    .of(SendMethod.class, "sendMethodType")
    			    .registerSubtype(SendExpress.class, SendExpress.class.getName())
    			    .registerSubtype(SendStandard.class, SendStandard.class.getName())
    			    .registerSubtype(SendTomorrow.class, SendTomorrow.class.getName())
    			    .registerSubtype(SendToday.class, SendToday.class.getName());
        	
        	// Creo un objeto Gson
        	Gson gson = new GsonBuilder()
        			.registerTypeAdapterFactory(clientFactory)
        			.registerTypeAdapterFactory(productFactory)
        			.registerTypeAdapterFactory(payMethodFactory)
        			.registerTypeAdapterFactory(sendMethodFactory)
        			.create();
			
        	// Indico la clase de los objetos involucrados en la lista de tipos
    		Type listType = new TypeToken<ArrayList<Client>>(){}.getType();
    		
    		// Deserializo a mi atributo de clase
    		clientList = gson.fromJson(cadena.split("\\n")[0], listType);        	
        }
    }
}

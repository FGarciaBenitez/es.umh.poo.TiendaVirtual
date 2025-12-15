package es.umh.poo.TiendaVirtual.persistencies;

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

import es.umh.poo.TiendaVirtual.products.Product;

public abstract class ProductPersist {
	
	private static ArrayList<Product> productList = null;
	
	private static final String PRODUCT_PATH = "./src/data/products.txt";
	
	public static void persistProductToList(Product product) {
		productList.add(product);
		persistToJson();
	}
	
	public static ArrayList<Product> loadProductList(){
		if(productList == null)
			loadFromJson();
		return productList;
	}
	
	public static void persistToJson() {
		
    	// Creo un objeto Gson
    	Gson gson = new GsonBuilder().create();
					
		// Serializo la lista de registros
        String registrosSerializados = gson.toJson(productList);
        
        
        try{
  
        	// Intento abrir el fichero de texto
            FileOutputStream fop;
            File file = new File(PRODUCT_PATH);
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
     * Carga la lista de registros a partir del fichero en formato JSON.
     */
    public static void loadFromJson() {
        String cadena = "";

        try {
        	
        	// Intento abrir el fichero de texto
            FileInputStream fis;
            File file = new File(PRODUCT_PATH);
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
        	
        	// Creo un objeto Gson
        	Gson gson = new GsonBuilder().create();
			
        	// Indico la clase de los objetos involucrados en la lista de tipos
    		Type listType = new TypeToken<ArrayList<Product>>(){}.getType();
    		
    		// Deserializo a mi atributo de clase
    		productList = gson.fromJson(cadena.split("\\n")[0], listType);        	
        }
    }
}
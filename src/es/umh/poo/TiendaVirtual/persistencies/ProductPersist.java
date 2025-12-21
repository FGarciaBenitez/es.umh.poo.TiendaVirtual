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

import es.umh.poo.TiendaVirtual.products.*;

/**
 * Clase abstracta para el manejo de persistencias de productos.
 */
public abstract class ProductPersist {
	
	/* ATRIBUTOS Y CONSTANTES */
	private static ArrayList<Product> productList = null;
	
	private static final String PRODUCT_PATH = "./src/data/products.txt";
	
	/* METODOS */
	/**
	 * Persiste una lista de productos a la lista persistida.
	 * 
	 * @param productListIN Lista a persistir.
	 */
	public static void persistProductListToList(ArrayList<Product> productListIN) {
		if(productList == null) {
			productList = new ArrayList<Product>();
		}
		for(Product product : productListIN) {
			productList.add(product);
		}
		persistToJson();
	}
	
	/**
	 * Persiste un producto a la lista de productos persistida.
	 * 
	 * @param product Producto a persistir.
	 */
	public static void persistProductToList(Product product) {
		if(productList == null) {
			productList = new ArrayList<Product>();
		}
		productList.add(product);
		persistToJson();
	}
	
	/**
	 * Carga y entrega la lista de productos persistida.
	 * 
	 * @return Devuelve la lista de productos.
	 */
	public static ArrayList<Product> loadProductList(){
		if(productList == null) {
			productList = new ArrayList<Product>();
			loadFromJson();
		}	
		return productList;
	}
	
	/**
	 * Persiste la lista a un fichero en formato GSON.
	 */
	private static void persistToJson() {
		
		RuntimeTypeAdapterFactory<Product> runtimeTypeAdapterFactory = RuntimeTypeAdapterFactory
			    .of(Product.class, "productType")
			    .registerSubtype(DiskStuff.class, DiskStuff.class.getName())
			    .registerSubtype(BookStuff.class, BookStuff.class.getName())
			    .registerSubtype(FoodStuff.class, FoodStuff.class.getName());
    	
		Gson gson = new GsonBuilder().registerTypeAdapterFactory(runtimeTypeAdapterFactory).create();
			
					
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
     * Carga la lista de registros a partir del fichero en formato GSON.
     */
    private static void loadFromJson() {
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
        	
        	RuntimeTypeAdapterFactory<Product> runtimeTypeAdapterFactory = RuntimeTypeAdapterFactory
    			    .of(Product.class, "productType")
    			    .registerSubtype(DiskStuff.class, DiskStuff.class.getName())
    			    .registerSubtype(BookStuff.class, BookStuff.class.getName())
    			    .registerSubtype(FoodStuff.class, FoodStuff.class.getName());
        	
    		Gson gson = new GsonBuilder().registerTypeAdapterFactory(runtimeTypeAdapterFactory).create();
    			
    			
        	Type listType = new TypeToken<ArrayList<Product>>(){}.getType();
        		
        	productList = gson.fromJson(cadena.split("\\n")[0], listType);        	
        }
    }
}
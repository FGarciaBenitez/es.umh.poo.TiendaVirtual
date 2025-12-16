package es.umh.poo.TiendaVirtual;

import es.umh.poo.TiendaVirtual.persistencies.ProductPersist;

import es.umh.poo.TiendaVirtual.products.*;

public class Main {

	public static void main(String[] args) {
		
		/*
		FoodStuff hamburguesa = FoodStuff.instanceProduct("Hamburguesa muy rica", 2, 10.99, "02/10/2027");
		DiskStuff yesterday = DiskStuff.instanceProduct("Disco de los Beatles", 1, 50.35, "The Beatles", MusicCategory.ROCK);
		
		ProductPersist.persistProductToList(hamburguesa);
		ProductPersist.persistProductToList(yesterday);
		 * */
		
		ProductPersist.loadProductList();
		FoodStuff milanesa = FoodStuff.instanceProduct("Milanesa muy rica", 2, 10.99, "02/10/2027");
		ProductPersist.persistProductToList(milanesa);
	}

}

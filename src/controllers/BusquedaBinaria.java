package controllers;
import models.Product;

public class BusquedaBinaria {

    public Product findProductByStock(Product [] products, int clave){
        int index = findProductIndexByStock(products, clave);
        return index >= 0 ? products[index] : null;
    }

    public int findProductIndexByStock(Product [] products, int clave){
        sortProductsByStock(products);


        int bajo = 0;
        int alto = products.length - 1;
        while (bajo<= alto){ // return para todo el metodo, y el break para el bucle
            int centro = (bajo + alto) / 2;
            if(products [centro].getStock() == clave){
                return centro;
            }
            if (products [centro].getStock() < clave){
                bajo = centro + 1;
            } else {
                alto = centro - 1;
            }
           
        }
        return -1; // en caso de posicion no encontrada

    }
    private void sortProductsByStock(Product [] products){
        for ( int i = 0; i < products.length - 1; i++){
            for (int j = 0; j < products.length - i - 1; j++){
                if (products[j].getStock() > products [j+1].getStock()){
                    // Intercambiar productos[j] y productos[j+1]
                    Product temp = products[j];
                    products[j] = products[j + 1];
                    products[j + 1] = temp;
                }
            }
        }      
    }
}

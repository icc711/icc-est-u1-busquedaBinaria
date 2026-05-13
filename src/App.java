import controllers.BusquedaBinaria;
import models.Product;

public class App {
    public static void main(String[] args) throws Exception {
        Product []products = new Product[6];
        products[0] = new Product("Laptop", 10);
        products[1] = new Product("SmartPhone", 20);
        products[2] = new Product("HeadPhones", 2);
        products[3] = new Product("Tablet", 5);
        products[4] = new Product("Monitor", 15);
        products[5] = new Product("Keyboard", 12);

        BusquedaBinaria binaria = new BusquedaBinaria();
        int stockToFind = 2;
        int indexResult = binaria.findProductIndexByStock(products, stockToFind);

        if (indexResult >= 0) {
            System.out.println("Producto encontrado. La posicion es: " + indexResult);
        } else {
            System.out.println("No hay producto con ese stock: " + stockToFind);
        }
        Product result = binaria.findProductByStock(products, stockToFind);
        if (result != null) {
            System.out.println("Se encontro !" );
            System.out.println("Producto encontrado: " + result);
        } else {
            System.out.println("Producto encontrado: " + stockToFind);
        } 
    }
}

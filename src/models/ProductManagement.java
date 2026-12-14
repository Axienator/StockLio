package models;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductManagement {

    public Scanner sc = new Scanner(System.in);

    public void add_product() {
        ArrayList<Object> products = new ArrayList<>();
        ArrayList<String> name = new ArrayList<>();
        ArrayList<Integer> quantity = new ArrayList<>();
        ArrayList<Double> price = new ArrayList<>();

        System.out.println("Name of the Product: ");
        String product_name = sc.nextLine();
        
        System.out.println("Quantity: ");
        int product_quantity = sc.nextInt();
        sc.nextLine();

        System.out.println("Price: ");
        double product_price = sc.nextDouble();
        sc.nextLine();

        name.add(product_name);
        quantity.add(product_quantity);
        price.add(product_price);

        products.add(product_name);
        products.add(product_quantity);
        products.add(product_price);

        System.out.println(products);
    }
}

//Add products
//View all products
//Search product
//Delete product 

package models;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductManagement {

    public Scanner sc = new Scanner(System.in);

    public ArrayList<String> name = new ArrayList<>();
    public ArrayList<Integer> quantity = new ArrayList<>();
    public ArrayList<Double> price = new ArrayList<>();

    public void add_product() {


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

        System.out.println("Product Added!");
    }

    public void view_product() {
        System.out.println(name);
        System.out.println(quantity);
        System.out.println(price + "\n");
    }
}

//Add products
//View all products
//Search product
//Delete product 

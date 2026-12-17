package models;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductManagement {

    public static Scanner sc = new Scanner(System.in);

    public static ArrayList<String> name = new ArrayList<>();
    public static ArrayList<Integer> quantity = new ArrayList<>();
    public static ArrayList<Double> price = new ArrayList<>();

    public static void add_product() {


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

    public static void view_product() {
        System.out.println(name);
        System.out.println(quantity);
        System.out.println(price + "\n");
    }
}

//Add products
//View all products
//Search product
//Delete product 

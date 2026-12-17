
package models;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductManagement {
    private int product_id;
    private String product_name;
    private int product_quantity;
    private double product_price;

    public ProductManagement(int product_id, String product_name, int product_quantity, double product_price){
        this.product_id = product_id;
        this.product_name = product_name;
        this.product_quantity = product_quantity;
        this.product_price = product_price;
    }

    public static Scanner sc = new Scanner(System.in);

    public static ArrayList<ProductManagement> inventory = new ArrayList<>();

    public static void add_product() {
        int product_id = 0;
        String product_name;
        int product_quantity;
        double product_price;
        
        System.out.println("Name of the Product: ");
        product_name = sc.nextLine();

        System.out.println("Quantity: ");
        product_quantity = sc.nextInt();
        sc.nextLine();

        System.out.println("Price: ");
        product_price = sc.nextDouble();
        sc.nextLine();

        product_id++;
        System.out.println("Product Added Successfully!");
        System.out.println("Product ID: " + product_id);

        inventory.add(new ProductManagement(
            product_id,
            product_name,
            product_quantity,
            product_price
        ));
    }

    public static void view_product() {
        inventory.get(0);
    }

}

//Add products
//View all products
//Search product
//Delete product 

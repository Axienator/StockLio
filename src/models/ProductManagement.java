package models;

import java.util.ArrayList;
import java.util.Scanner;

public class ProductManagement {

    private String product_name;
    private int product_quantity;
    private double product_price;

    public ProductManagement(String product_name, int product_quantity, double product_price) {
        this.product_name = product_name;
        this.product_quantity = product_quantity;
        this.product_price = product_price;
    }

    public String get_productname() {
        return product_name;
    }

    public int get_productquantity() {
        return product_quantity;
    }

    public double get_productprice() {
        return product_price;
    }

    public static ArrayList<ProductManagement> inventory = new ArrayList<>();

    public static void add_product(Scanner sc) {
        boolean isRunning = true;
        while (isRunning) {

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

            System.out.println("Product Added Successfully!\n");

            inventory.add(new ProductManagement(
                    product_name,
                    product_quantity,
                    product_price
            ));

            System.out.println("Press 1 to Add Product\n");
            System.out.println("Press 0 to Exit\n");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 ->
                    isRunning = true;
                case 0 ->
                    isRunning = false;
                default ->
                    System.out.println("Invalid Number");
            }
        }
    }

    public static void view_product() {
        System.out.println("Inventory Size: " + inventory.size());
        for (ProductManagement product : inventory) {
            System.out.println("Name: " + product.get_productname());
        }
    }

    public static void search_product() {

    }

}

//Add products
//View all products
//Search product
//Delete product 

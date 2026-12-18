
import java.util.Scanner;

import options.ProductOptions;

public class App {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean isRunning = true;

        while (isRunning) {

            System.out.println("""
                \nDashboard\n
                1. Product Management
                2. Stock Management
                3. Purchase Orders
                0. Exit
            """);

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 ->
                    ProductOptions.product_options(sc);
                case 2 -> {
                    System.out.println("Stock Management");

                }
                case 3 -> {

                }
                case 0 -> {
                    System.out.println("Thank you for using the System!");
                }
            }
        }
    }
}

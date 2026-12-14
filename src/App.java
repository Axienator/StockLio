import java.util.Scanner;
import models.*;

public class App {

   public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            boolean isRunning = true;

            while(isRunning) {

                System.out.println("""
                    \nDashboard\n
                    1. Product Management
                    2. Stock Management
                    3. Purchase Orders
                    0. Exit
                """);
                
                int choice = sc.nextInt();
                sc.nextLine();

                switch(choice) {
                    case 1 -> {
                        
                    }
                    case 2 -> {
                        System.out.println("Stock Management");
                        
                    }
                    case 3 -> {
                        Orders.main(args);
                    }
                    case 0 -> {
                        System.out.println("Thank you for using the System!");
                    }
                }
            }
            sc.close();
        }
    }
}

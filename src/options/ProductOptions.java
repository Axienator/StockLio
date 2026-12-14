package options;
import models.ProductManagement;

import java.util.Scanner;

public class ProductOptions {
    public void options() {
        Scanner sc = new Scanner(System.in);

        int options = sc.nextInt();
        sc.nextLine();

        switch(options) {
            case 1 -> {
                ProductManagement.add_product();
            }
        }
    }    
}

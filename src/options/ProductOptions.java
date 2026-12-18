package options;

import java.util.Scanner;

import models.ProductManagement;

public class ProductOptions {

    public static void product_options(Scanner sc) {
        System.out.println("""
            1. Add Product
            2. View Product
            3. Search Product
            4. Update Product
            5. Delete Product
        """);

        int options = sc.nextInt();
        sc.nextLine();

        switch (options) {
            case 1 ->
                ProductManagement.add_product(sc);
            case 2 ->
                ProductManagement.view_product();
            case 3 ->
                ProductManagement.search_product();
        }
    }
}

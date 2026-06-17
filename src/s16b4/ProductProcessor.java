/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package s16b4;

/**
 *
 * @author ADMIN
 */
import java.util.List;

public interface ProductProcessor {

    // Abstract method
    double calculateTotalValue(List<Product> products);

    // Static method
    static void printProductList(List<Product> products) {

        System.out.println("\n=== DANH SACH SAN PHAM ===");

        for (Product p : products) {
            System.out.println(p);
        }
    }

    // Default method
    default boolean hasExpensiveProduct(List<Product> products) {

        for (Product p : products) {
            if (p.getPrice() > 100) {
                return true;
            }
        }

        return false;
    }
}
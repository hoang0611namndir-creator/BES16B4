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

public class ProductProcessorImpl implements ProductProcessor {

    @Override
    public double calculateTotalValue(List<Product> products) {

        double total = 0;

        for (Product p : products) {
            total += p.getPrice();
        }

        return total;
    }
}
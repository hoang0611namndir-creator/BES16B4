/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package s16b4;

/**
 *
 * @author ADMIN
 */
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 1200));
        products.add(new Product("Mouse", 50));
        products.add(new Product("Keyboard", 80));

        ProductProcessor processor = new ProductProcessorImpl();

        // Kiểm tra sản phẩm đắt tiền
        if (processor.hasExpensiveProduct(products)) {
            System.out.println("Co san pham gia lon hon 100");
        } else {
            System.out.println("Khong co san pham dat tien");
        }

        // Tính tổng giá trị
        double total = processor.calculateTotalValue(products);

        System.out.println("Tong gia tri san pham: " + total);

        // In danh sách
        ProductProcessor.printProductList(products);
    }
}
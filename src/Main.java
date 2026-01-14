import warehouse.model.Unit;
import warehouse.utils.CategoryValidator;
import warehouse.utils.PriceFormatter;
import warehouse.utils.ProductValidator;
import warehouse.utils.QuantityFormatter;
import warehouse.utils.StringNormalizer;

public class Main {
    public static void main(String[] args) {
        
        //Category category1 = new Category(1, "Electronics", "Electronic devices and accessories");
        //Category category2 = new Category(2, "Clothing", "Apparel and footwear");
        //Category category3 = new Category(3, "Food", "Food and beverages");

        

        //System.out.println("Categories: ");
        //System.out.println(category1);
        //System.out.println(category2);
        //System.out.println(category3);
        

        
        //Product product1 = new Product(1, "Laptop", 1, Unit.PIECE, 15, 3, 45000.0, "2025-01-10 08:00");
        //Product product2 = new Product(2, "T-Shirt", 2, Unit.PIECE, 200, 20, 1200.0, "2025-01-12 10:30");
        //Product product3 = new Product(3, "Coffee", 3, Unit.KILOGRAM, 500, 50, 500.0, "2025-01-14 09:15");
        

        //System.out.println("Products: ");
        //System.out.println(product1);
        //System.out.println(product2);
        //System.out.println(product3);
        

        //System.out.println("Available Units");
        //for (Unit unit : Unit.values()) {
        //    System.out.println(unit);
        //}

        //Product product = product1; // первый продукт

        //System.out.println("\nStock Level Demo:");
        //System.out.println("Original quantity: " + product.getQuantity());

        //product.setQuantity(product.getQuantity() + 10); // добавляем 10
        //System.out.println("After adding 10 units: " + product.getQuantity());

        //product.setQuantity(product.getQuantity() - 5); // убираем 5
        //if (product.getQuantity() < 0) {
        //    product.setQuantity(0); // чтобы не было отрицательного
        //}
        //System.out.println("After removing 5 units: " + product.getQuantity());

        System.out.println("Product Name Validation:");
        System.out.println("\"Laptop Pro 15\" is valid: " + ProductValidator.isValidProductName("Laptop Pro 15"));
        System.out.println("\"L\" is valid: " + ProductValidator.isValidProductName("L"));
        System.out.println("\"Product@123\" is valid: " + ProductValidator.isValidProductName("Product@123"));

        System.out.println("Price Formatting:");
        System.out.println("45000.0 → " + PriceFormatter.formatPrice(45000.0));

        System.out.println("Quantity Formatting:");
        System.out.println("(100, PIECE) → " + QuantityFormatter.formatQuantity(100, Unit.PIECE));

        System.out.println("Stock Status Check:");
        System.out.println("Quantity: 15, Min: 3 → " + QuantityFormatter.getStockStatus(15, 3));

        System.out.println("Total Price Calculation:");
        System.out.println("10 units × 500.00 = " + PriceFormatter.calculateTotal(10, 500.00));

        System.out.println("Category Name Validation:");
        System.out.println("\"Electronics\" is valid:" + CategoryValidator.isValidCategoryName("Electronics"));

        System.out.println("Text Normalization: ");
        String raw = " hello world ";
        System.out.println("Raw: " + raw);
        String norm = StringNormalizer.normalize(raw);
        System.out.println("Normalized: " + norm);

    }

    
}
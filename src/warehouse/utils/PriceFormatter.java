package warehouse.utils;

public class PriceFormatter {
    
    public static String formatPrice(double price) {

        return String.format("%,.2f ₽", price);
    }

    public static String formatPriceSimple(double price) {

        return String.format("%,.2f", price);
    }

    public static double calculateTotal(int quantity, double pricePerUnit) {

        return quantity * pricePerUnit;
    }

}

package warehouse.utils;
import warehouse.model.Unit;

public class QuantityFormatter {
    
    public static String formatQuantity(int quantity, Unit unit) {

        if (unit == Unit.PIECE) {

            return quantity + "шт";
        }

        if (unit == Unit.BOX) {

            return quantity + "шт";
        }

        if (unit == Unit.KILOGRAM) {

            return quantity + "кг";
        }

        if (unit == Unit.LITER) {

            return quantity + "л";
        }

        if (unit == Unit.METER) {

            return quantity + "м";
        }

        return quantity + " " + unit.name();
    }

    public static boolean isLowStock(int quantity, int minQuantity) {

        return quantity <= minQuantity;
    }

    public static String getStockStatus(int quantity, int minQuantity) {

        if (quantity >= minQuantity) {
            
            return "OK";
        }

        else {
            
            return "LOW STOCK";
        }
    }
}

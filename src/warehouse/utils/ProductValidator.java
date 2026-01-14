package warehouse.utils;

import warehouse.model.Unit;

public class ProductValidator {
    
    public static boolean isValidProductName(String name) {

        if (name == null) {
            
            return false;
        }

        if (name.length() < 2 || name.length() > 100) {

            return false;
        }

        for (int i = 0; i < name.length(); i++){
            char c = name.charAt(i);
            if (! (c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c >= '0' && c <= '9' || c == '-' || c == ' ')) {

                return false;
            }
        }

        return true;
    }

    public static boolean isValidQuantity(int quantity) {

        if (quantity < 0) {

            return false;
        }

        return quantity <= 1000000;
    }

    public static boolean isValidPrice(double price) {

        if (price <= 0.0) {

            return false;
        }

        return price <= 10000000.0;
    }

    public static boolean isValidMinQuantity(int minQuantity) {

        return minQuantity >= 0;
    }

    public static void validate(int id, String name, int categoryId, Unit unit, int quantity, int minQuantity, double price, String addedAt) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID должен быть положительным числом");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (categoryId <= 0) {
            throw new IllegalArgumentException("ID категории должен быть положительным числом");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Unit не может быть null");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Количество не может быть отрицательным");
        }
        if (minQuantity < 0) {
            throw new IllegalArgumentException("Минимальное количество не может быть отрицательным");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }
        if (addedAt == null || addedAt.trim().isEmpty()) {
            throw new IllegalArgumentException("Дата добавления не может быть пустой");
        }
    }
}

package warehouse.utils;

public class CategoryValidator {
    
    public static boolean isValidCategoryName(String name) {

        if (name.length() < 2 || name.length() > 50) {

            return false;
        }

        for (int i = 0; i < name.length(); i++){
            char c = name.charAt(i);
            if (! (c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c == '-' || c == ' ')) {

                return false;
            }
        }

        return true;
    }

    public static void validate(int id, String name, String description) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID должен быть положительным числом");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название категории не может быть пустым");
        }
        if (description == null) {
            throw new IllegalArgumentException("Описание не может быть null");
        }

    }
    
}

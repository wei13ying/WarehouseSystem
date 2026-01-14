package warehouse.utils;

public class StringNormalizer {
    
    public static String normalize(String text) {

        text = text.trim();
        while (text.contains("  ")) {
            text = text.replace("  ", " ");
        }

        return text;
    }
}

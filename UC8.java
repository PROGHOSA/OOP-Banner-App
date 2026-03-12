import java.util.HashMap;
import java.util.Map;

public class UC8 {
    public static Map<Character, String[]> buildCharacterMap() {

        Map<Character, String[]> map = new HashMap<>();

        String[] O = {
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        };

        String[] P = {
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        };

        String[] S = {
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        };

        map.put('O', O);
        map.put('P', P);
        map.put('S', S);

        return map;
    }
    public static void renderBanner(String word, Map<Character, String[]> map) {

        int rows = 5;

        for (int i = 0; i < rows; i++) {

            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {
                String[] pattern = map.get(ch);
                line.append(pattern[i]).append("  ");
            }

            System.out.println(line);
        }
    }
    public static void main(String[] args) {

        Map<Character, String[]> charMap = buildCharacterMap();

        String message = "OOPS";

        renderBanner(message, charMap);
    }
}
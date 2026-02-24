/**
 * OOPSBannerAppUC8 - Use Map for Character Patterns
 *
 * This use case extends UC7 by utilizing Java Collections Framework
 * (HashMap) to manage character patterns dynamically.
 *
 * @author Bedabrata Bhattacharjee
 * @version 8.0
 */

import java.util.HashMap;
import java.util.Map;

public class oops_banner_app_uc8 {

    public static Map<Character, String[]> createCharacterMap() {

        Map<Character, String[]> charMap = new HashMap<>();

        charMap.put('O', new String[]{
                "  ***   ",
                " *   *  ",
                "*     * ",
                "*     * ",
                "*     * ",
                " *   *  ",
                "  ***   "
        });

        charMap.put('P', new String[]{
                " *****  ",
                " *    * ",
                " *    * ",
                " *****  ",
                " *      ",
                " *      ",
                " *      "
        });

        charMap.put('S', new String[]{
                "  ***** ",
                " *      ",
                " *      ",
                "  ***** ",
                "      * ",
                "      * ",
                " *****  "
        });

        return charMap;
    }

    public static void displayBanner(String message, Map<Character, String[]> charMap) {

        int patternHeight = 7;

        for (int line = 0; line < patternHeight; line++) {

            StringBuilder bannerLine = new StringBuilder();

            for (char ch : message.toUpperCase().toCharArray()) {

                if (charMap.containsKey(ch)) {
                    bannerLine.append(charMap.get(ch)[line]).append("  ");
                } else {
                    bannerLine.append("        ");
                }
            }

            System.out.println(bannerLine);
        }
    }

    public static void main(String[] args) {

        Map<Character, String[]> charMap = createCharacterMap();

        String message = "OOPS";
        displayBanner(message, charMap);
    }
}
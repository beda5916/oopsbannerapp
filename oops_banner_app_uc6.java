/**
 * OOPSBannerApp UC6 - OOPS Banner Application (Use Case 6)
 * Modular approach using separate methods for each letter pattern.
 * 
 * @author BEDABRATA BHATTACHARJEE
 * @version 6.0
 */

public class oops_banner_app_uc6 {

    public static String[] getOPattern() {
        return new String[]{
            "   ***   ",
            "  *   *  ",
            " *     * ",
            " *     * ",
            " *     * ",
            "  *   *  ",
            "   ***   "
        };
    }

    public static String[] getPPattern() {
        return new String[]{
            " *****   ",
            " *    *  ",
            " *    *  ",
            " *****   ",
            " *       ",
            " *       ",
            " *       "
        };
    }

    public static String[] getSPattern() {
        return new String[]{
            "  *****  ",
            " *       ",
            " *       ",
            "  *****  ",
            "       * ",
            "       * ",
            " *****   "
        };
    }

    public static void main(String[] args) {

        String[] oPattern = getOPattern();
        String[] pPattern = getPPattern();
        String[] sPattern = getSPattern();

        for (int i = 0; i < oPattern.length; i++) {
            System.out.println(
                oPattern[i] + "   " +
                oPattern[i] + "   " +
                pPattern[i] + "   " +
                sPattern[i]
            );
        }
    }
}
/**
 * OOPSBannerApp UC4 - OOPS Banner using Array and Loop
 *
 * This class stores the OOPS banner lines in a String array
 * and prints them using a for-each loop.
 *
 * @author Bedabrata Bhattacharjee
 * @version 4.0
 */


public class oops_banner_app_uc4 {

    public static void main(String[] args) {

        // Define array with 7 lines
        String[] lines = new String[7];

        // Populate array using String.join()
        lines[0] = String.join("  ", " *** ", " *** ", " *** ", " *** ");
        lines[1] = String.join("  ", "*   *", "*   *", "*   *", "*    ");
        lines[2] = String.join("  ", "*   *", "*   *", "*   *", "*    ");
        lines[3] = String.join("  ", "*   *", "*   *", " *** ", " *** ");
        lines[4] = String.join("  ", "*   *", "*   *", "*    ", "    *");
        lines[5] = String.join("  ", "*   *", "*   *", "*    ", "*   *");
        lines[6] = String.join("  ", " *** ", " *** ", "*    ", " *** ");

        // Print using for-each loop
        for (String line : lines) {
            System.out.println(line);
        }
    }
}


/**
 * OOPSBannerApp UC3 - OOPS Banner Application (Use Case 3)
 *
 * This class extends the functionality of Use Case 2 by improving the way the "OOPS" banner
 * is constructed and displayed. It focuses on enhancing code readability and efficiency
 * by utilizing the String.join() method to create each line of the banner. This approach
 * overcomes the drawbacks of using the + operator for string concatenation, which can lead
 * to code inefficiency due to the creation of multiple intermediate String objects in memory.
 * The banner is constructed by joining predefined string patterns for each line, which represent
 * the letters O, O, P, and S in a stylized format. This implementation not only simplifies the code but also improves performance by reducing the number of String objects created during concatenation.
 * @author Bedabrata Bhattacharjee
 * @version 3.0
 */
// Extend use case UC2 to use String.join() method to create each line of the "OOPS" banner
// instead of concatenating strings with the + operator. This is essentially to overcome the
// drawbacks of using the + operator for string concatenation which essentially creates
// multiple intermediate String objects in memory leading to inefficiency.

// Hint: Use String.join(" ", ...) to join the parts of each line with spaces.
public class oops_banner_app_uc3 {

    public static void main(String[] args) {

        System.out.println(String.join("  ", " *** ", " *** ", " *** ", " *** "));
        System.out.println(String.join("  ", "*   *", "*   *", "*   *", "*    "));
        System.out.println(String.join("  ", "*   *", "*   *", "*   *", "*    "));
        System.out.println(String.join("  ", "*   *", "*   *", " *** ", " *** "));
        System.out.println(String.join("  ", "*   *", "*   *", "*    ", "    *"));
        System.out.println(String.join("  ", "*   *", "*   *", "*    ", "*   *"));
        System.out.println(String.join("  ", " *** ", " *** ", "*    ", " *** "));
    }
}

/**
 * OOPS Banner Application.
 * This version implements UC5: Combining array declaration and initialization.
 *
 * @author Hiten Raj
 * @version 5.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {
        // UC5: Single-statement array declaration and initialization
        // Using String.join() calls directly within the array setup
        String[] bannerLines = {
            String.join("", "  *** ", " *** ", " **** ", " **** "),
            String.join("", " * *", " * *", " * *", " * "),
            String.join("", " * *", " * *", " * *", " * "),
            String.join("", " * *", " * *", " **** ", " **** "),
            String.join("", " * *", " * *", " * ", "    * "),
            String.join("", " * *", " * *", " * ", "    * "),
            String.join("", "  *** ", " *** ", " * ", " **** ")
        };

        // Enhanced for loop to iterate and display the patterns efficiently
        for (String line : bannerLines) {
            System.out.println(line);
        }
    }
}
/**
 * OOPS Banner Application.
 * This version implements UC4: Using String arrays and loops for modularity.
 *
 * @author Hiten Raj
 * @version 4.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {
        // UC4: Storing banner lines in a centralized String array
        String[] bannerLines = {
            String.join("", "  *** ", " *** ", " **** ", " **** "),
            String.join("", " * *", " * *", " * *", " * "),
            String.join("", " * *", " * *", " * *", " * "),
            String.join("", " * *", " * *", " **** ", " **** "),
            String.join("", " * *", " * *", " * ", "    * "),
            String.join("", " * *", " * *", " * ", "    * "),
            String.join("", "  *** ", " *** ", " * ", " **** ")
        };

        // Using an enhanced for-loop to traverse and print the array
        for (String line : bannerLines) {
            System.out.println(line);
        }
    }
}
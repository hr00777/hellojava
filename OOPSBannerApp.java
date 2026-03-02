/**
 * OOPS Banner Application.
 * This version implements UC3: Refactoring to use String.join() for memory efficiency.
 *
 * @author Hiten Raj
 * @version 3.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {
        // UC3: Using String.join to build each line of the 7-line grid
        // This avoids the overhead of the '+' operator and intermediate objects.
        System.out.println(String.join("", "  *** ", " *** ", " **** ", " **** "));
        System.out.println(String.join("", " * *", " * *", " * *", " * "));
        System.out.println(String.join("", " * *", " * *", " * *", " * "));
        System.out.println(String.join("", " * *", " * *", " **** ", " **** "));
        System.out.println(String.join("", " * *", " * *", " * ", "    * "));
        System.out.println(String.join("", " * *", " * *", " * ", "    * "));
        System.out.println(String.join("", "  *** ", " *** ", " * ", " **** "));
    }
}
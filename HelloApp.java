/**
 * HelloApp.java - A simple Java application that displays "Hello, World!"
 * to the console.
 *
 * @author Nallana Sai Suraj
 * @version 1.0
 */

public class HelloApp {

    public static void main(String[] args) {

        String names;

        if (args.length == 0) {
            names = "World";
        } else {
            StringBuilder sb = new StringBuilder();

            for (String name : args) {
                sb.append(name).append(", ");
            }

            // Remove last ", "
            sb.setLength(sb.length() - 2);

            names = sb.toString();
        }

        System.out.println("Hello, " + names + "!");
    }
}
/**
 * HelloApp.java - A simple Java application that displays "Hello, World!"
 * to the console.
 *
 * @author Nallana Sai Suraj
 * @version 2.0
 */

public class HelloApp {

    public static void main(String[] args) {

        if (args.length > 0) {
            System.out.println("Hello, " + args[0] + "!");
        } else {
            System.out.println("Hello, World!");
        }
    }
}
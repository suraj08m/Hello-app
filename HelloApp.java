/**
 * HelloApp.java - A simple Java application that displays "Hello, World!"
 * to the console.
 *
 * @author Nallana Sai Suraj
 * @version 3.0
 */

public class HelloApp {

    public static void main(String[] args) {

        String name = (args.length > 0) ? args[0] : "World";
        System.out.println("Hello, " + name + "!");
    }
}
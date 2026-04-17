/**
 * HelloApp.java - A simple Java application that displays "Hello, World!"
 * to the console.
 *
 * @author Nallana Sai Suraj
 * @version 7.0
 */

public class HelloApp {

    public static void main(String[] args) {

        String names = (args.length == 0) 
                ? "World" 
                : String.join(", ", args);

        System.out.println("Hello, " + names + "!");
    }
}
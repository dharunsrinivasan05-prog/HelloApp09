public class HelloApp {
    public static void main(String[] args) {

        // If no arguments, print default message
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Join arguments with comma and space
            String result = String.join(", ", args);
            System.out.println("Hello, " + result + "!");
        }
    }
}
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        String name = "Lakshmi";
        int age = 25;

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);

        int a = 10;
        int b = 20;
        int sum = a + b;

        System.out.println("Performing addition operation...");

        System.out.println("Adding " + a + " and " + b + "...");

        System.out.println("Sum of " + a + " and " + b + " is: " + sum);

        System.out.println("Performing subtraction operation...");
        int difference = b - a;
        System.out.println("Difference of " + b + " and " + a + " is: " + difference);


        System.out.println("Performing multiplication operation...");
        int product = a * b;
        System.out.println("Product of " + a + " and " + b + " is: " + product);


        System.out.println("Performing division operation...");
        int quotient = b / a;
        System.out.println("Quotient of " + b + " and " + a + " is: " + quotient);
    }
}
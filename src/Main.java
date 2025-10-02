import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("What is your age?");
        System.out.println("Enter your age: ");

        int age = scanner.nextInt();

        if (age >= 21) {
            System.out.println("You get a wristband, have fun.");
        }

        scanner.close();
    }
}

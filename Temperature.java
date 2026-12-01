import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        double temp;

        switch (choice) {
            case 1:
                System.out.print("Enter Celsius: ");
                temp = sc.nextDouble();
                System.out.println("Fahrenheit: " +
                        ((temp * 9 / 5) + 32));
                break;

            case 2:
                System.out.print("Enter Fahrenheit: ");
                temp = sc.nextDouble();
                System.out.println("Celsius: " +
                        ((temp - 32) * 5 / 9));
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}
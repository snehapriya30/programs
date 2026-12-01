import java.util.Scanner;

public class RestaurantBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Pizza - Rs.200");
        System.out.println("2. Burger - Rs.100");
        System.out.println("3. Biryani - Rs.250");
        System.out.println("4. Dosa - Rs.50");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        int price = 0;

        switch (choice) {
            case 1:
                price = 200;
                break;
            case 2:
                price = 100;
                break;
            case 3:
                price = 250;
                break;
            case 4:
                price = 50;
                break;
            default:
                System.out.println("Invalid choice");
        }

        if (price > 0) {
            System.out.println("Restaurant Bill: Rs." + price);
        }
    }
}
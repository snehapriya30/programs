import java.util.Scanner;

public class PositiveAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int sum = 0, count = 0;

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] > 0) {
                sum = sum + arr[i];
                count++;
            }
        }

        if (count > 0) {
            System.out.println("Average: " + (double) sum / count);
        } else {
            System.out.println("No positive numbers");
        }
    }
}
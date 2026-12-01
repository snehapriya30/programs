import java.util.Scanner;

public class CommonElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter first array:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter second array size: ");
        int m = sc.nextInt();

        int[] b = new int[m];

        System.out.println("Enter second array:");

        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        System.out.println("Common elements:");

        for (int i = 0; i < n; i++) {
            boolean found = false;

            for (int j = 0; j < m; j++) {
                if (a[i] == b[j]) {
                    found = true;
                    break;
                }
            }

            boolean printed = false;

            for (int k = 0; k < i; k++) {
                if (a[i] == a[k]) {
                    printed = true;
                    break;
                }
            }

            if (found && !printed) {
                System.out.println(a[i]);
            }
        }
    }
}
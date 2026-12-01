import java.util.Scanner;
class C5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();

        if (a <= 0 || b <= 0 || c <= 0 ||
            a + b <= c || b + c <= a || c + a <= b)
            System.out.println("Invalid Triangle");
        else if (a == b && b == c)
            System.out.println("Equilateral");
        else if (a == b || b == c || c == a)
            System.out.println("Isosceles");
        else
            System.out.println("Scalene");
    }
}
import java.util.Scanner;
public class Price {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter Quantity:");
        double q=sc.nextDouble();
        System.out.println("enter Unit price:");
        double u=sc.nextDouble();
        double totalPrice=q*u;
        System.out.println("total price:"+totalPrice);
    }
}

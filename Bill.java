import java.util.Scanner;
public class Bill{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter bill amount:");
        double bill=sc.nextDouble();
        System.out.println("enter discount amount:");
        double discount=sc.nextDouble();
        double discountamount=bill*discount/100;
        double totalbill=bill-discountamount;
        System.out.println(" discount:"+discountamount);
        System.out.println("totalbill:"+totalbill);
    }
}
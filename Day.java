import java.util.Scanner;
public class Day {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter days:");
        int days=sc.nextInt();
        int year=days/365;
        int remainingDays=days%365;
        int week=remainingDays/7;
        int remaining=remainingDays%7;
        System.out.println("years:"+year);
        System.out.println("weeks:"+week);
        System.out.println("Remaining:"+remainingDays);
        System.out.println("Remaining weeks:"+remaining);
    }
}

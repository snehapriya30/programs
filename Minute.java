import java.util.Scanner;
public class Minute {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter minutes:");
        int minutes=sc.nextInt();
        int hours=minutes/60;
        int remaining=minutes%60;
        System.out.println("hours:"+hours);
        System.out.println("minutes:"+remaining);
}
}

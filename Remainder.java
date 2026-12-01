import  java.util.*;
public class Remainder {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 1st num:");
        int a=sc.nextInt();
        System.out.println("enter 2nd num:");
        int b=sc.nextInt();
        int r=a%b;
        System.out.println("remainder:"+r);
    }
}

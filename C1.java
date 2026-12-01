import  java.util.*;
public class C1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter yr age:");
        int age=sc.nextInt();
        if (age>=18) {
            System.out.println("eligible for licence.");
            
        }else{
            System.out.println("Not eligible for licence.");
        }

    }
}

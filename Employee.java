import java.util.Scanner;
public class Employee {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter employees BAsic Salary:");
        double bs=sc.nextDouble();
        System.out.println("HRA:");
        double hra=sc.nextDouble();
        System.out.println("DA:");
        double da=sc.nextDouble();
        double grossSalary=bs+hra+da;
        System.out.println("employees gross salary:"+grossSalary);
    }
}

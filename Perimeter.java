import java.util.Scanner;
public class Perimeter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a side of a perimeter:");
        double side=sc.nextDouble();
        double perimeter=side*4;
        System.out.println("the perimeter of a square is:"+perimeter);
    }
    
}

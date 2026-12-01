import java.util.Scanner;
public class Cube {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a side of a cube:");
        double s=sc.nextDouble();
        double volume=s*s*s;
        System.out.println("the volume of a cube is:"+volume);
    }
}

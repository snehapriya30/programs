import java.util.Scanner;
public class Marks {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("entr Subject1 marks:");
        int s1=sc.nextInt();
        System.out.println("entr Subject2 marks:");
        int s2=sc.nextInt();
        System.out.println("entr Subject3 marks:");
        int s3=sc.nextInt();
        System.out.println("entr Subject4 marks:");
        int s4=sc.nextInt();
        System.out.println("entr Subject5 marks:");
        int s5=sc.nextInt();
        int total=s1+s2+s3+s4+s5;
        double per=(total/500.0)%100;
        System.out.println("% of 5 Subject Marks:"+per);
    }
}

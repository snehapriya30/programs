import java.util.*;
public class Amount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("product price:");
        int p=sc.nextInt();
        System.out.println("enter gst:");
        int g=sc.nextInt();
        double gst=p*g/100;
        double totalprice=gst+p;
        System.out.println("total:"+totalprice);
    }
}


import java.util.Scanner;

public class swap{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=10;
        int b=20;
        //swapping using 3rd variable
        int temp=a;
        a=b;
        b=temp;
        System.out.println("a = "+a);
        System.out.println("b = "+b);
    }
}
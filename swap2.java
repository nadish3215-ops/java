
import java.util.Scanner;

   public class swap2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        int a=10;
        int b=30;
        //swapping without 3rd variable
        a=a+b;//10+30=40
        b=a-b;//40-30=10
        a=a-b;//40-10=30
        System.out.println("a = "+a);
        System.out.println("b = "+b);

    }
    
}

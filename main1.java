import java.util.Scanner;
public class main1{


    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);

        
        int a=sc.nextInt();
        String octal=Integer.toOctalString(a);

    
        //int b=sc.nextInt();
        // System.out.println(++a);
        // System.out.println(a++);
        // System.out.println(--a);
        // System.out.println(a--);
        //System.out.println(++a - a++ + a+10 + --a + ++a);
        System.out.println( octal);
            }
        
    }



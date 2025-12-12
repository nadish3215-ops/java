import java.util.Scanner;
public class sumoff{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int firstdigit=num%10;
        int lastdigit=num/100;
        int sum=firstdigit+lastdigit;
        System.out.println(sum);


    }
}

 
    


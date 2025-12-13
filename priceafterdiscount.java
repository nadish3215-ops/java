import java.util.Scanner;

public class priceafterdiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        
        double price= sc.nextDouble();
        double discount=sc.nextDouble();

        // Calculations
        double discountamount =price*discount/100; 
        double finalprice= price-discountamount;

        // Output
        System.out.println(discountamount);
        System.out.println(finalprice);

        
    }
}

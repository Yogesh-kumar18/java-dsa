
import java.util.*;

public class Electricity {
    public static void main(String[] args) {
        int unit = 320;
        Scanner in = new Scanner(System.in);
        System.out.println("please  eneter the unit ");
        int n = in.nextInt();
        double billtopay ;
        if(n<100){
            billtopay = n*1.2;
            System.out.println("your electricity bill to pay is :");
            System.out.println(billtopay);
        }
        else if(n<320){
            billtopay = 100*1.2 + (n-100)*2;
            System.out.println("your electricity bill to pay is :");
        System.out.println(billtopay);
        }
        
    }
}

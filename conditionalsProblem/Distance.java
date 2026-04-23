import java.util.*;
import java.lang.*;
public class Distance {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("please enter the first point:");
        double X1 = in.nextFloat();
        System.out.println("please enter the second point:");
        double X2 = in.nextFloat();
       
        X2 = Math.pow(X2, 2);
        X1 = Math.pow(X1, 2);
        double Diff = X2-X1;
        System.out.println("total distance between X1 and X2 is :" + Math.pow(Diff, 1/2));
        
        

    }
}

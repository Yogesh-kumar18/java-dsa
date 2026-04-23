import java.util.*;

public class Product {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("please enter the first number:");
        int n = in.nextInt();
        System.out.println("please enter the second number");
        int m = in.nextInt();
        int ans = isproduct(n, m);
        System.out.println("the product is :" +  ans);
    }
    static int isproduct(int n , int m){
        int product = n*m;
        return product;
    }
    
    
}

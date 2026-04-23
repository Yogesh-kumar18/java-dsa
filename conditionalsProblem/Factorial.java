import java.util.*;
public class Factorial {
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
       System.out.println("please enter a number:");
       int n = in.nextInt();
       int fact = 1;
       for(int i = n; i>0; i--){
        fact = fact*i;
       } 
       System.out.println("factorial is :"+ fact);
    }
}

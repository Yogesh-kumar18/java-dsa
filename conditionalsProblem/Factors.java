import java.util.*;
public class Factors{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("please enter a number: ");
        int n = in.nextInt();
        System.out.println("the factor of " + n + " is :");
        for(int i = 1; i<=n; i++){
            if(n%i==0){
                System.out.print(i + " " + ",");
            }
        }
    }
}
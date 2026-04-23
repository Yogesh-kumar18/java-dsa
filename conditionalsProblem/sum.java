import java.util.*;

public class sum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println(" please enter a number :");
        int n = in.nextInt();
        int sum = 0;
        while (n > 0) {
            if (n > 0) {
                sum = sum + n;
                System.out.println(" the sum of numbers is :" + sum);
                n--;
            } else {
                System.out.println("no data enters :");
            }
        }

    }
}

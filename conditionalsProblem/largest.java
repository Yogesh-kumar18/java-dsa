import java.util.*;

public class largest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("please enter a number");
        int X = in.nextInt();
        int max = 0;
        while (X > 0) {
            if (X > max) {
                max = X;
                System.out.println(" the maximum number is " + max);
                X--;
            }
           
        }

    }
}

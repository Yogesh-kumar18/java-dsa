import java.util.*;

public class fibonacci {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("please enter a number :");
        int n = in.nextInt();
        /*
         * int a = 0;
         * int b = 1;
         * int s;
         * for(int i = 2 ; i<=n; i++){
         * s = a+b;
         * System.out.println(s);
         * a = b;
         * b = s;
         * }
         */
        // using while loop;
        int a = 0;
        int b = 1;
        int count = 2;
        while (count <= n) {
            int temp = b;
            b = b + a;
            a = temp;
            count++;
        }
        System.out.println(b);

    }
}

import java.util.*;

public class palindrome {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("please enter the number");
        int n = in.nextInt();
        int temp = n;
        int rem;
        int sum = 0;
        while (n > 0) {
            rem = n % 10;
            sum = (sum * 10) + rem;
            n = n / 10;
        }
        if (temp == sum) {
            System.out.println(temp + " number is palindrome:");
        } else {
            System.out.println(temp + " number is not palindrome");
        }
    }
}

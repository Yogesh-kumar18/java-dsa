import java.util.*;

public class Largest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("please enter first number:");
        int p = in.nextInt();
        System.out.println("please enter second number:");
        int q = in.nextInt();
        System.out.println("please enter third number:");
        int r = in.nextInt();
        max(p, q, r);
        min(p, q, r);
    }

    static void max(int p, int q, int r) {
        if (p > q) {
            if (p > r) {
                System.out.println(p + " is greater");
            } else {
                System.out.println(r + " is greater");
            }
        } else if (q > r) {
            System.out.println(q + " is greater");
        } else {
            System.out.println(r + " is greater");
        }

    }

    static void min(int p, int q, int r) {
        if (p < q) {
            if (p < r) {
                System.out.println(p + " is minimum");
            } else {
                System.out.println(r + " is minimum");
            }
        }
        else if(q<r){
            System.out.println(q + " is minimum");
        }
        else{
            System.out.println(r + " is minimum");
        }
    }
}

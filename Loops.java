
import java.util.*;

public class Loops {
    public static void main(String[] args) {
        /*
         * syntax of for loops
         * for(initialization; condition; updation){
         * body of loop
         * }
         * print number from 1 to 5
         */
        // print number from 1 to n...n is given
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }

        /*
         * while loop
         * syntax;
         * while(condition){
         * //body
         * }
         */
        // the initialization takes place outside the loop ;
        // condition part will take place in the condition part of while loop as shown
        // in the syntax;
        // remaining part will come inside the body of loop;
        int s = 1;
        while (s <= 6) {
            System.out.println(s);
            s++;
        }
        /*
         * do while loop;
         * syntax will look like this;
         * do{
         * body;
         * updation;
         * }while(condition);
         */
        int x = 1;
        do {
            System.out.println(x);
            x++;
        } while (x <= 9);
    }
}

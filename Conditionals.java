
import java.util.*;
public class Conditionals{
    public static void main(String[] args) {
        /*
        if statement 
        elseif statement 
        else statement 
         */
        /*int sallery = 25000;
        if(sallery>10000){
            sallery+=2000;
        }
        else if(sallery>20000){
            sallery+=5000;
        }
        else{
            sallery = sallery +10000;
        }
        System.out.println(sallery);
*/

        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        //Q: find the largest of the three  numbers ;
        int max = a;
        if(b>max){
            max = b;
        }
        if (c > max){
            max = c;
        }
            
        System.out.println("the maximum number is :" + max);
        //we can did it by another method name as math.max;
        //lets see how it works;
        //math.max and math.min functions are used to directly find the greater and smaller between two values.
        int Max = Math.max(c, Math.max(a, b));
        System.out.println("the maximum number is :"+Max);



    }
}
import java.util.*;

public class Armstrong {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
       // System.out.println("please enter a number:");
      //  int n = in.nextInt();
       // boolean ans = isArmstrong(n);
       // System.out.println(ans);
       for(int i = 100; i<=999; i++){
        if(isArmstrong(i)){
            System.out.println(i + " ");
        }
       }
    }
    static boolean isArmstrong(int n){
        int sum = 0;
        int original = n;
        while(n>0){
            int rem = n%10;
            n = n/10;
            sum = sum + rem*rem*rem;;
            
        }
        if(sum == original){
            return true;
        }
        return false;
        
    }
}

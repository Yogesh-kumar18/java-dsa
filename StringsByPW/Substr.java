import java.util.*;

public class Substr {
   public static void main(String[] args) {
        // String str = "abcde";
        // System.out.println(str.substring(0, 3));
        //so in substring(beginindex, endindex ... the endindex is exclusive);
        //System.out.println(str.substring(0));

        String s = "hello";
        for(int i = 0; i<s.length(); i++){
            for(int j = i; j<s.length(); j++){
                System.out.println(s.substring(i, j+1));
            }
        }
   } 
}

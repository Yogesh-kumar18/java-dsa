import java.util.*;

public class reverseString {
    public static void main(String[] args) {
       char[] s = {'h','e','l','l','o'}; 
       StringReverse(s);
       
    }
    static void StringReverse(char[] s){
        int n = s.length;
       
       for(int i = 0; i<n/2; i++ ){
         char temp = s[i];
         s[i] = s[n-1-i];
         s[n-1-i] = temp;
       }
       System.out.print(Arrays.toString(s));
    }
}

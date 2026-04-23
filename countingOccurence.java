import java.util.*;

public class countingOccurence {
    public static void main(String[] args) {
       //Q: lets say a number is given like 135875797, then finding the occurence of  a digit in this number like 7 is occured 3 times , then write a program to find occurence of any number. 
       int n = 45536;
       int count = 0;
       while(n>0){
        int rem = n%10;
        if(rem == 5){
            count++;
        }
        n = n/10;// n /=10
       }
       System.out.println(count);
    }
}

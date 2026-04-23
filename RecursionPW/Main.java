import java.util.*;

public class Main {

    // static void printIncrease(int n){
    // if(n == 1){
    // System.out.println(n);
    // return;
    // }
    // printIncrease((n-1));
    // System.out.println(n);
    // }
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        //  int n = sc.nextInt();
        // printDecrease(n);
       //System.out.println(factorial(5));
       //System.out.println(fiboSeries(8));
       //System.out.println(SumOfDigit(12357));

       //System.out.println(pow(2, 3));
      // Multiples(12, 5);
     System.out.println(Sum(4));

      
    }

    // static void printDecrease(int n){
    // if(n == 1){
    // System.out.println(1);
    // return;
    // }
    // System.out.println(n);
    // printDecrease(n-1);

    //}

    // static int factorial(int n){    
    //     if(n == 0){
    //         return 1;
    //     }
    //     int smallAns = factorial(n-1);
    //     int ans = n*smallAns;
    //     return ans;  
    // }
    // static int fiboSeries(int n){
    //     //base case
    //     if(n == 0 || n == 1){
    //         return n;
    //     }      
    // int fibo = fiboSeries(n-1);
    //     int ans = fibo + fiboSeries(n-2);
    //     return ans;
    // }

// static int SumOfDigit(int n){
//     //base case
//     if(n == 0){
//         return n;
//     }
//     int ans =  n%10 + SumOfDigit(n/10);
//     return ans;
// }

// static int pow(int p, int q){
//     if(q == 0){
//         return 1;
//     }
//     return pow(p, q-1) * p;
// }

// static void Multiples(int n, int k){
//     if(k == 1 ){
//        System.out.println(n);
//        return;
//     }
//     System.out.println(n * k);
//     Multiples(n, k-1);
// }



static int Sum(int n){
    if(n%2 == 0){
        return n/2;
    }else{
        return (n/2) + 1;
    }
}


}
 
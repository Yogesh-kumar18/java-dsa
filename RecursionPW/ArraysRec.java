import java.util.*;
public class ArraysRec {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int[] arr = new int[5];
        
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }
        int x = sc.nextInt();
        //printArr(arr, 0);
        //System.out.print(MaxValue(arr, 0));
       // System.out.print(SumofArr(arr, 0));
    // if(Exist(arr, x, 0) == true) {
    //     System.out.println("yes");
    // }else{
    //     System.out.println("NO");
    // }

    PrintIndices(arr, x, 0);

    }
    // static void printArr(int[] arr, int i) {
    //     // base case
    //     if (i == arr.length) {
    //         return;
    //     }
    //     System.out.print(arr[i]);
    //     printArr(arr, i + 1);
    // }



    // static int MaxValue(int[] arr, int i){  
    //     //base case
    //     if(i == arr.length-1){
    //         return arr[i];
    //     }
    //     int smallans = MaxValue(arr, i+1);
    //     return Math.max(arr[i], smallans);
    // }



    // static int SumofArr(int[] arr, int i){
    //     if(i == arr.length-1){
    //         return arr[i];
    //     }
    //     int sum  = 0;
    //     sum = sum + arr[i];
    //     return sum + SumofArr(arr, i+1);
    // }

// static boolean Exist(int[] arr, int x, int i){
//     //base case
//     if(i >= arr.length){
//         return false;
//     }
//     if(arr[i] == x) return true;
//     return Exist(arr, x, i+1);
// }


static void PrintIndices(int[] arr, int x, int i){
    //base case
    if(i == arr.length){
        return;
    }

    if(arr[i] == x){
        System.out.print(i + " ");
    }

    PrintIndices(arr, x, i+1);
   
}

}

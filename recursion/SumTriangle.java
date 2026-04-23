import java.util.*;

public class SumTriangle {
    public static void main(String[] args) {
        int [] arr = {1, 2, 3, 4, 5};
        triangle(arr);
        
    }
    static void triangle(int[] arr){
       
        if(arr.length<1){
            return;
        }
        int[] ans = new int[arr.length-1];
        for(int i = 0; i<arr.length-1; i++){
            int s = arr[i] + arr[i+1];
            ans[i] = s;
        }
        triangle(ans);
        System.out.println(Arrays.toString(arr));
    }
}

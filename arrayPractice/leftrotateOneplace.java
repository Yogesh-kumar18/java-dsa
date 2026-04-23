import java.util.*;
public class leftrotateOneplace {
    public static void main(String[] args) {
        int [] arr = {1, 2, 3, 4, 5};
        int n = arr.length-1;
        leftrotate(arr, n);
    }
    static void leftrotate(int[] arr,int n){
        for(int i = 0; i<=n; i++){
            int temp = arr[0];
            arr[0] = arr[n];
            arr[n] = temp;
        }
        System.out.print(Arrays.toString(arr));
    }
}

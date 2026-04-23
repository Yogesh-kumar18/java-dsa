
import java.util.*;

public class union {
    public static void main(String[] args) {
        int m = 5;
        int n = 5;
        int[] arr1 = { 1, 2, 3, 4, 5 };
        int[] arr2 = { 2, 3, 4, 4, 5 };
        unionofArrays(arr1, arr2, m, n);
    }

    static void unionofArrays(int[] arr1, int[] arr2, int m, int n) {
        int[] ans = new int[5];
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length-1; j++) {
                if (arr1[i] != arr2[j]) {
                    ans[i] = arr1[i];
                }
                if (arr2[j] == arr2[j + 1]) {
                    ans[i] = ans[j];
                }
                if (arr1[i] == arr2[j]) {
                    ans[i] = arr1[i];
                    continue;
                }
            }
           
        }
        System.out.println(Arrays.toString(ans));
    }
}

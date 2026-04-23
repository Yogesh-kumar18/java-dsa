import java.util.*;

public class customerWealth {
    public static void main(String[] args) {
        int[][] arr = new int[3][3];
        int ans = isRichest(arr);
        System.out.println(ans);
    }

    static int isRichest(int[][] arr) {
        Scanner in = new Scanner(System.in);
        int maxwealth = Integer.MIN_VALUE;
        int row;
        int col;
        for (row = 0; row < arr.length; row++) {
            for (col = 0; col < arr[row].length; col++) {
                arr[row][col] = in.nextInt();
            }
        }
        for (row = 1; row < arr.length; row++) {
            int sum = 0;
            for (col = 0; col < arr[row].length; col++) {
                sum = sum+arr[row][col];
            }
            maxwealth = Math.max(maxwealth,sum);
        }
        return maxwealth;
        
    }
}

import java.util.*;

public class numbers {
    public static void main(String[] args) {
        int[] nums = new int[5];
        lesserThan(nums);

    }

    static void lesserThan(int[] nums) {
        int count = 0;
        Scanner in = new Scanner(System.in);
        for (int i = 0; i < nums.length; i++) {
            nums[i] = in.nextInt();
        }
        for (int i = 0; i < nums.length; i++) {
            Arrays.sort(nums);
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < nums[i]) {
                    count++;
                }
            }
        }
    }
}

public class startandEndposition {
    // public int[] searchRange(int[] nums, int target) {
    //     int[] ans = { -1, -1 };
    //     int start = (search(nums, target, true));
    //     int end = (search(nums, target, false));
    //     ans[0] = start;
    //     ans[1] = end;
    //     return ans;
    // }

    // // this function is just return the index value of target;
    // int search(int[] nums, int target, boolean findStartIndex) {
    //     int ans = -1;
    //     int start = 0;
    //     int end = nums.length - 1;
    //     while (start <= end) {
    //         int mid = start + (end - start) / 2;
    //         if (target < nums[mid]) {
    //             end = mid - 1;
    //         } else if (target > nums[mid]) {
    //             start = mid + 1;
    //         } else {
    //             ans = mid;
    //             if (findStartIndex) {
    //                 end = mid - 1;
    //             } else {
    //                 start = mid + 1;
    //             }
    //         }
    //     }
    //     return ans;
    // }
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 8, 8, 8, 11, 13};
        int target = 8;
        firstOccurence(arr);
        lastOccurence(arr);
    }
    static int firstOccurence(int[] arr, target){
        int start = 0;
        int end = arr.length-1;
        int first = -1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(arr[mid] == target){
                first = mid;
                end = mid-1;
            }
            else if(arr[mid]< target){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return first;
    }
    static int lastOccurence(int[] arr, target){
        int last = -1;
        int start = 0;
        int end = arr.length-1;
        while (start<=end) {
            int mid = start + (end-start)/2;
            if(arr[mid] == target){
                last = mid;
                start = mid+1;
            }
            else if(arr[mid]<target){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return last;
    }
}
public class ceilingNumber {
    public static void main(String[] args) {
        int[] arr = {-18, -12, -4, 0, 2, 3, 4, 14, 16, 18, 22};
        int target = 15;
        int ans = ceillingNumber(arr, target);
        System.out.println(ans);
    }
    static int ceillingNumber(int[]arr, int target){
        int start = 0;
        int end = arr.length-1;
        while (start<=end){
          int mid = start +(end-start)/2;
          if(target<arr[mid]){
            end = mid-1;
          }  
          else if(target>arr[mid]){
            start = mid+1;
          }
          else{
            return mid;
          }
        }
        return start;
    }
}

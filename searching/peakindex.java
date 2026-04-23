public class peakindex {
    public static void main(String[] args) {
        int [] arr = {1, 4, 7, 9, 10, 7, 4, 2, 0};
        int ans = peakindexvalue(arr);
        System.out.println(ans);
       
    }
    static int peakindexvalue(int[] arr){
        int start = 0;
        int end = arr.length-1;
        int  mid = start + (end-start)/2;
        while(start<=end){
            if(arr[mid]>arr[mid-1]){
                if(arr[mid]>arr[mid+1]){
                    //peak index found
                    return mid;
                }
                start = mid+1;
            }
            else if(arr[mid]<arr[mid-1]){
                if(arr[mid]>arr[mid+1]){
                    return mid;
                }
                end = mid-1;
            }
        }
        return -1;
    }
}

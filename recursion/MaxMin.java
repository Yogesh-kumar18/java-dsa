public class MaxMin {
    public static void main(String[] args) {
        int [] arr = {1, 4, 3, -5, -4, 8, 6};
        int n = arr.length;
        System.out.println(MaxMinrec(arr, n));
       
    }
    static int MaxMinrec(int[] arr, int n){
        if(n==1){
            return arr[0];
        }
       else{
        return Math.max(arr[n-1], MaxMinrec(arr, n-1));
       }
        
    }
   
}

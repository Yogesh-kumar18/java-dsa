public class appearance {
    public static void main(String[] args) {
        int[] arr = {4, 1, 2, 1, 2};
        int ans = returnAppearance(arr);
        System.out.println(ans);
    }
    static int returnAppearance(int[] arr){
        int xorr = 0;
        for(int i = 0; i<arr.length; i++){
           xorr = xorr^arr[i];
        }
        return xorr;
    }
}

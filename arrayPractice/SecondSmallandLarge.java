public class SecondSmallandLarge {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 7, 7, 5 };
        SecondSmallandLarge(arr);
    }

    static void SecondSmallandLarge(int[] arr) {
        int curLarge = Integer.MIN_VALUE;
        int curSmall = Integer.MAX_VALUE;
        int secSmall = Integer.MAX_VALUE;
        int secLarge = Integer.MIN_VALUE;
        for (int j = 0; j < arr.length; j++) {
            curLarge = Math.max(curLarge, arr[j] );
            curSmall = Math.min(curSmall, arr[j]);

        }
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] > secLarge && arr[j] != curLarge) {
               secLarge = arr[j];
            }if(arr[j] < secSmall && arr[j] != curSmall) {
                
                secSmall = arr[j];
            }
        }
        System.out.println(secLarge);
        System.out.println(secSmall);   
    }

}
public class searchinRange {
    public static void main(String[] args) {
        int[] arr = {4, 2, 5, 7, 1, 8, 9, 10};
        int target = 7;
        range(arr, target);
    }
    static void range(int[] arr, int target){
        if(arr.length == 0){
            System.out.println("searching cant be happen:");
        }
        for(int i = 1; i<5; i++){
            if(arr[i] ==  target){
                System.out.print(i);
            }
        }
    }
}

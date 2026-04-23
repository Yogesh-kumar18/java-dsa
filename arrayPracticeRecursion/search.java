public class search {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 18, 9, 2};
        System.out.println(searching(arr, 2, 0));
    }
    static int searching(int[] arr, int target, int index){
        //base condition
        if(index == arr.length){
            return -1;
        }
        if(arr[index] == target){
            return index;
        }
        return searching(arr, target, index+1);
    }
}

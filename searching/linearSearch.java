public class linearSearch{
    public static void main(String[] args) {
       int[] arr = {23, 45, 9 , 16, -11};
       int target = 16;
       int ans = searching(arr, target);
       System.out.println(ans); 
    }
    //search in the array:retur the index if item is found otherwise if item not found return -1;
    static int searching(int[] arr, int target){
        if(arr.length == 0){
            return -1;
        }
        //run a for loop;
        for(int i = 0; i<arr.length; i++){
            //check for every element at every index if it is equal to target
            int element = arr[i];
            if(element == target){
                return i;
            }
        }
        // this line will execute if none of the above return statement executed hence the target not found;
        return -1;
    }
}
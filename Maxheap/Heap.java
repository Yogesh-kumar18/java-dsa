import java.util.*;


public class Heap{
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 7, 6, 9};
        PriorityQueue<Integer> pq = new PriorityQueue<>(new Comparator<Integer>() {
           
            @Override
            public int compare(Integer o1, Integer o2){
                if(o1<o2){
                    return 1;
                }
               
                else if(o1>o2){
                    return -1;
                }
                else{
                    return 0;
                }
            }
        });
        for(int i = 0; i<arr.length; i++){
            pq.add(arr[i]);
            System.out.println(pq);

            pq.remove();
        }
       
    }
}
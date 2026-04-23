import java.util.*;

public class Question2 {
  static void Q2(int[] arr) {
    // question --> Given an array of integers, find the frequency of each element using a hashmap.
    //n = 6; and arr[] = {1, 3, 2, 1, 4, 1}

    HashMap<Integer, Integer> mp = new HashMap<>();
    // Adding elements to the hashmap
    
    for(int i = 0; i<arr.length; i++){
      if(mp.containsKey(arr[i])){
        mp.put(arr[i], mp.get(arr[i]) + 1);
      } else {
        mp.put(arr[i], 1);
      }
    }
    //largest frequency of an element
    System.out.println("Frequency Map: " + mp);
    int maxFreq = -1;
    int ansKey = -1;
    for(Map.Entry<Integer, Integer> e : mp.entrySet()){
      if(e.getValue() > maxFreq){
        maxFreq = e.getValue();
        ansKey = e.getKey();
      }
    }
    System.out.println("Element with largest frequency: " + ansKey + " (Frequency: " + maxFreq + ")");
    
  }
  public static void main(String[] args) {
    
    int[] arr = {1, 3, 2, 1, 4, 1};
    Q2(arr);
  }
}

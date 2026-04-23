import java.util.HashMap;

public class Questions {
  static void Q1(){
    //question --> what happens if we put a key that exists already in the hashmap?
    HashMap<String, Integer> mp = new HashMap<>();
    //Adding elements to the hashmap
    mp.put("Alice", 30);
    mp.put("Bob", 25);
    mp.put("Alice", 32); // Update value for key "Alice"

  }

  public static void main(String[] args){
    Q1();
  }
}

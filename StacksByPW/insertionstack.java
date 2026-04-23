import java.util.*;

public class insertionstack {
  public static void main(String[] args) {
    Stack<Integer> st = new Stack<>();

    st.push(10);
    st.push(20);
    st.push(30);
    st.push(40);
    st.push(50);
    System.out.println("Stack: " + st);
    int idx = 2;
    int x = 7;
    Stack<Integer> temp = new Stack<>();
    while(st.size() > idx){
      temp.push(st.pop());
    }
    st.push(x);
    while(!temp.isEmpty()){
      st.push(temp.pop());
    }
    System.out.println("Stack after insertion: " + st);

  }
}

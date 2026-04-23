import java.util.*;

public class basics {
  public static void main(String[] args) {
    Stack<Integer> st = new Stack<>();

    st.push(10);
    st.push(20);
    st.push(30);
    st.push(40);
    st.push(50);
    // System.out.println("Stack: " + st);
    // System.out.println("Top element: " + st.peek());
    // System.out.println("Popped element: " + st.pop());
    // System.out.println("Stack after pop: " + st);
    System.out.println("Is stack empty? " + st.isEmpty());
    System.out.println("Stack size: " + st.size());
  }
}

import java.util.Stack;

public class reverseStack {
  public static void reverse(Stack<Integer> st){
    if(st.size() == 1){
      return;
    }
    int top = st.pop();
    reverse(st);
    PushAtBottom(st, top);
    
    


  } 
  public static void PushAtBottom(Stack<Integer> st, int x) {
    if(st.size() == 0){
      st.push(x);
      return;
    }
    int top = st.pop();
      PushAtBottom(st, x);
      st.push(top);
  }
  public static void main(String[] args) {
    Stack<Integer> st = new Stack<>();
    st.push(10);
    st.push(20);
    st.push(30);
    st.push(40);
    st.push(50);
    System.out.println(st);
    reverse(st);
    System.out.println(st);
  } 
}

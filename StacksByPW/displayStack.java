import java.util.Stack;

public class displayStack {
  

  public static void display(Stack<Integer> st) {
    if(st.size() == 0){
      return;
    }
    int top = st.pop();
    System.out.print(top + " ");
    display(st);
    st.push(top);
    
    
    
  }
  public static void main(String[] args) {
    Stack<Integer> st = new Stack<>();

    st.push(10);
    st.push(20);
    st.push(30);
    st.push(40);
    st.push(50);
    
    //System.out.println("Stack: " + st);
    //  Stack<Integer> rt = new Stack<>();
    //  while(st.size()>0){
    //   rt.push(st.pop());
    //  }

    //  while(rt.size()>0){
    //   int x = rt.pop();
    //   System.out.print(x + " ");
    //   st.push(x);
    //  }
    display(st);
    
  }
}

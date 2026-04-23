import java.util.Stack;

public class OverflowAndUnderflow {
  public static void main(String[] args) {
     Stack<Integer> st = new Stack<>();
    st.push(1);
    st.push(2);
    st.push(3);
    st.push(4);
    st.push(5);

    //so if stack is empty and we are trying to pop an element or peak an element
    //then it will throw EmptyStackException that we called underflow
    //if we try to push an element in a full stack then it will throw StackOverflowException
    //but in java we don't have to worry about it because stack is dynamic
  }
}

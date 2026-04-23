import java.util.Stack;

public class removeConsequetiveSubsequences {

  public static int[] removeConsecutive(int[] arr) {
    Stack<Integer> st = new Stack<>();
    for (int i = 0; i < arr.length; i++) {
      if(st.size() == 0 || st.peek() != arr[i]) 
        st.push(arr[i]);
      else if(arr[i] == st.peek()){
        if(i == arr.length-1|| arr[i] != arr[i+1]) st.pop();
      }
    }
    int[] result = new int[st.size()];
    for (int i = st.size() - 1; i >= 0; i--) {
      result[i] = st.pop();
    }
    return result;

  }

  public static void main(String[] args) {
    int[] arr = { 1, 2, 2, 3, 3, 4, 5, 5, 6 };
    int[] result = removeConsecutive(arr);
    for (int i = 0; i < result.length; i++) {
      System.out.print(result[i] + " ");
    }

  }
}

import java.util.*;

public class InterviewQues {

  public static boolean isBalanced(String str){
    Stack<Character> st = new Stack<>();
    for(int i = 0; i < str.length(); i++){
      char ch = str.charAt(i);
      if(ch == '(' || ch == '{' || ch == '['){
        st.push(ch);
      } else {
        if(st.isEmpty()){
          return false; // Unmatched closing bracket
        }
        char top = st.peek();
        if((ch == ')' && top == '(') || (ch == '}' && top == '{') || (ch == ']' && top == '[')){
          st.pop(); // Matched pair
        } else {
          return false; // Mismatched brackets
        }
      }
    }
    if(st.size() >0) return false;
    else return true; // All brackets matched
    
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string with brackets:");
    // Example input: "{[()()]}"
    String str = sc.nextLine();
    if(isBalanced(str)){
      System.out.println("Balanced");
    } else {
      System.out.println("Not Balanced");
    }
  }
}


import java.util.*;

public class LinkedListImplementation {

public static class Node{
  int val;
  Node next;
  
  Node(int val){
    this.val = val;
  }

}
public static class Stack {
   private Node head = null;
   private int size = 0;

    void push(int x) {
      Node temp = new Node(x);    
      temp.next = head;
      head = temp;
      size++;
    }
    int pop(){
      if(head == null){
        System.out.println("Stack is empty");
        return -1; // or throw an exception
      }
      int x = head.val;
      head = head.next;
      size--;
      return x;
    }

    int peak(){
      if(head == null){
        System.out.println("Stack is empty");
        return -1; // or throw an exception
      }
      return head.val;
    }
    void displayrec(Node h){
      if(h == null){
        return;
      }
      displayrec(h.next);
      System.out.print(h.val + " ");
    }
    void display(){
      displayrec(head);
      System.out.println();
    }
    void displayrev(){
      Node temp = head;
      while(temp != null){
        System.out.print(temp.val + " ");
        temp = temp.next;
      }
      System.out.println();
    }
    int size(){
      return size;
    }

  
  }
   
  public static void main(String[] args) {
    Stack st = new Stack();
    st.push(1);
    st.push(2);
    st.push(3);
    st.display();

    System.out.println(st.size());
    st.pop();
    st.display();

  }
}

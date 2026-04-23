import java.util.*;

public class basicsll {

  public static void displayr(Node head){
    // Base case: if the head is null, return
    if (head == null) {
      return;
    }
    // Print the current node's data
    System.out.print(head.data + " -> ");
    // Recursive call to display the next node
    displayr(head.next);
  }


  public static void ReverseLinkedList(Node head){
    if(head == null || head.next == null) {
      return; // Base case: if the list is empty or has one node
    }

    ReverseLinkedList(head.next);
    System.out.print(head.data + " -> ");
  }

  public static void display(Node head) {
    Node temp = head;
    // Using a while loop to traverse the linked list
    // and print each node's data 
    while(temp != null) {
      System.out.print(temp.data + " -> ");
      temp = temp.next;
    }
  }

  public static int length(Node head) {
    int count = 0;
    Node temp = head;
    // Counting the number of nodes in the linked list
    while (temp != null) {
      count++;
      temp = temp.next;
    }
    return count;
  }
  // Node class to represent each element in the linked list
  public static class Node {
    int data;
    Node next;

    Node(int data) {
      this.data = data;
    }
  }

  // Main method to create and display a simple linked list
  public static void main(String[] args) {
    Node a = new Node(5);
    Node b = new Node(3);
    Node c = new Node(9);
    Node d = new Node(8);
    Node e = new Node(16);

    // Linking nodes together
    a.next = b;
    b.next = c;
    c.next = d;
    d.next = e;
    e.next = null;
    // Displaying the linked list
    //
    // Node temp = a;
    // while (temp != null) {
    //   System.out.print(temp.data + " -> ");
    //   temp = temp.next;
    // } 


    //can we do it recursively?
    display(a);
    displayr(a);
    ReverseLinkedList(a);
    System.out.println("\nLength of the linked list: " + length(a));

  }
}
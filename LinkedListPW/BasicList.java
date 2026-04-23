public class BasicList {

  public static class Node {
    int data;
    Node next;

    Node(int data) {
      this.data = data;
    }
  }

  public static class LinkedList {
    Node head = null;
    Node tail = null;

    public void InsetAtEnd(int data) {
      Node temp = new Node(data);
      if (head == null) {
        head = temp;
        tail = temp;
      } else {
        tail.next = temp;
        tail = temp;
      }
    }
    public void display() {
      Node temp = head;
      while (temp != null) {
        System.out.print(temp.data + " -> ");
        temp = temp.next;
      }
    }

  }

  public static void main(String[] args) {
    LinkedList list = new LinkedList();
    list.InsetAtEnd(5);
    list.InsetAtEnd(3);
    list.InsetAtEnd(9);
    list.InsetAtEnd(8);
    list.InsetAtEnd(16);
    list.display();
    

  }

}

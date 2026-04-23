public class implementation {
// Node class to represent each element in the linked list
  public static class Node{
    int data;
    Node next;

    Node(int data) {
      this.data = data;
      this.next = null;
    }
  }
// Linked List class to manage the nodes
  public static class linkedList{
    Node head = null;
    Node tail = null; 
    // Method to insert a new node at the end of the linked list
    void insertAtlast(int val){
      Node temp = new Node(val);
      if(head == null){
        head = temp;
        tail = temp;
      }
      else {
        tail.next = temp;
        tail = temp;
      }
    }
    // Method to insert a new node at a specific index in the linked list
    // If the index is equal to the size of the list, it inserts at the end
    void insertAt(int idx, int val){
      Node t = new Node(val);
      Node temp = head;

      if(idx == size()){
        insertAtlast(val);
        return;
      }

      // If the index is less than or equal to 0, it inserts at the beginning
      else if(idx == 0){
        insertAtfirst(val);
        return;
      }

      for(int i = 0; i<idx-1; i++){
        temp = temp.next;
      }
      t.next= temp.next;
      temp.next = t;
    }
    // Method to delete a node at a specific index in the linked list
    void deleteAt(int idx){

      if(idx == 0){
        head = head.next;
        return;
      }
      Node temp = head;
      for(int i = 1; i<=idx; i++){
        temp = temp.next;
      }
      temp.next = temp.next.next;
    }

    // Method to display the linked list
    void display(){
      Node current = head;
      while(current != null){
        System.out.print(current.data + " ");
        current = current.next;
      }
      System.out.println();
    }

    // Method to calculate the size of the linked list
    int size() {
      int count = 0;
      Node current = head;
      while(current != null) {
        count++;
        current = current.next;
      }
      return count;
    }

    void insertAtfirst(int val){
      Node temp = new Node(val);
      if(head == null){
        head = temp;
        tail = temp;


      }
      temp.next = head;
      head = temp;
    }
      
  }

  // Main method to test the linked list implementation
  public static void main(String[] args) {
    linkedList ll = new linkedList();
    ll.insertAtlast(4);
    ll.insertAtlast(5);
    ll.insertAtlast(6);
    ll.insertAtlast(7);
    ll.insertAtlast(8);
    ll.display();
    ll.insertAtlast(9);
    ll.display();
    ll.insertAtfirst(3);
    ll.display();
    ll.insertAt(3, 11);
    ll.display();
    System.out.println("Size of linked list: " + ll.size());
    ll.display();
    ll.deleteAt(2);
    ll.display();

  }
}

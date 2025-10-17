 class Node {
  int data;
  Node next;

  Node(int data) {
    this.data = data;
    this.next = null;
  }
}

class MyLinkedListInsertion {
  Node head;

  Node insert(int data[]) {
    for (int i : data) {
      Node newNode = new Node(i);
      if (head == null) {
        head = newNode;
      } else {
        Node current = head;
        while (current.next != null) {
          current = current.next;
        }
        current.next = newNode;
      }
    }
    return head;
  }

  void display() {

    Node current = head;
    while (current != null) {
      System.out.print(current.data);
      if (current.next != null)
        System.out.print("->");
      current = current.next;
    }
  }

  Node insertValHead(int val) {
    Node d = new Node(val);
    d.next = head;
    head = d;
    return head;
  }

  Node insertAtTail(int val) {
    if (head == null)
      return new Node(val);
    Node current = head;
    while (current.next != null) {
      System.out.print(current.data + " ");
      current = current.next;
    }
    System.out.println();

    current.next = new Node(val);
    return head;

  }

  Node insertAtKThPosition(int val , int k) {
    if (head == null)
      return new Node(val);
    if(k==1){
      Node temp = new Node(val);
      temp.next = head;
      head = temp;
      return head;
    }
    Node c = head ;
    int cnt = 1;
    while(c!= null){
      if(cnt == k){
        Node t = new Node(val);
        t.next = c.next;
        c.next = t;
        return head;
      }
      c = c.next;
      ++cnt;
    }
    return head;
  }
    Node insertAtElement(int val , int k) {
    if (head == null)
      return null;
    if(head.data==k){
      Node temp = new Node(val);
      temp.next = head;
      head = temp;
      return head;
    }
    Node c = head ;
   
    while(c.next!= null){
      if(k == c.next.data){
        Node t = new Node(val);
        t.next = c.next;
        c.next = t;
        return head;
      }
      c = c.next;
      
    }
    return head;
  }
}

public class InsertionInLL {
  public static void main(String[] args) {
    int arr[] = { 12,6,2 };
    MyLinkedListInsertion LL = new MyLinkedListInsertion();
    LL.insert(arr);
    LL.insertValHead(9);
    LL.insertAtTail(6);
    LL.insertAtKThPosition(7, 3);
    LL.insertAtElement(20,2);
    LL.display();

  }

}

class Node {
  int data;
  Node next;
  Node prev;

  Node(int data) {
    this.data = data;
    this.next = null;
    this.prev = null;
  }

  Node(int data, Node next, Node prev) {
    this.data = data;
    this.next = next;
    this.prev = prev;
  }
}

class MyDLL {
  Node head, tail;

  Node insert(int data[]) {
    for (int i : data) {
      Node newNode = new Node(i);
      if (head == null) {
        head = newNode;
        tail = newNode;
      } else {
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
      }
    }
    return head;
  }

  void display() {
    Node curr = head;
    while (curr != null) {
      System.out.print(curr.data);
      if (curr.next != null)
        System.out.print(" -> ");
      curr = curr.next;
    }
    System.out.println();
  }

  Node insertAtHead(int val) {
    Node newNode = new Node(val, head, null);
    if (head != null)
      head.prev = newNode;
    head = newNode;
    return head;
  }

  Node insertAtTail(int val) {

    Node curr = head;
    while (curr.next != null) {
      curr = curr.next;
    }
    Node prev = curr.prev;
    Node newNode = new Node(val, curr, prev);
    prev.next = newNode;
    curr.prev = newNode;
    return head;
  }

  Node insertAtValue(int val, int k) {
    if (val == 1)
      return insertAtHead(val);
    if (val == 7)
      return insertAtTail(val);

    Node curr = head;
    int cnt = 0;
    while (curr != null) {
      cnt++;
      if (cnt == k) {
        break;
      }
      curr = curr.next;
    }
    Node prev = curr.prev;
    Node newNode = new Node(val);
    prev.next = newNode;
    curr.prev= newNode;

    return head;
  }
}

public class InsertValuesInDLL {

  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 4, 5, 7 };
    MyDLL dll = new MyDLL();
    dll.insert(arr);
    dll.insertAtHead(0);
    dll.insertAtTail(6);
    dll.display();
  }

}

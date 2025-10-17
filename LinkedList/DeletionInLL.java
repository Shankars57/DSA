class Node {
  int data;
  Node next;

  Node(int data) {
    this.data = data;
    this.next = null;
  }
}

class MyLinkedList1 {
  Node head, tail, prev;

  public Node insert(int[] data) {
    for (int val : data) {
      Node newNode = new Node(val);
      if (head == null) {
        head = tail = newNode;
      } else {
        tail.next = newNode;
        tail = newNode;
      }
    }
    return head;
  }

  public void display() {
    Node current = head;
    while (current != null) {
      System.out.print(current.data);
      if (current.next != null) {
        System.out.print(" -> ");
      }
      current = current.next;
    }
    System.out.println();
  }

  Node deleteHead(Node head) {
    if (head == null)
      return head;
    head = head.next;
    return head;
  }

  Node deleteLast(Node head) {
    if (head == null)
      return head;
    Node current = head;
    while (current.next.next != null) {
      current = current.next;
    }
    current.next = null;
    return head;
  }

  Node deletePosition(Node head, int k) {
    if (head == null)
      return head;
    if (k == 1) {
      head = head.next;
      return head;
    }
    Node current = head;
    int cnt = 0;

    while (current != null && cnt <= k) {
      cnt++;
      if (cnt == k) {
        prev.next = prev.next.next;
        break;
      }
      prev = current;
      current = current.next;

    }

    return head;
  }

}

public class DeletionInLL {
  public static void main(String[] args) {
    int[] data = { 1, 2, 3, 4, 5, 6, 7 };
    MyLinkedList1 LL = new MyLinkedList1();
    LL.insert(data);
    LL.head = LL.deleteHead(LL.head);
    LL.head = LL.deleteLast(LL.head);
    LL.head = LL.deletePosition(LL.head, 2);
    LL.display();
  }
}

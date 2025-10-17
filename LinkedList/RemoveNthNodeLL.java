
class Node {
  int data;
  Node next;

  Node(int data) {
    this.data = data;
    this.next = null;
  }
}

class RemoveLL {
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
    System.out.println();
  }

  void display(Node header) {
    Node current = header;
    while (current != null) {
      System.out.print(current.data);
      if (current.next != null)
        System.out.print("->");
      current = current.next;
    }
    System.out.println();
  }

  Node removeBrute(Node head, int n) {
    if (head == null)
      return head;
    int cnt = 0;
    Node curr = head;
    while (curr != null) {
      cnt++;
      curr = curr.next;
    }

    if (n == cnt) {
      head = head.next;
      return head;
    }
    curr = head;
    int cnt2 = 1;
    while (curr != null && cnt2 < (cnt - n)) {
      cnt2++;
      curr = curr.next;
    }
    if (curr != null && curr.next != null) {
      curr.next = curr.next.next;
    }
    display(head);
    return head;
  }

  Node removeOptimal(Node head, int n) {
    if (head == null || head.next == null)
      return null;

    Node fast = head;
    Node slow = head;

    for (int i = 0; i < n; i++) {
      fast = fast.next;
    }

    if (fast == null) {
      head = head.next;
      return head;
    }

    while (fast.next != null) {
      slow = slow.next;
      fast = fast.next;
    }

    slow.next = slow.next.next;
    display(head);
    return head;
  }

}

public class RemoveNthNodeLL {
  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
    RemoveLL ll = new RemoveLL();
    ll.insert(arr);
    ll.display();
    ll.removeBrute(ll.head, 2);
    ll.removeOptimal(ll.head, 2);
  }

}

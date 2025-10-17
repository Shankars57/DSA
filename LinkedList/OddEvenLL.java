import java.util.ArrayList;
import java.util.List;

class Node {
  int data;
  Node next;

  Node(int data) {
    this.data = data;
    this.next = null;
  }
}

class Lists1 {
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

  Node evenOdd() {
    Node curr = head;
    int cnt = 0;
    Node evenHead = null;
    Node evenTail = null;
    Node oddHead = null;
    Node oddTail = null;
    while (curr != null) {
      Node newNode = new Node(curr.data);
      if (cnt % 2 == 0) {
        if (evenHead == null) {
          evenHead = newNode;
          evenTail = newNode;
        } else {
          evenTail.next = newNode;
          evenTail = newNode;
        }
      } else {
        if (oddHead == null) {
          oddHead = newNode;
          oddTail = newNode;
        } else {
          oddTail.next = newNode;
          oddTail = newNode;
        }
      }
      cnt++;
      curr = curr.next;
    }
    if (oddHead == null)
      return evenHead;
    Node dum = oddHead;
    while (dum.next != null) {
      dum = dum.next;
    }
    dum.next = evenHead;
    display(oddHead);

    return head;
  }

  Node naiveSol() {
    List<Integer> arr = new ArrayList<>();
    Node curr = head;
    while (curr != null && curr.next != null) {
      arr.add(curr.data);
      curr = curr.next.next;
    }
    if (curr != null)
      arr.add(curr.data);
    curr = head.next;
    while (curr != null && curr.next != null) {
      arr.add(curr.data);
      curr = curr.next.next;
    }
    if (curr != null)
      arr.add(curr.data);
    System.out.println(arr);
    return head;
  }

  Node evenOddInPlace(Node head) {
    if (head == null || head.next == null) return head;

    Node odd = head;
    Node even = head.next;
    Node evenHead = even;

    while (even != null && even.next != null) {
        odd.next = even.next;
        odd = odd.next;
        even.next = odd.next;
        even = even.next;
    }

    odd.next = evenHead;  
    display(head);
    return head;          
}
}

class OddEvenLL {

  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 4, 5 };
    Lists1 ll = new Lists1();
    ll.insert(arr);
    ll.display();
    ll.evenOdd();
    ll.naiveSol();
    ll.evenOddInPlace(ll.head);

  }

}
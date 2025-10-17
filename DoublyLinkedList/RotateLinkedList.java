import java.util.Stack;

class Node {
  int data;
  Node prev, next;

  Node(int data) {
    this.data = data;
    this.prev = null;
    this.next = null;
  }

  Node(int data, Node next, Node prev) {
    this.data = data;
    this.prev = prev;
    this.next = next;
  }
}

class MyDLL1 {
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
      System.out.print(curr.data + " ");
      curr = curr.next;
    }
    System.out.println();
  }

  Node reverseNaive() {
    Node curr = head;
    Stack<Integer> st = new Stack<>();
    while (curr != null) {
      st.push(curr.data);
      curr = curr.next;
    }
    System.out.println(st);
    Node newHead = null, newTail = null;
    while (!st.isEmpty()) {
      Node newNode = new Node(st.pop());
      if (newHead == null) {
        newHead = newNode;
        newTail = newNode;
      } else {
        newTail.next = newNode;
        newNode.prev = newTail;
        newTail = newNode;
      }
    }
    Node cur = newHead;
    while (cur != null) {
      System.out.print(cur.data + " ");
      cur = cur.next;
    }
    return newHead;
  }

  Node reverseDll() {
    if (head == null || head.next == null)
      return head;
    Node prev = null;
    Node curr = head;
    while (curr != null) {
      prev = curr.prev;
      curr.prev = curr.next;
      curr.next = curr.prev;

      curr = curr.prev;
    }
   System.out.println();
    return prev.prev;
  }

}

public class RotateLinkedList {
  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 4, 5, 6 };
    MyDLL1 dll = new MyDLL1();
    dll.insert(arr);
    dll.display();
    dll.reverseNaive();
    dll.reverseDll();
    dll.display();
  }
}
